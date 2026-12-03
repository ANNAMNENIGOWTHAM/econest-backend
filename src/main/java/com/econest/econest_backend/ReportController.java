
package com.econest.econest_backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "http://localhost:5173")
public class ReportController {

    @Autowired
    private DeviceRepository deviceRepository;

    @GetMapping
    public Map<String, Object> getReports(@RequestParam String email) {

        List<Device> devices =
                deviceRepository.findByUserEmail(email);

        double dailyConsumption = 0;

        for (Device device : devices) {

            if (device.getUsage() != null) {

                String usage = device.getUsage()
                        .replace("kWh/day", "")
                        .replace("kWh", "")
                        .trim();

                try {
                    dailyConsumption += Double.parseDouble(usage);
                } catch (NumberFormatException e) {
                    // Ignore invalid usage values
                }
            }
        }

        double monthlyConsumption = dailyConsumption * 30;

        double electricityRate = 8.0;

        double monthlyCost = monthlyConsumption * electricityRate;

        Map<String, Object> report = new HashMap<>();

        report.put("totalDevices", devices.size());
        report.put("dailyConsumption", dailyConsumption);
        report.put("monthlyConsumption", monthlyConsumption);
        report.put("electricityRate", electricityRate);
        report.put("estimatedMonthlyCost", monthlyCost);

        return report;
    }
}
