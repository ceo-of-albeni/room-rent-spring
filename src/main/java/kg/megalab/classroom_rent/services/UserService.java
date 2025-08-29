package kg.megalab.classroom_rent.services;

import jakarta.validation.constraints.NotNull;
import kg.megalab.classroom_rent.models.User;

public interface UserService {
    User findUserById(@NotNull(message = "Укажите ID сотрудника") Long userId);
}
