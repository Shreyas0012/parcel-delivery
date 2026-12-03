package com.parcel.parcel_delivery.Service;
import java.time.LocalDate;
import com.parcel.parcel_delivery.DTO.ParcelRequestDTO;
import com.parcel.parcel_delivery.DTO.ParcelResponseDTO;
import com.parcel.parcel_delivery.DTO.ParcelUpdateDTO;
import com.parcel.parcel_delivery.Exception.InvalidWeightException;
import com.parcel.parcel_delivery.Exception.ItemNotFoundException;
import com.parcel.parcel_delivery.Exception.ParcelNotFoundException;
import com.parcel.parcel_delivery.Repository.ParcelRepository;
import com.parcel.parcel_delivery.model.Parcel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParcelService {
    @Autowired
    ParcelRepository repository;


    public ParcelResponseDTO bookParcel(ParcelRequestDTO dto) {

        Parcel parcel = new Parcel();

        parcel.setSender(dto.getSender());
        parcel.setReceiver(dto.getReceiver());
        parcel.setWeight(dto.getWeight());
        parcel.setDestination(dto.getDestination());
        parcel.setStatus("Booked");

        if (parcel.getWeight() < 0 || parcel.getWeight() > 500) {
            throw new InvalidWeightException("Weight does not match the terms");
        }
        Parcel savedParcel = repository.save(parcel);

        ParcelResponseDTO response =new ParcelResponseDTO();
        response.setDestination(savedParcel.getDestination());
        response.setId(savedParcel.getId());
        response.setStatus(savedParcel.getStatus());
        response.setSender(savedParcel.getSender());
        response.setReceiver(savedParcel.getReceiver());
        response.setWeight(savedParcel.getWeight());
        response.setDestination(savedParcel.getDestination());

        return response;

    }
    public Parcel getParcel(int id){
        return repository.findById(id).orElseThrow(null);
    }
    public void deleteparcel(int id){
        Parcel parcel=repository.findById(id)
                .orElseThrow(()-> new ParcelNotFoundException("Parcel with id "+id+" not found"));
        repository.delete(parcel);
    }

    public Parcel searchparcel(String name){
        Parcel parcel= repository.findByName(name)
                .orElseThrow(()-> new ItemNotFoundException(name+"Item Not Available"));
        return parcel;
    }

    public ParcelResponseDTO updateParcel(int id ,ParcelUpdateDTO dto){
        Parcel p=repository.findById(id).orElseThrow(()->new ParcelNotFoundException("Parcel Not Found"));
        if (dto.getDestination()!=null) {
            p.setDestination(dto.getDestination());
        }
        if(dto.getDate()!=null){
            p.setDate(dto.getDate());
        }
        if(dto.getReceiver()!=null) {
            p.setReceiver(dto.getReceiver());
        }
        Parcel savedParcel =repository.save(p);
        ParcelResponseDTO response = new ParcelResponseDTO();
        response.setDate(savedParcel.getDate());
        response.setDestination(savedParcel.getDestination());
        response.setId(savedParcel.getId());
        response.setStatus(savedParcel.getStatus());
        response.setSender(savedParcel.getSender());
        response.setReceiver(savedParcel.getReceiver());
        response.setWeight(savedParcel.getWeight());

        return response;
    }
}