package com.byndr.blogbackend.controller.request;

import lombok.Data;
import java.time.LocalDate;

@Data
public class UserRequest {
    private String email;
    private String name;
    private LocalDate startDate;
}
