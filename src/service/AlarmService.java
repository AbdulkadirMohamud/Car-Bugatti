package service;

public class AlarmService {
}
package service;

import dto.AlarmResponse;
import dto.CreateAlarmRequest;
import entity.Car;
import entity.MaintenanceAlarm;
import exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.CarRepository;
import repository.MaintenanceAlarmRepository;

import java.util.List;
import java.util.UUID;

@Service
public class AlarmService {

    private final MaintenanceAlarmRepository alarmRepository;
    private final CarRepository carRepository;

    public AlarmService(MaintenanceAlarmRepository alarmRepository, CarRepository carRepository) {
        this.alarmRepository = alarmRepository;
        this.carRepository = carRepository;
    }

    @Transactional
    public AlarmResponse scheduleAlarm(UUID carId, CreateAlarmRequest request) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new ResourceNotFoundException("Auto niet gevonden met ID: " + carId));

        MaintenanceAlarm alarm = new MaintenanceAlarm();
        alarm.setCar(car);
        alarm.setMessage(request.message());
        alarm.setTriggerTime(request.triggerTime());

        MaintenanceAlarm saved = alarmRepository.save(alarm);
        return AlarmResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<AlarmResponse> getAlarmsForCar(UUID carId) {
        if (!carRepository.existsById(carId)) {
            throw new ResourceNotFoundException("Auto niet gevonden met ID: " + carId);
        }
        return alarmRepository.findByCarId(carId).stream()
                .map(AlarmResponse::from)
                .toList();
    }
}

