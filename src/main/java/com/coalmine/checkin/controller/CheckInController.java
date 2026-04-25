package com.coalmine.checkin.controller;

import com.coalmine.checkin.dto.CheckInRequest;
import com.coalmine.checkin.model.CheckInRecord;
import com.coalmine.checkin.service.CheckInService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/checkin")
public class CheckInController {

    private final CheckInService checkInService;

    public CheckInController(CheckInService checkInService) {
        this.checkInService = checkInService;
    }

    @PostMapping("/down")
    public ResponseEntity<?> downWell(@RequestBody CheckInRequest request) {
        if (!StringUtils.hasText(request.getWorkerName()) ||
                !StringUtils.hasText(request.getWorkerNo()) ||
                !StringUtils.hasText(request.getTeam())) {
            return badRequest("姓名、工号、班组均不能为空。");
        }

        try {
            CheckInRecord record = checkInService.checkIn(request);
            return ResponseEntity.ok(record);
        } catch (IllegalArgumentException ex) {
            return badRequest(ex.getMessage());
        }
    }

    @PostMapping("/up/{workerNo}")
    public ResponseEntity<?> upWell(@PathVariable String workerNo) {
        if (!StringUtils.hasText(workerNo)) {
            return badRequest("工号不能为空。");
        }

        try {
            CheckInRecord record = checkInService.checkOut(workerNo);
            return ResponseEntity.ok(record);
        } catch (IllegalArgumentException ex) {
            return badRequest(ex.getMessage());
        }
    }

    @GetMapping("/records")
    public List<CheckInRecord> records() {
        return checkInService.listAll();
    }

    private ResponseEntity<Map<String, String>> badRequest(String message) {
        Map<String, String> body = new HashMap<>();
        body.put("message", message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}
