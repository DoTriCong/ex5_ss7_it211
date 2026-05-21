package com.restaurant.ex5_ss7.exception;

public class HighRiskException extends RuntimeException {

    public HighRiskException(String message) {
        super(message);
    }
}