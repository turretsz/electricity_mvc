package com.hydropower.maintenance.controller;

import com.hydropower.maintenance.entity.MaintenanceDevice;
import com.hydropower.maintenance.enums.DeviceStatus;
import com.hydropower.maintenance.service.MaintenanceDeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/devices")
public class MaintenanceDeviceController {

    @Autowired
    private MaintenanceDeviceService service;

    @GetMapping
    public String listDevices(Model model) {
        model.addAttribute("devices", service.getAllDevices());
        return "devices/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("device", new MaintenanceDevice());
        model.addAttribute("statuses", DeviceStatus.values());
        return "devices/form";
    }

    @PostMapping
    public String createDevice(@ModelAttribute MaintenanceDevice device) {
        service.saveDevice(device);
        return "redirect:/devices";
    }

    @GetMapping("/{id}")
    public String showDeviceDetails(@PathVariable Long id, Model model) {
        service.getDeviceById(id).ifPresent(device ->
                model.addAttribute("device", device));
        return "devices/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        service.getDeviceById(id).ifPresent(device -> {
            model.addAttribute("device", device);
            model.addAttribute("statuses", DeviceStatus.values());
        });
        return "devices/form";
    }

    @PostMapping("/{id}")
    public String updateDevice(@PathVariable Long id, @ModelAttribute MaintenanceDevice device) {
        device.setId(id);
        service.updateDevice(device);
        return "redirect:/devices";
    }

    @GetMapping("/{id}/delete")
    public String deleteDevice(@PathVariable Long id) {
        service.deleteDevice(id);
        return "redirect:/devices";
    }
}