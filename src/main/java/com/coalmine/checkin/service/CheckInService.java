package com.coalmine.checkin.service;

import com.coalmine.checkin.dto.CheckInRequest;
import com.coalmine.checkin.model.CheckInRecord;
import org.springframework.stereotype.Service;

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

    public CheckInRecord checkIn(CheckInRequest request) {
        boolean alreadyDown = records.stream()
                .anyMatch(r -> Objects.equals(r.getWorkerNo(), request.getWorkerNo()) && "井下".equals(r.getStatus()));
        if (alreadyDown) {
            throw new IllegalArgumentException("该工号当前已在井下，不能重复下井打卡。");
        }

        CheckInRecord record = new CheckInRecord();
        record.setId(idGenerator.getAndIncrement());
        record.setWorkerName(request.getWorkerName());
        record.setWorkerNo(request.getWorkerNo());
        record.setTeam(request.getTeam());
        record.setDownWellTime(LocalDateTime.now());
        record.setStatus("井下");
        records.add(record);
        return record;
    }

    public CheckInRecord checkOut(String workerNo) {
        CheckInRecord latest = records.stream()
                .filter(r -> Objects.equals(r.getWorkerNo(), workerNo) && "井下".equals(r.getStatus()))
                .max(Comparator.comparing(CheckInRecord::getDownWellTime))
                .orElseThrow(() -> new IllegalArgumentException("未找到该工号的井下记录，无法出井打卡。"));

        latest.setUpWellTime(LocalDateTime.now());
        latest.setStatus("已出井");
        return latest;
    }

    public List<CheckInRecord> listAll() {
        return records.stream()
                .sorted(Comparator.comparing(CheckInRecord::getDownWellTime).reversed())
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
