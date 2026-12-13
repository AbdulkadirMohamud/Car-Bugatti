package entity;

public class MaintenanceAlarm {
}

package entity;

import jakarta.persistence.*;
        import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "maintenance_alarms")
public class MaintenanceAlarm {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @Column(nullable = false)
    private String message;

    @Column(nullable = false)
    private Instant triggerTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AlarmStatus status = AlarmStatus.SCHEDULED;

    @Version
    private Long version;

    public enum AlarmStatus {
        SCHEDULED, TRIGGERED, CANCELLED
    }

    public UUID getId() { return id; }
    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Instant getTriggerTime() { return triggerTime; }
    public void setTriggerTime(Instant triggerTime) { this.triggerTime = triggerTime; }
    public AlarmStatus getStatus() { return status; }
    public void setStatus(AlarmStatus status) { this.status = status; }
}
