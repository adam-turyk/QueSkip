package QueSkip;

import java.time.LocalDate;
import java.time.LocalTime;

public class CollectionSlot {

     private LocalDate date;
     private LocalTime time;
     private int capacity;
     private int spacesBooked;

    //Constructors
    public CollectionSlot(LocalDate date, LocalTime time, int capacity) {
        this.date = date;
        this.time = time;
        setCapacity(capacity);
        this.spacesBooked = 0;
    }

    //Getters
    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getSpacesBooked() {
        return spacesBooked;
    }


    //Setters
    public void setCapacity(int capacity) {
        if(capacity < 0) {
            System.out.println("Capacity cannot be negative.");
        } else {
        this.capacity = capacity;
        }
    }

    //Methods
    public boolean bookSpace() {
        if(spacesBooked < capacity) {
            spacesBooked ++;
            return true;
        } else {
            System.out.println("Slot unavailable, please choose a different time.");
            return false;
        }
    }

    public boolean removeBooking() {
        if(spacesBooked > 0) {
            spacesBooked --;
            return true;
        } else {
            return false;
        }
    }
}


