package com.re.hackathon.dto;

import jakarta.validation.constraints.*;

public class DeviceDto {
    private Long id;

    @NotBlank(message = "Tên thiết bị không được để trống")
    @Size(min = 3, max = 100, message = "Tên thiết bị phải từ 3-100 kí tự")
    private String deviceName;

    @NotBlank(message = "Tên thương hiệu không được để trôngs")
    private String brand;

    @NotNull
    @Min(value = 1, message = "Giá thấp nhất là 1")
    @Max(value = 10000, message = "Giá cao nhất là 10.000")
    private double price;
    private String deviceImage;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDeviceImage() {
        return deviceImage;
    }

    public void setDeviceImage(String deviceImage) {
        this.deviceImage = deviceImage;
    }
}
