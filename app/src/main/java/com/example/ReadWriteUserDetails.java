package com.example;

public class ReadWriteUserDetails {
    public String fullname, address, mobilenumber;

    public ReadWriteUserDetails() {
    }

    public ReadWriteUserDetails(String textfullname, String textaddress, String textmobile){
        this.fullname= textfullname;
        this.address= textaddress;
        this.mobilenumber=textmobile;
    }
}
