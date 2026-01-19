package com.hydropower.maintenance.entity;

import com.hydropower.maintenance.enums.DeviceStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "maintenance_devices")
@Getter
@Setter
public class MaintenanceDevice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String deviceName;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private String serialNumber;

    @Enumerated(EnumType.STRING)
    private DeviceStatus status;

    private String lastMaintenanceDate;

    private String nextMaintenanceDate;

    private String description;

    private String maintenanceHistory;

}