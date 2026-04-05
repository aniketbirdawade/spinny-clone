package com.spinny.controller;

import com.spinny.dto.BuyerDto;
import com.spinny.entity.Buyer.BuyerStatus;
import com.spinny.service.BuyerService;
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

import java.util.List;

@RestController
@RequestMapping("/api/buyers")
public class BuyerController {

    private final BuyerService buyerService;

    // ─── Constructor Injection ────────────────────
    public BuyerController(BuyerService buyerService) {
        this.buyerService = buyerService;
    }

    // ─── Create Buyer ─────────────────────────────
    // POST http://localhost:8080/api/buyers
    @PostMapping
    public ResponseEntity<BuyerDto> createBuyer(@RequestBody BuyerDto buyerDto) {
        BuyerDto savedBuyer = buyerService.createBuyer(buyerDto);
        return new ResponseEntity<>(savedBuyer, HttpStatus.CREATED);
    }

    // ─── Get Buyer By Id ──────────────────────────
    // GET http://localhost:8080/api/buyers/1
    @GetMapping("/{id}")
    public ResponseEntity<BuyerDto> getBuyerById(@PathVariable Long id) {
        BuyerDto buyerDto = buyerService.getBuyerById(id);
        return new ResponseEntity<>(buyerDto, HttpStatus.OK);
    }

    // ─── Get Buyer By User Id ─────────────────────
    // GET http://localhost:8080/api/buyers/user/1
    @GetMapping("/user/{userId}")
    public ResponseEntity<BuyerDto> getBuyerByUserId(@PathVariable Long userId) {
        BuyerDto buyerDto = buyerService.getBuyerByUserId(userId);
        return new ResponseEntity<>(buyerDto, HttpStatus.OK);
    }

    // ─── Get All Buyers ───────────────────────────
    // GET http://localhost:8080/api/buyers
    @GetMapping
    public ResponseEntity<List<BuyerDto>> getAllBuyers() {
        List<BuyerDto> buyers = buyerService.getAllBuyers();
        return new ResponseEntity<>(buyers, HttpStatus.OK);
    }

    // ─── Get Buyers By Car Id ─────────────────────
    // GET http://localhost:8080/api/buyers/car/1
    @GetMapping("/car/{carId}")
    public ResponseEntity<List<BuyerDto>> getBuyersByCarId(
            @PathVariable Long carId) {
        List<BuyerDto> buyers = buyerService.getBuyersByCarId(carId);
        return new ResponseEntity<>(buyers, HttpStatus.OK);
    }

    // ─── Get Buyers By Status ─────────────────────
    // GET http://localhost:8080/api/buyers/status/ENQUIRED
    @GetMapping("/status/{buyerStatus}")
    public ResponseEntity<List<BuyerDto>> getBuyersByStatus(
            @PathVariable BuyerStatus buyerStatus) {
        List<BuyerDto> buyers = buyerService.getBuyersByStatus(buyerStatus);
        return new ResponseEntity<>(buyers, HttpStatus.OK);
    }

    // ─── Get All Enquiries By User Id ─────────────
    // GET http://localhost:8080/api/buyers/enquiries/user/1
    @GetMapping("/enquiries/user/{userId}")
    public ResponseEntity<List<BuyerDto>> getAllEnquiriesByUserId(
            @PathVariable Long userId) {
        List<BuyerDto> buyers = buyerService.getAllEnquiriesByUserId(userId);
        return new ResponseEntity<>(buyers, HttpStatus.OK);
    }

    // ─── Update Buyer ─────────────────────────────
    // PUT http://localhost:8080/api/buyers/1
    @PutMapping("/{id}")
    public ResponseEntity<BuyerDto> updateBuyer(@PathVariable Long id,
                                                 @RequestBody BuyerDto buyerDto) {
        BuyerDto updatedBuyer = buyerService.updateBuyer(id, buyerDto);
        return new ResponseEntity<>(updatedBuyer, HttpStatus.OK);
    }

    // ─── Delete Buyer ─────────────────────────────
    // DELETE http://localhost:8080/api/buyers/1
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBuyer(@PathVariable Long id) {
        buyerService.deleteBuyer(id);
        return new ResponseEntity<>("Buyer deleted successfully", HttpStatus.OK);
    }

}