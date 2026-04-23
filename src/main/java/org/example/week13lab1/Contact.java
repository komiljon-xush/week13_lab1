package org.example.week13lab1;

public class Contact {
    private String name;
    private String phone;
    private String email;

    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }


    @Override
    public String toString() {
        return name + " " + phone + "@" + email;
    }

    public String toFileString() {
        return name + "|" + phone + "|" + email;
    }
}