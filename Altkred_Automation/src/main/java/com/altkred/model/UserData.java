package com.altkred.model;

public class UserData {

    public String workEmail;
    public String entityType;
    public String entityId;
    public String mobileNumber;
    public boolean isRegistered;

    public UserData(String[] row) {
        this.workEmail = row[0];
        this.entityType = row[1];
        this.entityId = row[2];
        this.mobileNumber = row[3];
        this.isRegistered = row[4].equalsIgnoreCase("YES");
    }
}
