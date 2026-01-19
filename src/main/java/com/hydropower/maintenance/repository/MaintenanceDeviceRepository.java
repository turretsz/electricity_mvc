package com.hydropower.maintenance.repository;

import com.hydropower.maintenance.entity.MaintenanceDevice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceDeviceRepository extends JpaRepository<MaintenanceDevice, Long> {
}