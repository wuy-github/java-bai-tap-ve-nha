package edu.ut.service;

import edu.ut.model.User;

public interface IAuthService {
    User login(String id, String password);
}
