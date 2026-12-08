package de.lindenapotheke.bestandsauskunft.dto;

public class LoginResponse {

    private final String token;
    private final String name;

    public LoginResponse(String token, String name) {
        this.token = token;
        this.name = name;
    }

    public String getToken() {
        return token;
    }

    public String getName() {
        return name;
    }
}
