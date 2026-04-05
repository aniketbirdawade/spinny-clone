package com.spinny.service;

import com.spinny.dto.TestDriveDto;
import com.spinny.entity.TestDrive.TestDriveStatus;

import java.time.LocalDate;
import java.util.List;

public interface TestDriveService {

    // Book new test drive
    TestDriveDto bookTestDrive(TestDriveDto testDriveDto);

    // Get test drive by id
    TestDriveDto getTestDriveById(Long id);

    // Get all test drives
    List<TestDriveDto> getAllTestDrives();

    // Get test drives by user id
    List<TestDriveDto> getTestDrivesByUserId(Long userId);

    // Get test drives by car id
    List<TestDriveDto> getTestDrivesByCarId(Long carId);

    // Get test drives by status
    List<TestDriveDto> getTestDrivesByStatus(TestDriveStatus testDriveStatus);

    // Get test drives by date
    List<TestDriveDto> getTestDrivesByDate(LocalDate testDriveDate);

    // Get test drives by user id and status
    List<TestDriveDto> getTestDrivesByUserIdAndStatus(Long userId,
                                                       TestDriveStatus testDriveStatus);

    // Get test drives by car id and status
    List<TestDriveDto> getTestDrivesByCarIdAndStatus(Long carId,
                                                      TestDriveStatus testDriveStatus);

    // Update test drive
    TestDriveDto updateTestDrive(Long id, TestDriveDto testDriveDto);

    // Cancel test drive
    TestDriveDto cancelTestDrive(Long id);

    // Delete test drive
    void deleteTestDrive(Long id);

}