package com.emailAi.services;

import lombok.Data;

@Data
public class EmailRequest {
    private String emailContent;
    private String tone;
}
