package com.communityhelp.feature.controller;


import com.communityhelp.feature.enums.BloodType;
import com.communityhelp.feature.enums.EmergencyType;
import com.communityhelp.feature.enums.VolunteerStatus;
import com.communityhelp.feature.service.TelegramService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/telegram")
@RequiredArgsConstructor
public class TelegramController {

    private final TelegramService telegramService;

    /**
     * Send Custom Message
     */
    @PostMapping("/send")
    public ResponseEntity<String> sendMessage(@RequestParam String message) {

        telegramService.sendMessage(message);

        return ResponseEntity.ok("Telegram message sent successfully");
    }

    /**
     * Emergency Alert
     */
    @PostMapping("/emergency-alert")
    public ResponseEntity<String> emergencyAlert(@RequestParam EmergencyType type, @RequestParam String description,
                                                 @RequestParam Double latitude, @RequestParam Double longitude) {

        String message =
                "🚨 EMERGENCY ALERT 🚨\n\n"

                        + "Type: " + type.name() + "\n"

                        + "Description: "
                        + description
                        + "\n\n"

                        + "Location:\n"

                        + "https://maps.google.com/?q="
                        + latitude
                        + ","
                        + longitude;

        telegramService.sendMessage(message);

        return ResponseEntity.ok("Emergency alert sent");
    }

    /**
     * Volunteer Alert
     */
    @PostMapping("/volunteer-alert")
    public ResponseEntity<String> volunteerAlert(@RequestParam String volunteerName, @RequestParam VolunteerStatus emergencyType, @RequestParam Double distance) {

        String message =
                "👨‍🚒 Volunteer Assigned\n\n"

                        + "Volunteer: "
                        + volunteerName
                        + "\n"

                        + "Emergency Type: "
                        + emergencyType.getLabel()
                        + "\n"

                        + "Distance: "
                        + distance
                        + " km";

        telegramService.sendMessage(message);

        return ResponseEntity.ok("Volunteer notification sent");
    }

    /**
     * Flood Warning
     */
    @PostMapping("/flood-warning")
    public ResponseEntity<String> floodWarning(@RequestParam String province, @RequestParam String warning) {
        String message =
                "⚠ FLOOD WARNING ⚠\n\n"

                        + "Province: "
                        + province
                        + "\n\n"

                        + warning;

        telegramService.sendMessage(message);

        return ResponseEntity.ok("Flood warning sent");
    }

    /**
     * Blood Donation Alert
     */
    @PostMapping("/blood-alert")
    public ResponseEntity<String> bloodAlert(@RequestParam BloodType bloodType, @RequestParam String hospital, @RequestParam String province) {

        String message =
                "🩸 BLOOD DONATION REQUEST 🩸\n\n"

                        + "Blood Type: "
                        + bloodType.getLabel()
                        + "\n"

                        + "Hospital: "
                        + hospital
                        + "\n"

                        + "Province: "
                        + province;

        telegramService.sendMessage(message);

        return ResponseEntity.ok("Blood donation alert sent");
    }

    /**
     * Missing Person Alert
     */
    @PostMapping("/missing-person")
    public ResponseEntity<String> missingPerson(@RequestParam String fullname, @RequestParam Integer age,
                                                @RequestParam String province, @RequestParam String description) {

        String message =
                "🔍 MISSING PERSON ALERT 🔍\n\n"

                        + "Name: "
                        + fullname
                        + "\n"

                        + "Age: "
                        + age
                        + "\n"

                        + "Province: "
                        + province
                        + "\n"

                        + "Description: "
                        + description;

        telegramService.sendMessage(message);

        return ResponseEntity.ok("Missing person alert sent");
    }

    /**
     * Test Telegram Bot
     */
    @GetMapping("/test")
    public ResponseEntity<String> test() {

        telegramService.sendMessage("✅ Telegram Bot Connected Successfully");

        return ResponseEntity.ok("Telegram test success");
    }
}