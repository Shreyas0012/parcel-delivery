package com.parcel.parcel_delivery.Controller;

import com.parcel.parcel_delivery.DTO.ParcelRequestDTO;
import com.parcel.parcel_delivery.DTO.ParcelResponseDTO;
import com.parcel.parcel_delivery.DTO.ParcelUpdateDTO;
import com.parcel.parcel_delivery.Service.ParcelService;
import com.parcel.parcel_delivery.model.Parcel;
import jakarta.validation.Valid;
import lombok.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parcel")
public class ParcelController {

    @Autowired ParcelService Service;

    @PostMapping("/book")
    public ResponseEntity<ParcelResponseDTO> bookParcel(
            @Valid @RequestBody ParcelRequestDTO dto) {

        ParcelResponseDTO parcel = Service.bookParcel(dto);
        System.out.println("Parcel Created");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("Success","booking confirmed")
                .body(parcel);
    }
    public ParcelController(){
        System.out.println("ParcelController Created");
    }

    @GetMapping("/{id}")
    public Parcel getParcel(@PathVariable int id){
        return Service.getParcel(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParcelResponseDTO> updateParcel(@PathVariable int id, @RequestBody ParcelUpdateDTO dto){
        ParcelResponseDTO response = Service.updateParcel(id,dto);

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(response);
    }
}
