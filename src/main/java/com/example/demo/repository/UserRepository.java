package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {
    @EntityGraph(attributePaths = {"profile", "posts", "roles"})
    Page<User> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"profile", "posts", "roles"})
    @Query("SELECT u FROM User u")
    Page<User> findAllByJpql(Pageable pageable);

    //Có 2 roles, 2 posts nhưng load cả posts + roles thì bị ra 4 posts
    @Query("""
                SELECT DISTINCT u
                FROM User u
                JOIN FETCH u.profile p
                JOIN FETCH u.posts po
                JOIN FETCH u.roles r
            """)
    Page<User> findAllByRawJpql(Pageable pageable);

}
