package kg.megalab.classroom_rent.models.dto;

public record RoomDto(
        Long roomId,
        String name,
        int capacity,
        String equipment
) {
}
