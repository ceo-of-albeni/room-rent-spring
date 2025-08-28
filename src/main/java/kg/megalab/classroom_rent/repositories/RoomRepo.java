package kg.megalab.classroom_rent.repositories;

import kg.megalab.classroom_rent.models.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepo extends JpaRepository<Room, Long> {
}
