package com.spinny.service.impl;

import com.spinny.dto.BuyerDto;
import com.spinny.entity.Buyer;
import com.spinny.entity.Buyer.BuyerStatus;
import com.spinny.entity.Car;
import com.spinny.entity.User;
import com.spinny.exception.ResourceNotFoundException;
import com.spinny.repository.BuyerRepository;
import com.spinny.repository.CarRepository;
import com.spinny.repository.UserRepository;
import com.spinny.service.BuyerService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BuyerServiceImpl implements BuyerService {

    private final BuyerRepository buyerRepository;
    private final UserRepository userRepository;
    private final CarRepository carRepository;

    // ─── Constructor Injection ────────────────────
    public BuyerServiceImpl(BuyerRepository buyerRepository,
                            UserRepository userRepository,
                            CarRepository carRepository) {
        this.buyerRepository = buyerRepository;
        this.userRepository = userRepository;
        this.carRepository = carRepository;
    }

    // ─── Convert Entity to DTO ────────────────────
    private BuyerDto convertToDto(Buyer buyer) {
        BuyerDto buyerDto = new BuyerDto();
        buyerDto.setId(buyer.getId());
        buyerDto.setUserId(buyer.getUser().getId());
        buyerDto.setCarId(buyer.getCar().getId());
        buyerDto.setBuyerStatus(buyer.getBuyerStatus());
        buyerDto.setRemarks(buyer.getRemarks());
        return buyerDto;
    }

    // ─── Convert DTO to Entity ────────────────────
    private Buyer convertToEntity(BuyerDto buyerDto) {
        Buyer buyer = new Buyer();
        buyer.setId(buyerDto.getId());
        buyer.setBuyerStatus(buyerDto.getBuyerStatus());
        buyer.setRemarks(buyerDto.getRemarks());

        // ─── Set User ─────────────────────────────
        User user = userRepository.findById(buyerDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + buyerDto.getUserId()));
        buyer.setUser(user);

        // ─── Set Car ──────────────────────────────
        Car car = carRepository.findById(buyerDto.getCarId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Car not found with id: " + buyerDto.getCarId()));
        buyer.setCar(car);

        return buyer;
    }

    // ─── Create Buyer ─────────────────────────────
    @Override
    public BuyerDto createBuyer(BuyerDto buyerDto) {
        Buyer buyer = convertToEntity(buyerDto);
        Buyer savedBuyer = buyerRepository.save(buyer);
        return convertToDto(savedBuyer);
    }

    // ─── Get Buyer By Id ──────────────────────────
    @Override
    public BuyerDto getBuyerById(Long id) {
        Buyer buyer = buyerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Buyer not found with id: " + id));
        return convertToDto(buyer);
    }

    // ─── Get Buyer By User Id ─────────────────────
    @Override
    public BuyerDto getBuyerByUserId(Long userId) {
        Buyer buyer = buyerRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Buyer not found with user id: " + userId));
        return convertToDto(buyer);
    }

    // ─── Get All Buyers ───────────────────────────
    @Override
    public List<BuyerDto> getAllBuyers() {
        List<Buyer> buyers = buyerRepository.findAll();
        List<BuyerDto> buyerDtos = new ArrayList<>();
        for (Buyer buyer : buyers) {
            buyerDtos.add(convertToDto(buyer));
        }
        return buyerDtos;
    }

    // ─── Get Buyers By Car Id ─────────────────────
    @Override
    public List<BuyerDto> getBuyersByCarId(Long carId) {
        List<Buyer> buyers = buyerRepository.findByCarId(carId);
        List<BuyerDto> buyerDtos = new ArrayList<>();
        for (Buyer buyer : buyers) {
            buyerDtos.add(convertToDto(buyer));
        }
        return buyerDtos;
    }

    // ─── Get Buyers By Status ─────────────────────
    @Override
    public List<BuyerDto> getBuyersByStatus(BuyerStatus buyerStatus) {
        List<Buyer> buyers = buyerRepository.findByBuyerStatus(buyerStatus);
        List<BuyerDto> buyerDtos = new ArrayList<>();
        for (Buyer buyer : buyers) {
            buyerDtos.add(convertToDto(buyer));
        }
        return buyerDtos;
    }

    // ─── Get All Enquiries By User Id ─────────────
    @Override
    public List<BuyerDto> getAllEnquiriesByUserId(Long userId) {
        List<Buyer> buyers = buyerRepository.findAllByUserId(userId);
        List<BuyerDto> buyerDtos = new ArrayList<>();
        for (Buyer buyer : buyers) {
            buyerDtos.add(convertToDto(buyer));
        }
        return buyerDtos;
    }

    // ─── Update Buyer ─────────────────────────────
    @Override
    public BuyerDto updateBuyer(Long id, BuyerDto buyerDto) {
        Buyer existingBuyer = buyerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Buyer not found with id: " + id));

        existingBuyer.setBuyerStatus(buyerDto.getBuyerStatus());
        existingBuyer.setRemarks(buyerDto.getRemarks());

        // ─── Update Car if changed ─────────────────
        if (buyerDto.getCarId() != null) {
            Car car = carRepository.findById(buyerDto.getCarId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Car not found with id: " + buyerDto.getCarId()));
            existingBuyer.setCar(car);
        }

        Buyer updatedBuyer = buyerRepository.save(existingBuyer);
        return convertToDto(updatedBuyer);
    }

    // ─── Delete Buyer ─────────────────────────────
    @Override
    public void deleteBuyer(Long id) {
        Buyer existingBuyer = buyerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Buyer not found with id: " + id));
        buyerRepository.delete(existingBuyer);
    }

}