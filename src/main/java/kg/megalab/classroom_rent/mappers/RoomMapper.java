package kg.megalab.classroom_rent.mappers;

import kg.megalab.classroom_rent.models.Room;
import kg.megalab.classroom_rent.models.dto.RoomDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface RoomMapper {

    RoomMapper INSTANCE = Mappers.getMapper(RoomMapper.class);


    @Mapping(source = "id", target = "roomId")
    RoomDto roomToRoomDto(Room room);

    List<RoomDto> roomsToRoomDtos(List<Room> rooms);





}
