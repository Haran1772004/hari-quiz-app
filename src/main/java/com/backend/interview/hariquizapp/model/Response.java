package com.backend.interview.hariquizapp.model;

import lombok.Data;
import lombok.RequiredArgsConstructor;



@Data
@RequiredArgsConstructor
public class Response {
    private Integer id;
    private String response;
}
