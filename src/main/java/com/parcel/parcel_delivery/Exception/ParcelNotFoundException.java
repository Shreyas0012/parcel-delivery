package com.parcel.parcel_delivery.Exception;

public class ParcelNotFoundException extends RuntimeException{
    public ParcelNotFoundException(String ex){
       super(ex);
    }
}
