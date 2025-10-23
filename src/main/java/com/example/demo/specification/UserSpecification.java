package com.example.demo.specification;

import com.example.demo.entity.User;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecification {
    public static Specification<User> hasName(String name) {
        return (root, query, cb) -> name == null ? null : cb.like(root.get("name"), "%" + name + "%");
    }
    public static Specification<User> hasUsername(String username) {
        return (root, query, cb) -> username == null ? null : cb.equal(root.get("username"), username);
    }
    public static Specification<User> hasAge(Integer age) {
        return (root, query, cb) -> age == null ? null : cb.equal(root.get("age"), age);
    }
}
