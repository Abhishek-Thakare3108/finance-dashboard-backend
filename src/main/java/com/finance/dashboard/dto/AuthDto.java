package com.finance.dashboard.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AuthDto {

    public static class RegisterRequest {
        @NotBlank private String fullName;
        @Email @NotBlank private String email;
        @NotBlank @Size(min = 6) private String password;
        private String role;

        public String getFullName()  { return fullName; }
        public String getEmail()     { return email; }
        public String getPassword()  { return password; }
        public String getRole()      { return role; }

        public void setFullName(String v)  { this.fullName = v; }
        public void setEmail(String v)     { this.email = v; }
        public void setPassword(String v)  { this.password = v; }
        public void setRole(String v)      { this.role = v; }
    }

    public static class LoginRequest {
        @Email @NotBlank private String email;
        @NotBlank private String password;

        public String getEmail()     { return email; }
        public String getPassword()  { return password; }

        public void setEmail(String v)     { this.email = v; }
        public void setPassword(String v)  { this.password = v; }
    }

    public static class AuthResponse {
        private String token;
        private String email;
        private String role;
        private String fullName;

        private AuthResponse(Builder b) {
            this.token = b.token; this.email = b.email;
            this.role = b.role; this.fullName = b.fullName;
        }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String token; private String email; private String role; private String fullName;

            public Builder token(String v)     { this.token = v; return this; }
            public Builder email(String v)     { this.email = v; return this; }
            public Builder role(String v)      { this.role = v; return this; }
            public Builder fullName(String v)  { this.fullName = v; return this; }
            public AuthResponse build()        { return new AuthResponse(this); }
        }

        public String getToken()     { return token; }
        public String getEmail()     { return email; }
        public String getRole()      { return role; }
        public String getFullName()  { return fullName; }
    }
}
