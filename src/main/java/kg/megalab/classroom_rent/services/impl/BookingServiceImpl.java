package kg.megalab.classroom_rent.services.impl;

import kg.megalab.classroom_rent.mappers.BookingMapper;
import kg.megalab.classroom_rent.models.Booking;
import kg.megalab.classroom_rent.models.Room;
import kg.megalab.classroom_rent.models.User;
import kg.megalab.classroom_rent.models.dto.BookingCreateDto;
import kg.megalab.classroom_rent.models.dto.BookingDto;
import kg.megalab.classroom_rent.models.enums.BookingStatus;
import kg.megalab.classroom_rent.repositories.BookingRepo;
import kg.megalab.classroom_rent.services.BookingService;
import kg.megalab.classroom_rent.services.RoomService;
import kg.megalab.classroom_rent.services.UserService;
import org.springframework.stereotype.Service;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepo bookingRepo;
    private final UserService userService;
    private final RoomService roomService;
    private final BookingMapper  bookingMapper;

    public BookingServiceImpl(BookingRepo bookingRepo, UserService userService, RoomService roomService) {
        this.bookingRepo = bookingRepo;
        this.userService = userService;
        this.roomService = roomService;
        this.bookingMapper = BookingMapper.INSTANCE;
    }

    @Override
    public BookingDto book(BookingCreateDto bookingCreateDto) {

        roomService.checkRoomIsAvailable(bookingCreateDto.roomId(), bookingCreateDto.startTime().plusSeconds(1), bookingCreateDto.endTime());

        User user = userService.findUserById(bookingCreateDto.userId());
        Room room = roomService.findRoomById(bookingCreateDto.roomId());

        Booking booking = bookingMapper.toBooking(bookingCreateDto, user, room, BookingStatus.ACTIVE);
        booking = bookingRepo.save(booking);

        return bookingMapper.bookingToBookingDto(booking);
    }
}
