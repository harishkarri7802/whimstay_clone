package com.whimstay.dto;

import com.whimstay.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserInternalDto {
    private String id;
    private String name;
    private String email;
    private String password;
    private String phoneNumber;
    private String role;
    private LocalDate createdAt;
    private LocalDate updateAt;
}
