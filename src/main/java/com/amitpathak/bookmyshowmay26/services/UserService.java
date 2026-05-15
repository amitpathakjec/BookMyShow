package com.amitpathak.bookmyshowmay26.services;

import com.amitpathak.bookmyshowmay26.models.User;

public interface UserService {
    User registerUser(String name, String email, String password);
}
