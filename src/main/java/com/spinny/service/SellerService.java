package com.spinny.service;

import com.spinny.dto.SellerDto;
import com.spinny.entity.Seller.SellerStatus;
import com.spinny.entity.Seller.SellerType;

import java.util.List;

public interface SellerService {

    // Create new seller
    SellerDto createSeller(SellerDto sellerDto);

    // Get seller by id
    SellerDto getSellerById(Long id);

    // Get seller by user id
    SellerDto getSellerByUserId(Long userId);

    // Get all sellers
    List<SellerDto> getAllSellers();

    // Update seller
    SellerDto updateSeller(Long id, SellerDto sellerDto);

    // Delete seller
    void deleteSeller(Long id);

    // Get sellers by type
    List<SellerDto> getSellersByType(SellerType sellerType);

    // Get sellers by status
    List<SellerDto> getSellersByStatus(SellerStatus sellerStatus);

}