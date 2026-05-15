package com.amitpathak.bookmyshowmay26;

import com.amitpathak.bookmyshowmay26.controllers.UserController;
import com.amitpathak.bookmyshowmay26.dtos.SignUpRequestDto;
import com.amitpathak.bookmyshowmay26.dtos.SignUpResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class BookMyShowMay26Application implements CommandLineRunner {

    private final UserController userController;

    public BookMyShowMay26Application(UserController userController) {
        this.userController = userController;
    }


    @Override
    public void run(String... args) throws Exception {
        SignUpRequestDto signUpRequestDto = new SignUpRequestDto();
        signUpRequestDto.setName("Rohan");
        signUpRequestDto.setEmail("rohan@gmail.com");
        signUpRequestDto.setPassword("password");

        SignUpResponseDto signUpResponseDto = userController.registerUser(signUpRequestDto);
        System.out.println(signUpResponseDto.getFailureMessage());

    }

    public static void main(String[] args)
    {
        SpringApplication.run(BookMyShowMay26Application.class, args);

    }

}
