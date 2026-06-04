package com.example.studentmanager.advice;

import com.example.studentmanager.exception.StudentNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Xử lý lỗi 404 cho StudentNotFoundException
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleStudentNotFound(StudentNotFoundException ex) {
        // YÊU CẦU: Log WARN khi không tìm thấy sinh viên
        log.warn("[SLF4J-WARN] Đã bắt được ngoại lệ StudentNotFoundException: {}", ex.getMessage());

        Map<String, Object> errorBody = new HashMap<>();
        errorBody.put("error", ex.getMessage());
        errorBody.put("status", HttpStatus.NOT_FOUND.value());

        return new ResponseEntity<>(errorBody, HttpStatus.NOT_FOUND);
    }

    // Xử lý các lỗi Runtime / Hệ thống không mong muốn
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleAllUncaughtException(Exception ex) {
        // YÊU CẦU: Log ERROR cho lỗi không mong muốn
        log.error("[SLF4J-ERROR] Lỗi hệ thống nghiêm trọng hoặc không mong muốn xảy ra: ", ex);

        Map<String, Object> errorBody = new HashMap<>();
        errorBody.put("error", "Đã xảy ra lỗi hệ thống nội bộ. Vui lòng thử lại sau.");
        errorBody.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());

        return new ResponseEntity<>(errorBody, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

