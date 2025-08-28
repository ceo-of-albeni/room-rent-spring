package kg.megalab.classroom_rent.services;

import kg.megalab.classroom_rent.models.Room;
import kg.megalab.classroom_rent.models.dto.RoomDto;

import java.time.LocalDateTime;
import java.util.List;

public interface RoomService {
    List<RoomDto> getRoomDto();

    List<RoomDto> findAvailableDtosByPeriod(LocalDateTime startDate, LocalDateTime endDate);
}
