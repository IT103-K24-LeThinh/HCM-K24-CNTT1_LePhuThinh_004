package com.re.hackathon.controller;

import com.re.hackathon.dto.DeviceDto;
import com.re.hackathon.model.Device;
import com.re.hackathon.service.DeviceService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("device")
public class DeviceController {
    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping("")
    public String getDeviceList(
            @RequestParam(name = "search", required = false) String keyword,
            Model model
    ) {
        if (keyword == null || keyword.isBlank()) {
            model.addAttribute("deviceList", deviceService.getAllDevice());
        }else {
            model.addAttribute("deviceList", deviceService.searchDeviceByNameOrBrand(keyword));
        }
        model.addAttribute("search", keyword);
        return "device/list";
    }

    @GetMapping("/form/update/{id}")
    public String getUpdateForm(@PathVariable(name = "id") Long id, Model model) {
        Device device = deviceService.getDeviceById(id);
        if (device == null) {
            return "device/list";
        }
        model.addAttribute("isEdit", true);
        model.addAttribute("device", device);
        return "device/form";
    }

    @GetMapping("/form/create")
    public String getCreateForm(Model model) {
        model.addAttribute("isEdit", false);
        model.addAttribute("device", new DeviceDto());
        return "device/form";
    }

    @PostMapping("/form/update")
    public String updateDevice(
            @Valid @ModelAttribute("device") DeviceDto deviceDto,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", true);
            return "device/form";
        }
        Device updateDevice = new Device(
                deviceDto.getId(),
                deviceDto.getDeviceName(),
                deviceDto.getBrand(),
                deviceDto.getPrice(),
                deviceDto.getDeviceImage()
        );


        deviceService.updateDevice(updateDevice);
        return "redirect:/device";
    }

    @PostMapping("/create")
    public String createDevice(
            @Valid @ModelAttribute("device") DeviceDto deviceDto,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "device/form";
        }

        Device newDevice = new Device(
                deviceService.generateDeviceId(),
                deviceDto.getDeviceName(),
                deviceDto.getBrand(),
                deviceDto.getPrice(),
                deviceDto.getDeviceImage()
        );

        deviceService.addNewDevice(newDevice);
        return "redirect:/device";
    }

    @GetMapping("/delete/{id}")
    public String deleteDevice(
            @PathVariable(name = "id") Long id
    ) {
        deviceService.deleteDevice(id);
        return "redirect:/device";
    }
}
