package com.spinny.controller;

import com.spinny.dto.TestDriveDto;
import com.spinny.entity.TestDrive.TestDriveStatus;
import com.spinny.service.TestDriveService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/testdrives")
public class TestDriveController {

    private final TestDriveService testDriveService;

    // ─── Constructor Injection ────────────────────
    public TestDriveController(TestDriveService testDriveService) {
        this.testDriveService = testDriveService;
    }

    // ─── Book Test Drive ──────────────────────────
    // POST http://localhost:8080/api/testdrives
    @PostMapping
    public ResponseEntity<TestDriveDto> bookTestDrive(
            @RequestBody TestDriveDto testDriveDto) {
        TestDriveDto savedTestDrive = testDriveService.bookTestDrive(testDriveDto);
        return new ResponseEntity<>(savedTestDrive, HttpStatus.CREATED);
    }

    // ─── Get TestDrive By Id ──────────────────────
    // GET http://localhost:8080/api/testdrives/1
    @GetMapping("/{id}")
    public ResponseEntity<TestDriveDto> getTestDriveById(@PathVariable Long id) {
        TestDriveDto testDriveDto = testDriveService.getTestDriveById(id);
        return new ResponseEntity<>(testDriveDto, HttpStatus.OK);
    }

    // ─── Get All TestDrives ───────────────────────
    // GET http://localhost:8080/api/testdrives
    @GetMapping
    public ResponseEntity<List<TestDriveDto>> getAllTestDrives() {
        List<TestDriveDto> testDrives = testDriveService.getAllTestDrives();
        return new ResponseEntity<>(testDrives, HttpStatus.OK);
    }

    // ─── Get TestDrives By User Id ────────────────
    // GET http://localhost:8080/api/testdrives/user/1
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TestDriveDto>> getTestDrivesByUserId(
            @PathVariable Long userId) {
        List<TestDriveDto> testDrives = testDriveService
                .getTestDrivesByUserId(userId);
        return new ResponseEntity<>(testDrives, HttpStatus.OK);
    }

    // ─── Get TestDrives By Car Id ─────────────────
    // GET http://localhost:8080/api/testdrives/car/1
    @GetMapping("/car/{carId}")
    public ResponseEntity<List<TestDriveDto>> getTestDrivesByCarId(
            @PathVariable Long carId) {
        List<TestDriveDto> testDrives = testDriveService
                .getTestDrivesByCarId(carId);
        return new ResponseEntity<>(testDrives, HttpStatus.OK);
    }

    // ─── Get TestDrives By Status ─────────────────
    // GET http://localhost:8080/api/testdrives/status/PENDING
    @GetMapping("/status/{testDriveStatus}")
    public ResponseEntity<List<TestDriveDto>> getTestDrivesByStatus(
            @PathVariable TestDriveStatus testDriveStatus) {
        List<TestDriveDto> testDrives = testDriveService
                .getTestDrivesByStatus(testDriveStatus);
        return new ResponseEntity<>(testDrives, HttpStatus.OK);
    }

    // ─── Get TestDrives By Date ───────────────────
    // GET http://localhost:8080/api/testdrives/date/2024-06-15
    @GetMapping("/date/{testDriveDate}")
    public ResponseEntity<List<TestDriveDto>> getTestDrivesByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate testDriveDate) {
        List<TestDriveDto> testDrives = testDriveService
                .getTestDrivesByDate(testDriveDate);
        return new ResponseEntity<>(testDrives, HttpStatus.OK);
    }

    // ─── Get TestDrives By User And Status ────────
    // GET http://localhost:8080/api/testdrives/user/1/status/PENDING
    @GetMapping("/user/{userId}/status/{testDriveStatus}")
    public ResponseEntity<List<TestDriveDto>> getTestDrivesByUserIdAndStatus(
            @PathVariable Long userId,
            @PathVariable TestDriveStatus testDriveStatus) {
        List<TestDriveDto> testDrives = testDriveService
                .getTestDrivesByUserIdAndStatus(userId, testDriveStatus);
        return new ResponseEntity<>(testDrives, HttpStatus.OK);
    }

    // ─── Get TestDrives By Car And Status ─────────
    // GET http://localhost:8080/api/testdrives/car/1/status/CONFIRMED
    @GetMapping("/car/{carId}/status/{testDriveStatus}")
    public ResponseEntity<List<TestDriveDto>> getTestDrivesByCarIdAndStatus(
            @PathVariable Long carId,
            @PathVariable TestDriveStatus testDriveStatus) {
        List<TestDriveDto> testDrives = testDriveService
                .getTestDrivesByCarIdAndStatus(carId, testDriveStatus);
        return new ResponseEntity<>(testDrives, HttpStatus.OK);
    }

    // ─── Update TestDrive ─────────────────────────
    // PUT http://localhost:8080/api/testdrives/1
    @PutMapping("/{id}")
    public ResponseEntity<TestDriveDto> updateTestDrive(
            @PathVariable Long id,
            @RequestBody TestDriveDto testDriveDto) {
        TestDriveDto updatedTestDrive = testDriveService
                .updateTestDrive(id, testDriveDto);
        return new ResponseEntity<>(updatedTestDrive, HttpStatus.OK);
    }

    // ─── Cancel TestDrive ─────────────────────────
    // PUT http://localhost:8080/api/testdrives/1/cancel
    @PutMapping("/{id}/cancel")
    public ResponseEntity<TestDriveDto> cancelTestDrive(@PathVariable Long id) {
        TestDriveDto cancelledTestDrive = testDriveService.cancelTestDrive(id);
        return new ResponseEntity<>(cancelledTestDrive, HttpStatus.OK);
    }

    // ─── Delete TestDrive ─────────────────────────
    // DELETE http://localhost:8080/api/testdrives/1
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTestDrive(@PathVariable Long id) {
        testDriveService.deleteTestDrive(id);
        return new ResponseEntity<>("TestDrive deleted successfully", HttpStatus.OK);
    }

}