package com.example.dodanieawatara;

public class User {
    private String firstName;
    private String lastName;
    private int ID;

    public User(String firstName, String lastName, int ID) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ID = ID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getID(){
        return ID;
    }
}
