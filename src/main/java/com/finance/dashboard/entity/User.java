package com.finance.dashboard.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum Role { VIEWER, ANALYST, ADMIN }
    public enum Status { ACTIVE, INACTIVE }

    public User() {}

    private User(Builder b) {
        this.fullName = b.fullName;
        this.email = b.email;
        this.password = b.password;
        this.role = b.role;
        this.status = b.status;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String fullName;
        private String email;
        private String password;
        private Role role;
        private Status status;

        public Builder fullName(String v)  { this.fullName = v; return this; }
        public Builder email(String v)     { this.email = v; return this; }
        public Builder password(String v)  { this.password = v; return this; }
        public Builder role(Role v)        { this.role = v; return this; }
        public Builder status(Status v)    { this.status = v; return this; }
        public User build()                { return new User(this); }
    }

    public Long getId()                  { return id; }
    public String getFullName()          { return fullName; }
    public String getEmail()             { return email; }
    public String getPassword()          { return password; }
    public Role getRole()                { return role; }
    public Status getStatus()            { return status; }
    public LocalDateTime getCreatedAt()  { return createdAt; }
    public LocalDateTime getUpdatedAt()  { return updatedAt; }

    public void setFullName(String v)    { this.fullName = v; }
    public void setEmail(String v)       { this.email = v; }
    public void setPassword(String v)    { this.password = v; }
    public void setRole(Role v)          { this.role = v; }
    public void setStatus(Status v)      { this.status = v; }
}
