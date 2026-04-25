package com.coalmine.checkin.service;

import com.coalmine.checkin.dto.CheckInRequest;
import com.coalmine.checkin.model.CheckInRecord;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class CheckInService {

    private final AtomicLong idGenerator = new AtomicLong(1);
    private final List<CheckInRecord> records = new CopyOnWriteArrayList<>();
    private static final BigDecimal UNDERGROUND_WAGE_RATE = new BigDecimal("150.00");
    private static final BigDecimal ABOVEGROUND_WAGE_RATE = new BigDecimal("100.00");

    public CheckInRecord checkIn(CheckInRequest request) {
        String jobType = request.getJobType();
        if (jobType == null || jobType.isEmpty()) {
            jobType = "井上";
        }
        
        boolean alreadyWorking = records.stream()
                .anyMatch(r -> Objects.equals(r.getWorkerNo(), request.getWorkerNo()) && 
                        ("井下".equals(r.getStatus()) || "井上工作中".equals(r.getStatus())));
        if (alreadyWorking) {
            throw new IllegalArgumentException("该工号当前已在工作中，不能重复打卡。");
        }

        CheckInRecord record = new CheckInRecord();
        record.setId(idGenerator.getAndIncrement());
        record.setWorkerName(request.getWorkerName());
        record.setWorkerNo(request.getWorkerNo());
        record.setTeam(request.getTeam());
        record.setJobType(jobType);
        record.setDownWellTime(LocalDateTime.now());
        record.setStatus("井下".equals(jobType) ? "井下" : "井上工作中");
        records.add(record);
        return record;
    }

    public CheckInRecord checkOut(String workerNo) {
        CheckInRecord latest = records.stream()
                .filter(r -> Objects.equals(r.getWorkerNo(), workerNo) && 
                        ("井下".equals(r.getStatus()) || "井上工作中".equals(r.getStatus())))
                .max(Comparator.comparing(CheckInRecord::getDownWellTime))
                .orElseThrow(() -> new IllegalArgumentException("未找到该工号的工作记录，无法打卡下班。"));

        LocalDateTime startTime = latest.getDownWellTime();
        LocalDateTime endTime = LocalDateTime.now();
        
        Duration duration = Duration.between(startTime, endTime);
        BigDecimal workHours = new BigDecimal(duration.toMinutes())
                .divide(new BigDecimal("60.0"), 2, RoundingMode.HALF_UP);
        
        BigDecimal wageRate = "井下".equals(latest.getJobType()) ? UNDERGROUND_WAGE_RATE : ABOVEGROUND_WAGE_RATE;
        BigDecimal salary = workHours.multiply(wageRate).setScale(2, RoundingMode.HALF_UP);
        
        latest.setUpWellTime(endTime);
        latest.setWorkHours(workHours);
        latest.setSalary(salary);
        latest.setStatus("已下班");
        return latest;
    }

    public List<CheckInRecord> listAll() {
        return records.stream()
                .sorted(Comparator.comparing(CheckInRecord::getDownWellTime).reversed())
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
