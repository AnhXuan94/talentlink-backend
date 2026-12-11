package com.talentlink.talentlinkbackend.exceptions;

public class CustomAccessDeniedException extends RuntimeException {

    public CustomAccessDeniedException(String message) {
        super(message);
    }

    public CustomAccessDeniedException() {
        super("Bạn không có quyền truy cập tài nguyên này");
    }
}