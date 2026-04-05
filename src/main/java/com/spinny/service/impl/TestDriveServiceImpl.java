package com.spinny.service.impl;

import com.spinny.dto.TestDriveDto;
import com.spinny.entity.Car;
import com.spinny.entity.TestDrive;
import com.spinny.entity.TestDrive.TestDriveStatus;
import com.spinny.entity.User;
import com.spinny.exception.ResourceNotFoundException;
import com.spinny.repository.CarRepository;
import com.spinny.repository.TestDriveRepository;
import com.spinny.repository.UserRepository;
import com.spinny.service.TestDriveService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class TestDriveServiceImpl implements TestDriveService {

    private final TestDriveRepository testDriveRepository;
    private final UserRepository userRepository;
    private final CarRepository carRepository;

    // ─── Constructor Injection ────────────────────
    public TestDriveServiceImpl(TestDriveRepository testDriveRepository,
                                UserRepository userRepository,
                                CarRepository carRepository) {
        this.testDriveRepository = testDriveRepository;
        this.userRepository = userRepository;
        this.carRepository = carRepository;
    }

    // ─── Convert Entity to DTO ────────────────────
    private TestDriveDto convertToDto(TestDrive testDrive) {
        TestDriveDto testDriveDto = new TestDriveDto();
        testDriveDto.setId(testDrive.getId());
        testDriveDto.setUserId(testDrive.getUser().getId());
        testDriveDto.setCarId(testDrive.getCar().getId());
        testDriveDto.setTestDriveDate(testDrive.getTestDriveDate());
        testDriveDto.setTestDriveTime(testDrive.getTestDriveTime());
        testDriveDto.setLocation(testDrive.getLocation());
        testDriveDto.setTestDriveStatus(testDrive.getTestDriveStatus());
        testDriveDto.setRemarks(testDrive.getRemarks());
        return testDriveDto;
    }

    // ─── Convert DTO to Entity ────────────────────
    private TestDrive convertToEntity(TestDriveDto testDriveDto) {
        TestDrive testDrive = new TestDrive();
        testDrive.setId(testDriveDto.getId());
        testDrive.setTestDriveDate(testDriveDto.getTestDriveDate());
        testDrive.setTestDriveTime(testDriveDto.getTestDriveTime());
        testDrive.setLocation(testDriveDto.getLocation());
        testDrive.setTestDriveStatus(testDriveDto.getTestDriveStatus());
        testDrive.setRemarks(testDriveDto.getRemarks());

        // ─── Set User ─────────────────────────────
        User user = userRepository.findById(testDriveDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + testDriveDto.getUserId()));
        testDrive.setUser(user);

        // ─── Set Car ──────────────────────────────
        Car car = carRepository.findById(testDriveDto.getCarId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Car not found with id: " + testDriveDto.getCarId()));
        testDrive.setCar(car);

        return testDrive;
    }

    // ─── Book Test Drive ──────────────────────────
    @Override
    public TestDriveDto bookTestDrive(TestDriveDto testDriveDto) {
        // set status as PENDING when booking
        testDriveDto.setTestDriveStatus(TestDriveStatus.PENDING);
        TestDrive testDrive = convertToEntity(testDriveDto);
        TestDrive savedTestDrive = testDriveRepository.save(testDrive);
        return convertToDto(savedTestDrive);
    }

    // ─── Get TestDrive By Id ──────────────────────
    @Override
    public TestDriveDto getTestDriveById(Long id) {
        TestDrive testDrive = testDriveRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "TestDrive not found with id: " + id));
        return convertToDto(testDrive);
    }

    // ─── Get All TestDrives ───────────────────────
    @Override
    public List<TestDriveDto> getAllTestDrives() {
        List<TestDrive> testDrives = testDriveRepository.findAll();
        List<TestDriveDto> testDriveDtos = new ArrayList<>();
        for (TestDrive testDrive : testDrives) {
            testDriveDtos.add(convertToDto(testDrive));
        }
        return testDriveDtos;
    }

    // ─── Get TestDrives By User Id ────────────────
    @Override
    public List<TestDriveDto> getTestDrivesByUserId(Long userId) {
        List<TestDrive> testDrives = testDriveRepository.findByUserId(userId);
        List<TestDriveDto> testDriveDtos = new ArrayList<>();
        for (TestDrive testDrive : testDrives) {
            testDriveDtos.add(convertToDto(testDrive));
        }
        return testDriveDtos;
    }

    // ─── Get TestDrives By Car Id ─────────────────
    @Override
    public List<TestDriveDto> getTestDrivesByCarId(Long carId) {
        List<TestDrive> testDrives = testDriveRepository.findByCarId(carId);
        List<TestDriveDto> testDriveDtos = new ArrayList<>();
        for (TestDrive testDrive : testDrives) {
            testDriveDtos.add(convertToDto(testDrive));
        }
        return testDriveDtos;
    }

    // ─── Get TestDrives By Status ─────────────────
    @Override
    public List<TestDriveDto> getTestDrivesByStatus(TestDriveStatus testDriveStatus) {
        List<TestDrive> testDrives = testDriveRepository
                .findByTestDriveStatus(testDriveStatus);
        List<TestDriveDto> testDriveDtos = new ArrayList<>();
        for (TestDrive testDrive : testDrives) {
            testDriveDtos.add(convertToDto(testDrive));
        }
        return testDriveDtos;
    }

    // ─── Get TestDrives By Date ───────────────────
    @Override
    public List<TestDriveDto> getTestDrivesByDate(LocalDate testDriveDate) {
        List<TestDrive> testDrives = testDriveRepository
                .findByTestDriveDate(testDriveDate);
        List<TestDriveDto> testDriveDtos = new ArrayList<>();
        for (TestDrive testDrive : testDrives) {
            testDriveDtos.add(convertToDto(testDrive));
        }
        return testDriveDtos;
    }

    // ─── Get TestDrives By UserId And Status ──────
    @Override
    public List<TestDriveDto> getTestDrivesByUserIdAndStatus(
            Long userId, TestDriveStatus testDriveStatus) {
        List<TestDrive> testDrives = testDriveRepository
                .findByUserIdAndTestDriveStatus(userId, testDriveStatus);
        List<TestDriveDto> testDriveDtos = new ArrayList<>();
        for (TestDrive testDrive : testDrives) {
            testDriveDtos.add(convertToDto(testDrive));
        }
        return testDriveDtos;
    }

    // ─── Get TestDrives By CarId And Status ───────
    @Override
    public List<TestDriveDto> getTestDrivesByCarIdAndStatus(
            Long carId, TestDriveStatus testDriveStatus) {
        List<TestDrive> testDrives = testDriveRepository
                .findByCarIdAndTestDriveStatus(carId, testDriveStatus);
        List<TestDriveDto> testDriveDtos = new ArrayList<>();
        for (TestDrive testDrive : testDrives) {
            testDriveDtos.add(convertToDto(testDrive));
        }
        return testDriveDtos;
    }

    // ─── Update TestDrive ─────────────────────────
    @Override
    public TestDriveDto updateTestDrive(Long id, TestDriveDto testDriveDto) {
        TestDrive existingTestDrive = testDriveRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "TestDrive not found with id: " + id));

        existingTestDrive.setTestDriveDate(testDriveDto.getTestDriveDate());
        existingTestDrive.setTestDriveTime(testDriveDto.getTestDriveTime());
        existingTestDrive.setLocation(testDriveDto.getLocation());
        existingTestDrive.setTestDriveStatus(testDriveDto.getTestDriveStatus());
        existingTestDrive.setRemarks(testDriveDto.getRemarks());

        TestDrive updatedTestDrive = testDriveRepository.save(existingTestDrive);
        return convertToDto(updatedTestDrive);
    }

    // ─── Cancel TestDrive ─────────────────────────
    @Override
    public TestDriveDto cancelTestDrive(Long id) {
        TestDrive existingTestDrive = testDriveRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "TestDrive not found with id: " + id));

        // just change status to CANCELLED
        existingTestDrive.setTestDriveStatus(TestDriveStatus.CANCELLED);

        TestDrive cancelledTestDrive = testDriveRepository.save(existingTestDrive);
        return convertToDto(cancelledTestDrive);
    }

    // ─── Delete TestDrive ─────────────────────────
    @Override
    public void deleteTestDrive(Long id) {
        TestDrive existingTestDrive = testDriveRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "TestDrive not found with id: " + id));
        testDriveRepository.delete(existingTestDrive);
    }

}