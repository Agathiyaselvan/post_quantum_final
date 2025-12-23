package com.pqc.fido2.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DashboardDataResponse {
    @JsonProperty("user")
    private String user;

    @JsonProperty("displayName")
    private String displayName;

    @JsonProperty("rsaPublicKey")
    private String rsaPublicKey;

    @JsonProperty("dilithiumPublicKey")
    private String dilithiumPublicKey;

    @JsonProperty("cryptoType")
    private String cryptoType;

    @JsonProperty("keySize")
    private String keySize;

    @JsonProperty("nistLevel")
    private String nistLevel;

    // Constructors
    public DashboardDataResponse() {}

    public DashboardDataResponse(String user, String displayName, String rsaPublicKey, 
                                String dilithiumPublicKey, String cryptoType) {
        this.user = user;
        this.displayName = displayName;
        this.rsaPublicKey = rsaPublicKey;
        this.dilithiumPublicKey = dilithiumPublicKey;
        this.cryptoType = cryptoType;
        this.keySize = "3072 | 4000(private key)";
        this.nistLevel = "Level 3";
    }

    // Getters and Setters
    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getRsaPublicKey() {
        return rsaPublicKey;
    }

    public void setRsaPublicKey(String rsaPublicKey) {
        this.rsaPublicKey = rsaPublicKey;
    }

    public String getDilithiumPublicKey() {
        return dilithiumPublicKey;
    }

    public void setDilithiumPublicKey(String dilithiumPublicKey) {
        this.dilithiumPublicKey = dilithiumPublicKey;
    }

    public String getCryptoType() {
        return cryptoType;
    }

    public void setCryptoType(String cryptoType) {
        this.cryptoType = cryptoType;
    }

    public String getKeySize() {
        return keySize;
    }

    public void setKeySize(String keySize) {
        this.keySize = keySize;
    }

    public String getNistLevel() {
        return nistLevel;
    }

    public void setNistLevel(String nistLevel) {
        this.nistLevel = nistLevel;
    }
}

