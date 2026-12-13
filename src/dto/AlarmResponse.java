package dto;

public class AlarmResponse {
}

package dto;

import entity.MaintenanceAlarm;
import java.time.Instant;
import java.util.UUID;

public record AlarmResponse(
        UUID id,
        UUID carId,
        String message,
        Instant triggerTime,
        String status
) {
    public static AlarmResponse from(MaintenanceAlarm alarm) {
        return new AlarmResponse(
                alarm.getId(),
                alarm.getCar().getId(),
                alarm.getMessage(),
                alarm.getTriggerTime(),
                alarm.getStatus().name()
        );
    }
}

