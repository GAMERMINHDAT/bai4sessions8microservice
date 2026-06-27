package com.example.appointmentservice.controller;

import com.example.appointmentservice.dto.DoctorInfo;
import com.example.appointmentservice.dto.DoctorSearchResponse;
import com.example.appointmentservice.dto.RateLimitErrorResponse;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    private static final Logger log = LoggerFactory.getLogger(DoctorController.class);

    private static final String SEARCH_DOCTOR_LIMIT = "searchDoctorLimit";

    /**
     * API tìm kiếm bác sĩ với Rate Limiter
     * Giới hạn: 5 request trong 10 giây
     */
    @GetMapping("/search")
    @RateLimiter(name = SEARCH_DOCTOR_LIMIT, fallbackMethod = "searchDoctorsFallback")
    public ResponseEntity<?> searchDoctors(@RequestParam(required = false) String name) {
        log.info("Searching doctors with name: {}", name);

        // Giả lập tìm kiếm bác sĩ
        List<DoctorInfo> doctors = simulateSearch(name);

        if (doctors.isEmpty()) {
            return ResponseEntity.ok(new DoctorSearchResponse(
                    doctors,
                    0,
                    "No doctors found"
            ));
        }

        return ResponseEntity.ok(new DoctorSearchResponse(
                doctors,
                doctors.size(),
                "Search completed successfully"
        ));
    }

    /**
     * Fallback method khi Rate Limiter triggered
     * Trả về HTTP 429 Too Many Requests
     */
    public ResponseEntity<?> searchDoctorsFallback(String name, RequestNotPermitted exception) {
        log.warn("Rate Limiter triggered for search request with name: {}", name);

        RateLimitErrorResponse error = new RateLimitErrorResponse(
                "Bạn đã gửi quá 5 request mỗi 10 giây",
                "Error",
                HttpStatus.TOO_MANY_REQUESTS.value()
        );

        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(error);
    }

    /**
     * Simulate doctor search from database
     */
    private List<DoctorInfo> simulateSearch(String name) {
        // Giả lập dữ liệu bác sĩ
        List<DoctorInfo> allDoctors = new ArrayList<>();
        allDoctors.add(new DoctorInfo("DOC001", "Nguyễn Văn Hương", "Tim mạch", "Khoa Tim mạch", true));
        allDoctors.add(new DoctorInfo("DOC002", "Trần Thị Hương", "Nội khoa", "Khoa Nội tổng hợp", true));
        allDoctors.add(new DoctorInfo("DOC003", "Lê Văn Hưng", "Ngoại khoa", "Khoa Ngoại", false));
        allDoctors.add(new DoctorInfo("DOC004", "Phạm Thị Hường", "Nhi khoa", "Khoa Nhi", true));
        allDoctors.add(new DoctorInfo("DOC005", "Hoàng Văn Hùng", "Chỉnh hình", "Khoa Chỉnh hình", true));

        // Filter by name if provided
        if (name != null && !name.isEmpty()) {
            List<DoctorInfo> filtered = new ArrayList<>();
            for (DoctorInfo doctor : allDoctors) {
                if (doctor.getName().toLowerCase().contains(name.toLowerCase())) {
                    filtered.add(doctor);
                }
            }
            return filtered;
        }

        return allDoctors;
    }
}