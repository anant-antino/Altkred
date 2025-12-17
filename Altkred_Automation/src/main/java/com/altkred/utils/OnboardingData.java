package com.altkred.utils;

public class OnboardingData {
    private String workEmail;
    private String entityIdType;
    private String entityIdNumber;
    private String mobileNumber;
    private String identityPAN;
    private String identityNumberPAN;
    private String identityCIN;
    private String identityNumberCIN;
    private String identityGSTIN;
    private String identityNumberGSTIN;
    private String accountNumber1;
    private String ifscCode1;
    private String accountNumber2;
    private String ifscCode2;
    private String signatoryEmail;
    private String representativeEmail;

    public OnboardingData(String workEmail, String entityIdType, String entityIdNumber, String mobileNumber,
                          String identityPAN, String identityNumberPAN, String identityCIN, String identityNumberCIN,
                          String identityGSTIN, String identityNumberGSTIN, String accountNumber1, String ifscCode1,
                          String accountNumber2, String ifscCode2, String signatoryEmail, String representativeEmail) {
        this.workEmail = workEmail;
        this.entityIdType = entityIdType;
        this.entityIdNumber = entityIdNumber;
        this.mobileNumber = mobileNumber;
        this.identityPAN = identityPAN;
        this.identityNumberPAN = identityNumberPAN;
        this.identityCIN = identityCIN;
        this.identityNumberCIN = identityNumberCIN;
        this.identityGSTIN = identityGSTIN;
        this.identityNumberGSTIN = identityNumberGSTIN;
        this.accountNumber1 = accountNumber1;
        this.ifscCode1 = ifscCode1;
        this.accountNumber2 = accountNumber2;
        this.ifscCode2 = ifscCode2;
        this.signatoryEmail = signatoryEmail;
        this.representativeEmail = representativeEmail;
    }

    // Getters
    public String getWorkEmail() { return workEmail; }
    public String getEntityIdType() { return entityIdType; }
    public String getEntityIdNumber() { return entityIdNumber; }
    public String getMobileNumber() { return mobileNumber; }
    public String getIdentityPAN() { return identityPAN; }
    public String getIdentityNumberPAN() { return identityNumberPAN; }
    public String getIdentityCIN() { return identityCIN; }
    public String getIdentityNumberCIN() { return identityNumberCIN; }
    public String getIdentityGSTIN() { return identityGSTIN; }
    public String getIdentityNumberGSTIN() { return identityNumberGSTIN; }
    public String getAccountNumber1() { return accountNumber1; }
    public String getIfscCode1() { return ifscCode1; }
    public String getAccountNumber2() { return accountNumber2; }
    public String getIfscCode2() { return ifscCode2; }
    public String getSignatoryEmail() { return signatoryEmail; }
    public String getRepresentativeEmail() { return representativeEmail; }
}
