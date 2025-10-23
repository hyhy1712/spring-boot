package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String username;
    private int age;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Profile profile;

    //orphanRemoval = true sẽ xóa bản ghi của con thẳng trong database
    //orphanRemoval = false ( mặc định ) thì chỉ update lại user_id = null thôi
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
//    @Fetch(FetchMode.SUBSELECT)
    private List<Post> posts = new ArrayList<>();

    @ManyToMany()
    @JoinTable(
            name = "user_role", // bảng trung gian
            joinColumns = @JoinColumn(name = "user_id"),           // khóa ngoại đến User
            inverseJoinColumns = @JoinColumn(name = "role_id")   // khóa ngoại đến Role,
    )
//    @Fetch(FetchMode.SUBSELECT)
    private Set<Role> roles = new HashSet<>();

    public User(String name, String username, int age) {
        this.name = name;
        this.username = username;
        this.age = age;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;

        if (profile != null) {
            profile.setUser(this);
        }
    }

    public void setPosts(List<Post> posts) {
        this.posts.forEach((post) -> post.setUser(null));
        this.posts.clear();

        if (posts != null) {
            posts.forEach((post) -> post.setUser(this));
            this.posts.addAll(posts);
        }
    }

    public void setRoles(Set<Role> roles) {
        this.roles.clear();

        if (roles != null) {
            this.roles.addAll(roles);
        }
    }
}