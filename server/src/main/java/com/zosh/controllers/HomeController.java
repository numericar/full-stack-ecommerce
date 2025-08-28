package com.zosh.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zosh.dtos.bases.BaseResponse;

@RestController
@RequestMapping("/api/homes")
public class HomeController {

    @GetMapping
    public ResponseEntity<BaseResponse<String>> getHomes() {
        BaseResponse<String> response = new BaseResponse<>(true, "Successful", "Welcome to eCommerce multiple vendor system.");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
