package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.User;
import dk.ek.projekt3_gruppe_1.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    // Read
    public User getUserByID(int userId) {
        return userRepo.getUserByID(userId);
    }

}
