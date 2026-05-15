package com.amitpathak.bookmyshowmay26.controllers;

import com.amitpathak.bookmyshowmay26.dtos.ResponseStatus;
import com.amitpathak.bookmyshowmay26.dtos.SignUpRequestDto;
import com.amitpathak.bookmyshowmay26.dtos.SignUpResponseDto;
import com.amitpathak.bookmyshowmay26.models.User;
import com.amitpathak.bookmyshowmay26.services.UserService;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    public SignUpResponseDto registerUser(SignUpRequestDto signUpRequestDto) {
        SignUpResponseDto signUpResponseDto = new SignUpResponseDto();
        try
        {
            User user = userService.registerUser(
                    signUpRequestDto.getName(),
                    signUpRequestDto.getEmail(),
                    signUpRequestDto.getPassword());

            signUpResponseDto.setUserId(user.getId());
            signUpResponseDto.setStatus(ResponseStatus.SUCCESS);
            signUpResponseDto.setFailureMessage(null);

        }
        catch(Exception e)
        {
            signUpResponseDto.setStatus(ResponseStatus.FAILURE);
            signUpResponseDto.setFailureMessage(e.getMessage());
        }
        return signUpResponseDto;
    }

}
