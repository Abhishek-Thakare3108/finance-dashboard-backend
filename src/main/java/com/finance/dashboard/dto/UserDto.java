package com.finance.dashboard.dto;

import com.finance.dashboard.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class UserDto {

    public static class Request {
        @NotBlank private String fullName;
        @Email @NotBlank private String email;
        @NotBlank private String password;
        @NotNull private User.Role role;

        public String getFullName()  { return fullName; }
        public String getEmail()     { return email; }
        public String getPassword()  { return password; }
        public User.Role getRole()   { return role; }

        public void setFullName(String v)  { this.fullName = v; }
        public void setEmail(String v)     { this.email = v; }
        public void setPassword(String v)  { this.password = v; }
        public void setRole(User.Role v)   { this.role = v; }
    }

    public static class UpdateRequest {
        @NotBlank private String fullName;
        @NotNull private User.Role role;

        public String getFullName()  { return fullName; }
        public User.Role getRole()   { return role; }

        public void setFullName(String v)  { this.fullName = v; }
        public void setRole(User.Role v)   { this.role = v; }
    }

    public static class Response {
        private Long id;
        private String fullName;
        private String email;
        private User.Role role;
        private User.Status status;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        private Response(Builder b) {
            this.id = b.id; this.fullName = b.fullName; this.email = b.email;
            this.role = b.role; this.status = b.status;
            this.createdAt = b.createdAt; this.updatedAt = b.updatedAt;
        }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private Long id; private String fullName; private String email;
            private User.Role role; private User.Status status;
            private LocalDateTime createdAt; private LocalDateTime updatedAt;

            public Builder id(Long v)              { this.id = v; return this; }
            public Builder fullName(String v)      { this.fullName = v; return this; }
            public Builder email(String v)         { this.email = v; return this; }
            public Builder role(User.Role v)       { this.role = v; return this; }
            public Builder status(User.Status v)   { this.status = v; return this; }
            public Builder createdAt(LocalDateTime v) { this.createdAt = v; return this; }
            public Builder updatedAt(LocalDateTime v) { this.updatedAt = v; return this; }
            public Response build()                { return new Response(this); }
        }

        public Long getId()                  { return id; }
        public String getFullName()          { return fullName; }
        public String getEmail()             { return email; }
        public User.Role getRole()           { return role; }
        public User.Status getStatus()       { return status; }
        public LocalDateTime getCreatedAt()  { return createdAt; }
        public LocalDateTime getUpdatedAt()  { return updatedAt; }
    }
}
