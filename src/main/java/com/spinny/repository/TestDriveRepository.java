package com.spinny.repository;

import com.spinny.entity.TestDrive;
import com.spinny.entity.TestDrive.TestDriveStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TestDriveRepository extends JpaRepository<TestDrive, Long> {

    // Find all test drives by user id
    List<TestDrive> findByUserId(Long userId);

    // Find all test drives by car id
    List<TestDrive> findByCarId(Long carId);

    // Find all test drives by status
    List<TestDrive> findByTestDriveStatus(TestDriveStatus testDriveStatus);

    // Find all test drives by date
    List<TestDrive> findByTestDriveDate(LocalDate testDriveDate);

    // Find all test drives by user id and status
    List<TestDrive> findByUserIdAndTestDriveStatus(Long userId,
                                                    TestDriveStatus testDriveStatus);

    // Find all test drives by car id and status
    List<TestDrive> findByCarIdAndTestDriveStatus(Long carId,
                                                   TestDriveStatus testDriveStatus);

}