package com.example.demo.enums;

import lombok.Getter;

@Getter
public enum ResponseCode {
    SUCCESS(0, "Success"),
    FAIL(1, "Fail"),
    EXCEPTION(503, "Some thing went error"),
    NOT_FOUND(404, "Not found"),
    BAD_REQUEST(400, "Bad request");

    private final int code;
    private final String message;

    ResponseCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
