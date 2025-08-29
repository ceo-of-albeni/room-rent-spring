package kg.megalab.classroom_rent.services;

import jakarta.validation.Valid;
import kg.megalab.classroom_rent.models.dto.BookingCreateDto;
import kg.megalab.classroom_rent.models.dto.BookingDto;

public interface BookingService {
    BookingDto book(@Valid BookingCreateDto bookingCreateDto);
}
