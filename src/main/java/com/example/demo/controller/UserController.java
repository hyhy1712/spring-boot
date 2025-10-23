package com.example.demo.controller;

import com.example.demo.dto.message.UserEvent;
import com.example.demo.dto.request.UserCreateRequest;
import com.example.demo.dto.request.UserFilterRequest;
import com.example.demo.dto.request.UserUpdateRequest;
import com.example.demo.dto.response.ApiResponse;
import com.example.demo.dto.response.PageResponse;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.service.AsyncService;
import com.example.demo.service.UserService;
import com.example.demo.ulti.ResponseUltis;
import com.example.demo.validation.group.OnCreate;
import com.example.demo.validation.group.OnUpdate;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users")
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AsyncService asyncService;

    @Autowired
    private KafkaTemplate<String, String> kafkaStringTemplate;

    @Autowired
    private KafkaTemplate<String, UserEvent> kafkaDtoTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<UserResponse>>> index(@ModelAttribute UserFilterRequest request, Pageable pageable) throws InterruptedException {
//        asyncService.sendEmail();
//        System.out.println("Gửi email");
        log.info("dcm");
        log.error("dcm error");
        log.warn("dcm warn");
        return ResponseUltis.success(userService.get(request, pageable));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> store(@Validated(OnCreate.class) @RequestBody UserCreateRequest request) {
        UserResponse userResponse = userService.add(
                request.getName(),
                request.getUsername(),
                request.getAge(),
                request.getBio(),
                request.getPosts(),
                request.getRoles()
        );
        return ResponseUltis.success(userResponse);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> update(@PathVariable Long id, @Validated(OnUpdate.class) @RequestBody UserUpdateRequest request) {
        return ResponseUltis.success(userService.update(id, request));
    }

    @GetMapping("/get-jpql")
    public ResponseEntity<ApiResponse<PageResponse<UserResponse>>> getJpql(@ModelAttribute UserFilterRequest request, Pageable pageable) {
        return ResponseUltis.success(userService.getJpql(request, pageable));
    }

    @PostMapping("/producer-string-kafka")
    public ResponseEntity<ApiResponse<String>> producerStringKafka(@RequestBody String message) throws JsonProcessingException {
//        System.out.println("message là "+ message);
//        kafkaStringTemplate.send("java-topic-string", message);
//        return ResponseUltis.success("Đã producer message " + message);

        UserEvent userEvent = new UserEvent("Ronaldo", "Goat");
        String json = objectMapper.writeValueAsString(userEvent);

        System.out.println("Json là " + json);
        kafkaStringTemplate.send("java-topic-string", json);
        return ResponseUltis.success("Đã producer message " + json);
    }

    @PostMapping("/producer-dto-kafka")
    public ResponseEntity<ApiResponse<String>> producerStringKafka() {
        UserEvent userEvent = new UserEvent("Messi", "Goattttt");
        kafkaDtoTemplate.send("java-topic-string", userEvent);
        return ResponseUltis.success("Đã producer message " + userEvent);
    }

}
