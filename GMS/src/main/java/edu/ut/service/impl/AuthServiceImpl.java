package edu.ut.service.impl;

import edu.ut.model.User;
import edu.ut.repository.Data;
import edu.ut.service.IAuthService;

import java.util.Optional;

public class AuthServiceImpl implements IAuthService {
    private final Data data;

    public AuthServiceImpl(Data data) {
        this.data = data;
    }

    @Override
    public User login(String id, String password) {
        Optional<User> userOptional = data.findUserById(id);
        if (userOptional.isPresent()){
            User user =userOptional.get();
            if (user.checkPassword(password)){
                return user;
            }
        }
        return null;
    }
}
