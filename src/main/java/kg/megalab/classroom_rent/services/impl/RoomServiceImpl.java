package kg.megalab.classroom_rent.services.impl;

import kg.megalab.classroom_rent.mappers.RoomMapper;
import kg.megalab.classroom_rent.models.Room;
import kg.megalab.classroom_rent.models.dto.RoomDto;
import kg.megalab.classroom_rent.repositories.RoomRepo;
import kg.megalab.classroom_rent.services.RoomService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepo roomRepo;

    private final RoomMapper roomMapper;

    public RoomServiceImpl(RoomRepo roomRepo, RoomMapper roomMapper) {
        this.roomRepo = roomRepo;
        this.roomMapper = roomMapper;
    }

    @Override
    public List<RoomDto> getRoomDto() {
        List<Room> rooms = roomRepo.findAll(Sort.by("capacity"));
        return roomMapper.roomsToRoomDtos(rooms);
    }
}
