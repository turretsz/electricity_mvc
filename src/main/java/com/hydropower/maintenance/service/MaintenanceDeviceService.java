package com.hydropower.maintenance.service;

import com.hydropower.maintenance.entity.MaintenanceDevice;
import com.hydropower.maintenance.repository.MaintenanceDeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MaintenanceDeviceService {

    @Autowired
    private MaintenanceDeviceRepository repository;

    public List<MaintenanceDevice> getAllDevices() {
        return repository.findAll();
    }

    public Optional<MaintenanceDevice> getDeviceById(Long id) {
        return repository.findById(id);
    }

    public MaintenanceDevice saveDevice(MaintenanceDevice device) {
        return repository.save(device);
    }

    public void deleteDevice(Long id) {
        repository.deleteById(id);
    }

    public MaintenanceDevice updateDevice(MaintenanceDevice updatedDevice) {
        return repository.save(updatedDevice);
    }
}