package com.spinny.repository;

import com.spinny.entity.Seller;
import com.spinny.entity.Seller.SellerStatus;
import com.spinny.entity.Seller.SellerType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SellerRepository extends JpaRepository<Seller, Long> {

    // Find seller by user id
    Optional<Seller> findByUserId(Long userId);

    // Find sellers by seller type
    List<Seller> findBySellerType(SellerType sellerType);

    // Find sellers by seller status
    List<Seller> findBySellerStatus(SellerStatus sellerStatus);

    // Check if seller exists by user id
    boolean existsByUserId(Long userId);

}