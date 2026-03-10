package atu.ie.oop_exam_summer_50.Exceptions;

public class BookingNotFound extends RuntimeException{
    public BookingNotFound(String message){
        super(message);
    }
}
