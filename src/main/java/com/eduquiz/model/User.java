package com.eduquiz.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String username;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, length = 255)
    private String password; // bcrypt hashed

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role = Role.USER;

    @Column(name = "avatar_url")
    private String avatarUrl;

    @Column(name = "score_total")
    private Integer scoreTotal = 0;

    private String level;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public User() {}

    public User(Long id, String username, String email, String password, Role role,
                String avatarUrl, Integer scoreTotal, String level, LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
        this.avatarUrl = avatarUrl;
        this.scoreTotal = scoreTotal;
        this.level = level;
        this.createdAt = createdAt;
    }

    // builder-style factory (simple)
    public static UserBuilder builder() {
        return new UserBuilder();
    }

    public static class UserBuilder {
        private Long id;
        private String username;
        private String email;
        private String password;
        private Role role = Role.USER;
        private String avatarUrl;
        private Integer scoreTotal = 0;
        private String level;
        private LocalDateTime createdAt = LocalDateTime.now();

        public UserBuilder id(Long id){ this.id = id; return this; }
        public UserBuilder username(String username){ this.username = username; return this; }
        public UserBuilder email(String email){ this.email = email; return this; }
        public UserBuilder password(String password){ this.password = password; return this; }
        public UserBuilder role(Role role){ this.role = role; return this; }
        public UserBuilder avatarUrl(String avatarUrl){ this.avatarUrl = avatarUrl; return this; }
        public UserBuilder scoreTotal(Integer scoreTotal){ this.scoreTotal = scoreTotal; return this; }
        public UserBuilder level(String level){ this.level = level; return this; }
        public UserBuilder createdAt(LocalDateTime createdAt){ this.createdAt = createdAt; return this; }

        public User build() {
            return new User(id, username, email, password, role, avatarUrl, scoreTotal, level, createdAt);
        }
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public Integer getScoreTotal() { return scoreTotal; }
    public void setScoreTotal(Integer scoreTotal) { this.scoreTotal = scoreTotal; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}