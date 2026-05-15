package com.amitpathak.bookmyshowmay26.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpResponseDto {
    ResponseStatus status;
    private long userId;
    private String failureMessage;
}
