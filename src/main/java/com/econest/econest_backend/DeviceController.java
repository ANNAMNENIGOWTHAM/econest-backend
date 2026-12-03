package com.econest.econest_backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
@CrossOrigin(origins = "http://localhost:5173")
public class DeviceController {

    @Autowired
    private DeviceRepository deviceRepository;

    // Get devices for a user
    @GetMapping
    public List<Device> getDevices(@RequestParam String email) {
        return deviceRepository.findByUserEmail(email);
    }

    // Add a new device
    @PostMapping
    public ResponseEntity<?> addDevice(@RequestBody Device device) {

        if (device.getUserEmail() == null ||
            device.getUserEmail().isEmpty()) {
            return ResponseEntity.badRequest().body("User email is required");
        }

        Device savedDevice = deviceRepository.save(device);

        return ResponseEntity.ok(savedDevice);
    }
}