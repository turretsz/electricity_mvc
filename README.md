# Ứng dụng Quản lý Thiết bị Bảo dưỡng Nhà máy Thủy điện

- Truy cập: [Quản lý Thiết bị Bảo dưỡng Nhà máy Thủy điện](http://localhost:8080/devices)

## Mô tả
Ứng dụng này giúp quản lý các thiết bị cần bảo dưỡng trong nhà máy thủy điện, bao gồm các chức năng như thêm, sửa, xóa, xem danh sách và xem chi tiết thiết bị.

## Công nghệ sử dụng
- Java 21
- Spring Boot 3.4.4
- Spring Data JPA
- H2 Database
- Lombok
- Thymeleaf

## Cấu trúc dự án
```
src
└─ main
  ├─ java
  │  └─ com
  │     └─ hydropower
  │        └─ maintenance
  │           ├─ MaintenanceApplication.java
  │           ├─ controller
  │           │  └─ MaintenanceDeviceController.java
  │           ├─ entity
  │           │  └─ MaintenanceDevice.java
  │           ├─ enums
  │           │  └─ DeviceStatus.java
  │           ├─ repository
  │           │  └─ MaintenanceDeviceRepository.java
  │           └─ service
  │              └─ MaintenanceDeviceService.java
  └─ resources
     ├─ application.yml
     ├─ static
     └─ templates
        └─ devices
           ├─ details.html
           ├─ form.html
           └─ list.html
```

## Các chức năng chính

### 1. Quản lý Thiết bị
- Xem danh sách thiết bị
- Thêm thiết bị mới
- Cập nhật thông tin thiết bị
- Xóa thiết bị
- Xem chi tiết thiết bị

### 2. Thông tin Thiết bị
- Tên thiết bị
- Vị trí
- Số serial
- Trạng thái (Đang hoạt động, Cần bảo dưỡng, Đang bảo dưỡng, Hỏng)
- Ngày bảo dưỡng gần nhất
- Ngày bảo dưỡng tiếp theo
- Mô tả
- Lịch sử bảo dưỡng

## Luồng hoạt động

### 1. Xem danh sách thiết bị
1. Truy cập `/devices`
2. Hiển thị danh sách các thiết bị với thông tin cơ bản
3. Có các nút tác vụ: Chi tiết, Sửa, Xóa cho mỗi thiết bị

### 2. Thêm thiết bị mới
1. Click nút "Thêm thiết bị mới"
2. Điền thông tin trong form
3. Submit form để lưu thông tin
4. Chuyển hướng về trang danh sách

### 3. Cập nhật thiết bị
1. Click nút "Sửa" trên thiết bị cần cập nhật
2. Form hiển thị với thông tin hiện tại
3. Cập nhật thông tin
4. Submit form để lưu thay đổi
5. Chuyển hướng về trang danh sách

### 4. Xóa thiết bị
1. Click nút "Xóa" trên thiết bị
2. Hiển thị hộp thoại xác nhận
3. Xác nhận xóa
4. Cập nhật danh sách

### 5. Xem chi tiết thiết bị
1. Click nút "Chi tiết"
2. Hiển thị trang chi tiết với đầy đủ thông tin
3. Có thể chọn "Sửa" hoặc "Quay lại"
