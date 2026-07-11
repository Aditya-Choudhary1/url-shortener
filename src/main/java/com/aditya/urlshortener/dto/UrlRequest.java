package com.aditya.urlshortener.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UrlRequest {

    @NotBlank(message = "originalUrl must not be empty")
    private String originalUrl;
}