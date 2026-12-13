public class AlarmServiceTest {
}

import dto.AlarmResponse;
import dto.CreateAlarmRequest;
import entity.Car;
import entity.MaintenanceAlarm;
import exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import repository.CarRepository;
import repository.MaintenanceAlarmRepository;
import service.AlarmService;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AlarmServiceTest {

    @Mock
    private MaintenanceAlarmRepository alarmRepository;

    @Mock
    private CarRepository carRepository;

    @InjectMocks
    private AlarmService alarmService;

    @Test
    void shouldScheduleAlarmSuccessfully_WhenCarExists() {
        // 1. Arrange (Gegevens klaarzetten)
        UUID carId = UUID.randomUUID();
        Car bugatti = new Car();
        bugatti.setBrand("Bugatti");
        bugatti.setModel("Chiron");

        Instant futureTime = Instant.now().plusSeconds(3600);
        CreateAlarmRequest request = new CreateAlarmRequest("Groot onderhoud Chiron", futureTime);

        when(carRepository.findById(carId)).thenReturn(Optional.of(bugatti));
        when(alarmRepository.save(any(MaintenanceAlarm.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // 2. Act (De methode uitvoeren)
        AlarmResponse response = alarmService.scheduleAlarm(carId, request);

        // 3. Assert (Controleren of het klopt)
        assertNotNull(response);
        assertEquals("Groot onderhoud Chiron", response.message());
        assertEquals("SCHEDULED", response.status());
        verify(alarmRepository, times(1)).save(any(MaintenanceAlarm.class));
    }

    @Test
    void shouldThrowException_WhenCarDoesNotExist() {
        // 1. Arrange
        UUID unknownCarId = UUID.randomUUID();
        CreateAlarmRequest request = new CreateAlarmRequest("APK Keuring", Instant.now().plusSeconds(3600));

        when(carRepository.findById(unknownCarId)).thenReturn(Optional.empty());

        // 2. Act & 3. Assert
        assertThrows(ResourceNotFoundException.class, () -> {
            alarmService.scheduleAlarm(unknownCarId, request);
        });

        verify(alarmRepository, never()).save(any());
    }
}

