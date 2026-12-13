package controller;

public class MaintenanceAlarmController {
}

package controller;

import dto.AlarmResponse;
import dto.CreateAlarmRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
        import service.AlarmService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cars/{carId}/alarms")
public class MaintenanceAlarmController {

    private final AlarmService alarmService;

    public MaintenanceAlarmController(AlarmService alarmService) {
        this.alarmService = alarmService;
    }

    @PostMapping
    public ResponseEntity<AlarmResponse> scheduleAlarm(
            @PathVariable UUID carId,
            @Valid @RequestBody CreateAlarmRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(alarmService.scheduleAlarm(carId, request));
    }

    @GetMapping
    public ResponseEntity<List<AlarmResponse>> getAlarmsForCar(@PathVariable UUID carId) {
        return ResponseEntity.ok(alarmService.getAlarmsForCar(carId));
    }
}
