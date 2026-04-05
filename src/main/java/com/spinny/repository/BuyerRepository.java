package com.spinny.repository;

import com.spinny.entity.Buyer;
import com.spinny.entity.Buyer.BuyerStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BuyerRepository extends JpaRepository<Buyer, Long> {

    // Find buyer by user id
    Optional<Buyer> findByUserId(Long userId);

    // Find all buyers by car id
    List<Buyer> findByCarId(Long carId);

    // Find all buyers by status
    List<Buyer> findByBuyerStatus(BuyerStatus buyerStatus);

    // Find all buyers by user id
    List<Buyer> findAllByUserId(Long userId);

    // Check if buyer exists by user id and car id
    boolean existsByUserIdAndCarId(Long userId, Long carId);

}