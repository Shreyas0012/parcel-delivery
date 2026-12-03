package com.parcel.parcel_delivery.Controller;

import com.parcel.parcel_delivery.Service.ParcelService;
import com.parcel.parcel_delivery.model.Parcel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping("/customer")
public class CustomerController {
    @Autowired ParcelService Service;
    @GetMapping("/delete/{id}")
    public void DeleteParcel(@PathVariable int id){
        Service.deleteparcel(id);
        System.out.println("deleted "+id);
        return;

    }

    @GetMapping("/search/name")
    public ResponseEntity<Parcel> searchparcel(@RequestParam String name){
       Parcel p=Service.searchparcel(name);
       return ResponseEntity
               .status(HttpStatus.OK)
               .body(p);
    }


}
