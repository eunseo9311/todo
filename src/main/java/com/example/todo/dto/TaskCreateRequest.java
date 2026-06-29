package com.example.todo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskCreateRequest(
        @NotBlank(message = "제목은 비어있을 수 없습니다.")
        @Size(max = 100, message = "제목은 100자를 넘을 수 없습니다.")
        String title
) {
        public static record SignupRequest(
                @NotBlank(message = "이메일은 비어있을 수 없습니다.")
                @Email(message = "이메일 형식이 올바르지 않습니다.")
                String email,

                @NotBlank(message = "비밀번호는 비어있을 수 없습니다.")
                @Size(min = 8, message = "비밀번호는 8자 이상이어야 합니다.")
                String password
        ) {
        }
}