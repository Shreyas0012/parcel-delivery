package com.parcel.parcel_delivery.Repository;
import com.parcel.parcel_delivery.model.Parcel;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

@Repository

public interface ParcelRepository extends JpaRepository<Parcel, Integer> {
            Optional<Parcel> findByName(String name);
}
