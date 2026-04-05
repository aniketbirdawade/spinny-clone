package com.spinny.service;

import com.spinny.dto.BuyerDto;
import com.spinny.entity.Buyer.BuyerStatus;

import java.util.List;

public interface BuyerService {

    // Create new buyer enquiry
    BuyerDto createBuyer(BuyerDto buyerDto);

    // Get buyer by id
    BuyerDto getBuyerById(Long id);

    // Get buyer by user id
    BuyerDto getBuyerByUserId(Long userId);

    // Get all buyers
    List<BuyerDto> getAllBuyers();

    // Get all buyers by car id
    List<BuyerDto> getBuyersByCarId(Long carId);

    // Get all buyers by status
    List<BuyerDto> getBuyersByStatus(BuyerStatus buyerStatus);

    // Get all enquiries by user id
    List<BuyerDto> getAllEnquiriesByUserId(Long userId);

    // Update buyer
    BuyerDto updateBuyer(Long id, BuyerDto buyerDto);

    // Delete buyer
    void deleteBuyer(Long id);

}