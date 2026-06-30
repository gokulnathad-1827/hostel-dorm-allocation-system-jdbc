package com.hostel.util;

public class NoVacancyException extends Exception {

    public NoVacancyException() {
        super();
    }

    public NoVacancyException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "NoVacancyException : " + getMessage();
    }
}