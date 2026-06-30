package com.hostel.util;

public class ActiveAllocationException extends Exception {

    public ActiveAllocationException() {
        super();
    }

    public ActiveAllocationException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "ActiveAllocationException : " + getMessage();
    }
}