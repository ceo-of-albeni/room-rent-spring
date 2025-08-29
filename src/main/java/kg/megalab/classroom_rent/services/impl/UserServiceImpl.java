package kg.megalab.classroom_rent.services.impl;

import kg.megalab.classroom_rent.exceptions.UserNotFound;
import kg.megalab.classroom_rent.models.User;
import kg.megalab.classroom_rent.repositories.UserRepo;
import kg.megalab.classroom_rent.services.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public User findUserById(Long userId) {
        return userRepo.findById(userId).orElseThrow(UserNotFound::new);
    }
}
