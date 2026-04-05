package com.spinny.service.impl;

import com.spinny.dto.SellerDto;
import com.spinny.entity.Seller;
import com.spinny.entity.Seller.SellerStatus;
import com.spinny.entity.Seller.SellerType;
import com.spinny.entity.User;
import com.spinny.exception.ResourceNotFoundException;
import com.spinny.repository.SellerRepository;
import com.spinny.repository.UserRepository;
import com.spinny.service.SellerService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SellerServiceImpl implements SellerService {

    private final SellerRepository sellerRepository;
    private final UserRepository userRepository;

    // ─── Constructor Injection ────────────────────
    public SellerServiceImpl(SellerRepository sellerRepository,
                             UserRepository userRepository) {
        this.sellerRepository = sellerRepository;
        this.userRepository = userRepository;
    }

    // ─── Convert Entity to DTO ────────────────────
    private SellerDto convertToDto(Seller seller) {
        SellerDto sellerDto = new SellerDto();
        sellerDto.setId(seller.getId());
        sellerDto.setUserId(seller.getUser().getId());
        sellerDto.setShopName(seller.getShopName());
        sellerDto.setShopAddress(seller.getShopAddress());
        sellerDto.setGstin(seller.getGstin());
        sellerDto.setSellerType(seller.getSellerType());
        sellerDto.setSellerStatus(seller.getSellerStatus());
        return sellerDto;
    }

    // ─── Convert DTO to Entity ────────────────────
    private Seller convertToEntity(SellerDto sellerDto) {
        Seller seller = new Seller();
        seller.setId(sellerDto.getId());
        seller.setShopName(sellerDto.getShopName());
        seller.setShopAddress(sellerDto.getShopAddress());
        seller.setGstin(sellerDto.getGstin());
        seller.setSellerType(sellerDto.getSellerType());
        seller.setSellerStatus(sellerDto.getSellerStatus());

        // Find user and set
        User user = userRepository.findById(sellerDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + sellerDto.getUserId()));
        seller.setUser(user);

        return seller;
    }

    // ─── Create Seller ────────────────────────────
    @Override
    public SellerDto createSeller(SellerDto sellerDto) {
        Seller seller = convertToEntity(sellerDto);
        Seller savedSeller = sellerRepository.save(seller);
        return convertToDto(savedSeller);
    }

    // ─── Get Seller By Id ─────────────────────────
    @Override
    public SellerDto getSellerById(Long id) {
        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Seller not found with id: " + id));
        return convertToDto(seller);
    }

    // ─── Get Seller By User Id ────────────────────
    @Override
    public SellerDto getSellerByUserId(Long userId) {
        Seller seller = sellerRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Seller not found with user id: " + userId));
        return convertToDto(seller);
    }

    // ─── Get All Sellers ──────────────────────────
    @Override
    public List<SellerDto> getAllSellers() {
        List<Seller> sellers = sellerRepository.findAll();
        List<SellerDto> sellerDtos = new ArrayList<>();
        for (Seller seller : sellers) {
            sellerDtos.add(convertToDto(seller));
        }
        return sellerDtos;
    }

    // ─── Update Seller ────────────────────────────
    @Override
    public SellerDto updateSeller(Long id, SellerDto sellerDto) {
        Seller existingSeller = sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Seller not found with id: " + id));

        existingSeller.setShopName(sellerDto.getShopName());
        existingSeller.setShopAddress(sellerDto.getShopAddress());
        existingSeller.setGstin(sellerDto.getGstin());
        existingSeller.setSellerType(sellerDto.getSellerType());
        existingSeller.setSellerStatus(sellerDto.getSellerStatus());

        Seller updatedSeller = sellerRepository.save(existingSeller);
        return convertToDto(updatedSeller);
    }

    // ─── Delete Seller ────────────────────────────
    @Override
    public void deleteSeller(Long id) {
        Seller existingSeller = sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Seller not found with id: " + id));
        sellerRepository.delete(existingSeller);
    }

    // ─── Get Sellers By Type ──────────────────────
    @Override
    public List<SellerDto> getSellersByType(SellerType sellerType) {
        List<Seller> sellers = sellerRepository.findBySellerType(sellerType);
        List<SellerDto> sellerDtos = new ArrayList<>();
        for (Seller seller : sellers) {
            sellerDtos.add(convertToDto(seller));
        }
        return sellerDtos;
    }

    // ─── Get Sellers By Status ────────────────────
    @Override
    public List<SellerDto> getSellersByStatus(SellerStatus sellerStatus) {
        List<Seller> sellers = sellerRepository.findBySellerStatus(sellerStatus);
        List<SellerDto> sellerDtos = new ArrayList<>();
        for (Seller seller : sellers) {
            sellerDtos.add(convertToDto(seller));
        }
        return sellerDtos;
    }

}