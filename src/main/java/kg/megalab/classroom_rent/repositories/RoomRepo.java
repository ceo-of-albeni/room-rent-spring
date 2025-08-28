package kg.megalab.classroom_rent.repositories;

import kg.megalab.classroom_rent.models.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepo extends JpaRepository<Room, Long> {
}
