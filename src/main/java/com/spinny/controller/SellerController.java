package com.spinny.controller;

import com.spinny.dto.SellerDto;
import com.spinny.entity.Seller.SellerStatus;
import com.spinny.entity.Seller.SellerType;
import com.spinny.service.SellerService;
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
@RequestMapping("/api/sellers")
public class SellerController {

    private final SellerService sellerService;

    // ─── Constructor Injection ────────────────────
    public SellerController(SellerService sellerService) {
        this.sellerService = sellerService;
    }

    // ─── Create Seller ────────────────────────────
    // POST http://localhost:8080/api/sellers
    @PostMapping
    public ResponseEntity<SellerDto> createSeller(@RequestBody SellerDto sellerDto) {
        SellerDto savedSeller = sellerService.createSeller(sellerDto);
        return new ResponseEntity<>(savedSeller, HttpStatus.CREATED);
    }

    // ─── Get Seller By Id ─────────────────────────
    // GET http://localhost:8080/api/sellers/1
    @GetMapping("/{id}")
    public ResponseEntity<SellerDto> getSellerById(@PathVariable Long id) {
        SellerDto sellerDto = sellerService.getSellerById(id);
        return new ResponseEntity<>(sellerDto, HttpStatus.OK);
    }

    // ─── Get Seller By User Id ────────────────────
    // GET http://localhost:8080/api/sellers/user/1
    @GetMapping("/user/{userId}")
    public ResponseEntity<SellerDto> getSellerByUserId(@PathVariable Long userId) {
        SellerDto sellerDto = sellerService.getSellerByUserId(userId);
        return new ResponseEntity<>(sellerDto, HttpStatus.OK);
    }

    // ─── Get All Sellers ──────────────────────────
    // GET http://localhost:8080/api/sellers
    @GetMapping
    public ResponseEntity<List<SellerDto>> getAllSellers() {
        List<SellerDto> sellers = sellerService.getAllSellers();
        return new ResponseEntity<>(sellers, HttpStatus.OK);
    }

    // ─── Update Seller ────────────────────────────
    // PUT http://localhost:8080/api/sellers/1
    @PutMapping("/{id}")
    public ResponseEntity<SellerDto> updateSeller(@PathVariable Long id,
                                                   @RequestBody SellerDto sellerDto) {
        SellerDto updatedSeller = sellerService.updateSeller(id, sellerDto);
        return new ResponseEntity<>(updatedSeller, HttpStatus.OK);
    }

    // ─── Delete Seller ────────────────────────────
    // DELETE http://localhost:8080/api/sellers/1
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSeller(@PathVariable Long id) {
        sellerService.deleteSeller(id);
        return new ResponseEntity<>("Seller deleted successfully", HttpStatus.OK);
    }

    // ─── Get Sellers By Type ──────────────────────
    // GET http://localhost:8080/api/sellers/type/DEALER
    @GetMapping("/type/{sellerType}")
    public ResponseEntity<List<SellerDto>> getSellersByType(
            @PathVariable SellerType sellerType) {
        List<SellerDto> sellers = sellerService.getSellersByType(sellerType);
        return new ResponseEntity<>(sellers, HttpStatus.OK);
    }

    // ─── Get Sellers By Status ────────────────────
    // GET http://localhost:8080/api/sellers/status/ACTIVE
    @GetMapping("/status/{sellerStatus}")
    public ResponseEntity<List<SellerDto>> getSellersByStatus(
            @PathVariable SellerStatus sellerStatus) {
        List<SellerDto> sellers = sellerService.getSellersByStatus(sellerStatus);
        return new ResponseEntity<>(sellers, HttpStatus.OK);
    }

}