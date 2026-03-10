package atu.ie.oop_exam_summer_50.Exceptions;

public class BookingConflictException extends RuntimeException{
    public BookingConflictException(String message){
        super(message);
    }
}
