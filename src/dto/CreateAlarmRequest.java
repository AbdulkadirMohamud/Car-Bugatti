package dto;

public class CreateAlarmRequest {
}
package dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;

public record CreateAlarmRequest(
        @NotBlank(message = "Melding mag niet leeg zijn")
        String message,

        @NotNull(message = "Tijdstip is verplicht")
        @Future(message = "Alarmtijd moet in de toekomst liggen")
        Instant triggerTime
) {}

