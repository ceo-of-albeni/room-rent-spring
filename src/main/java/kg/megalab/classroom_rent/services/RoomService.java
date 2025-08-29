package kg.megalab.classroom_rent.services;

import jakarta.validation.constraints.NotNull;
import kg.megalab.classroom_rent.models.Room;
import kg.megalab.classroom_rent.models.dto.RoomDto;

import java.time.LocalDateTime;
import java.util.List;

public interface RoomService {
    List<RoomDto> getRoomDto();

    List<RoomDto> findAvailableDtosByPeriod(LocalDateTime startDate, LocalDateTime endDate);

    Room findRoomById(@NotNull(message = "Укажите ID аудитории") Long roomId);

    void checkRoomIsAvailable(Long roomId, LocalDateTime startDate, LocalDateTime endDate);

}
