package com.mahdi.memberapi.dto;

public class MemberPageDTO {

    private String firstName;
    private String lastName;
    private String address;
    private String email;
    private String phone;

    public MemberPageDTO(String firstName, String lastName, String address, String email, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.email = email;
        this.phone = phone;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getAddress() { return address; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}