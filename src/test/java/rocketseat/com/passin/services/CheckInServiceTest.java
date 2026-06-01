package rocketseat.com.passin.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import rocketseat.com.passin.domain.attendee.Attendee;
import rocketseat.com.passin.domain.checkin.CheckIn;
import rocketseat.com.passin.domain.checkin.exceptions.CheckInAlreadyExistsException;
import rocketseat.com.passin.repositories.CheckinRepository;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CheckInServiceTest {

    @Mock
    private CheckinRepository checkinRepository;

    private CheckInService checkInService;

    @BeforeEach
    void setUp() {
        checkInService = new CheckInService(checkinRepository);
    }

    @Test
    void registerCheckIn_shouldSaveCheckIn_whenNoExistingCheckIn() {
        Attendee attendee = new Attendee();
        attendee.setId("attendee123");

        when(checkinRepository.findByAttendeeId("attendee123")).thenReturn(Optional.empty());

        checkInService.registerCheckIn(attendee);

        verify(checkinRepository).save(any(CheckIn.class));
    }

    @Test
    void registerCheckIn_shouldThrowException_whenCheckInAlreadyExists() {
        Attendee attendee = new Attendee();
        attendee.setId("attendee123");

        when(checkinRepository.findByAttendeeId("attendee123")).thenReturn(Optional.of(new CheckIn()));

        assertThrows(CheckInAlreadyExistsException.class, () -> checkInService.registerCheckIn(attendee));
        verify(checkinRepository, never()).save(any(CheckIn.class));
    }

    @Test
    void registerCheckIn_shouldSetCorrectValues_whenSavingCheckIn() {
        Attendee attendee = new Attendee();
        attendee.setId("attendee456");

        when(checkinRepository.findByAttendeeId("attendee456")).thenReturn(Optional.empty());

        checkInService.registerCheckIn(attendee);

        verify(checkinRepository).save(argThat(checkIn -> {
            assertEquals(attendee, checkIn.getAttendee());
            assertNotNull(checkIn.getCreatedAt());
            assertTrue(checkIn.getCreatedAt().isBefore(LocalDateTime.now().plusSeconds(1)));
            return true;
        }));
    }

    @Test
    void getCheckIn_shouldReturnOptionalEmpty_whenNoCheckInFound() {
        when(checkinRepository.findByAttendeeId("nonexistent")).thenReturn(Optional.empty());

        Optional<CheckIn> result = checkInService.getCheckIn("nonexistent");

        assertFalse(result.isPresent());
    }

    @Test
    void getCheckIn_shouldReturnCheckIn_whenFound() {
        CheckIn expectedCheckIn = new CheckIn();
        expectedCheckIn.setId(1L);
        when(checkinRepository.findByAttendeeId("existing")).thenReturn(Optional.of(expectedCheckIn));

        Optional<CheckIn> result = checkInService.getCheckIn("existing");

        assertTrue(result.isPresent());
        assertEquals(expectedCheckIn, result.get());
    }

    @Test
    void verifyCheckInExists_shouldThrowException_whenCheckInExists() {
        when(checkinRepository.findByAttendeeId("attendee789")).thenReturn(Optional.of(new CheckIn()));

        assertThrows(CheckInAlreadyExistsException.class, () -> {
            checkInService.getCheckIn("attendee789");
        });
    }
}