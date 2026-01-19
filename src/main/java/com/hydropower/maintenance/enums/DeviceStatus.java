package com.hydropower.maintenance.enums;

import lombok.Getter;

@Getter
public enum DeviceStatus {
    WORKING("Đang hoạt động"),
    NEEDS_MAINTENANCE("Cần bảo dưỡng"),
    UNDER_MAINTENANCE("Đang bảo dưỡng"),
    BROKEN("Hỏng");

    private final String displayValue;

    DeviceStatus(String displayValue) {
        this.displayValue = displayValue;
    }

}
