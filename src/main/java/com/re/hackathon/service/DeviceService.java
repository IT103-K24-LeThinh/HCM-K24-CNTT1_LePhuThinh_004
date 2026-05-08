package com.re.hackathon.service;

import com.re.hackathon.model.Device;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeviceService {
    private final List<Device> deviceList;

    public DeviceService() {
        deviceList = new ArrayList<>();
        deviceList.add(new Device(1L, "Máy chiếu Sony", "Sony", 100, "/images/default-image.jpg"));
        deviceList.add(new Device(2L, "Laptop Asus", "Asus", 500, "/images/default-image.jpg"));
        deviceList.add(new Device(3L, "Laptop Dell", "Dell", 200, "/images/default-image.jpg"));
    }

    public List<Device> getAllDevice() {
        return deviceList;
    }

    public List<Device> searchDeviceByNameOrBrand(String keyword) {
        return deviceList.stream().filter(i -> i.getDeviceName().toLowerCase().contains(keyword.toLowerCase()) || i.getBrand().toLowerCase().contains(keyword.toLowerCase())).toList();
    }

    public Device getDeviceById(Long id) {
        return deviceList.stream().filter(i -> i.getId().equals(id)).findFirst().orElse(null);
    }

    public void updateDevice(Device device) {
        Device deviceFind = getDeviceById(device.getId());
        if (deviceFind != null) {
            deviceFind.setDeviceName(device.getDeviceName());
            deviceFind.setBrand(device.getBrand());
            deviceFind.setPrice(device.getPrice());
            deviceFind.setDeviceImage(device.getDeviceImage());
        }
    }

    public void addNewDevice(Device device) {
        deviceList.add(device);
    }

    public void deleteDevice(Long id) {
        deviceList.removeIf(i -> i.getId().equals(id));
    }

    public Long generateDeviceId() {
        return deviceList.stream().mapToLong(Device::getId).max().orElse(0L) + 1;
    }
}
