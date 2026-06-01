```java
package rocketseat.com.passin.services;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendeeServiceTest {

    @Mock
    private AttendeeRepository attendeeRepository;

    @Mock
    private CheckInService checkInService;

    @InjectMocks
    private AttendeeService attendeeService;

    @BeforeEach
    void setup() {
        when(attendeeRepository.findByEventId(any())).thenReturn(List.of(new Attendee()));
        when(attendeeRepository.findById(any())).thenReturn(Optional.of(new Attendee()));
        when(checkInService.getCheckIn(any())).thenReturn(Optional.of(new CheckIn(LocalDateTime.now())));
    }

    @Test
    void getAllAttendeesFromEvent_ReturnsAttendeesList() {
        List<Attendee> attendees = attendeeService.getAllAttendeesFromEvent("eventId");
        assertThat(attendees).isNotNull();
        assertThat(attendees).isNotEmpty();
    }

    @Test
    void getAllAttendeesFromEvent_ReturnsEmptyList_WhenNoAttendees() {
        when(attendeeRepository.findByEventId(any())).thenReturn(List.of());
        List<Attendee> attendees = attendeeService.getAllAttendeesFromEvent("eventId");
        assertThat(attendees).isNotNull();
        assertThat(attendees).isEmpty();
    }

    @Test
    void getEventsAttendee_ReturnsAttendeesListResponseDTO() {
        AttendeesListResponseDTO attendeesListResponseDTO = attendeeService.getEventsAttendee("eventId");
        assertThat(attendeesListResponseDTO).isNotNull();
        assertThat(attendeesListResponseDTO.getAttendeeDetailsList()).isNotEmpty();
    }

    @Test
    void getEventsAttendee_ReturnsEmptyAttendeesListResponseDTO_WhenNoAttendees() {
        when(attendeeRepository.findByEventId(any())).thenReturn(List.of());
        AttendeesListResponseDTO attendeesListResponseDTO = attendeeService.getEventsAttendee("eventId");
        assertThat(attendeesListResponseDTO).isNotNull();
        assertThat(attendeesListResponseDTO.getAttendeeDetailsList()).isEmpty();
    }

    @Test
    void verifyAttendeeSubscription_ThrowsAttendeeAlreadyExistException_WhenAttendeeIsRegistered() {
        when(attendeeRepository.findByEventIdAndEmail(any(), any())).thenReturn(Optional.of(new Attendee()));
        assertThatThrownBy(() -> attendeeService.verifyAttendeeSubscription("email", "eventId")).isInstanceOf(AttendeeAlreadyExistException.class);
    }

    @Test
    void verifyAttendeeSubscription_DoesNotThrowException_WhenAttendeeIsNotRegistered() {
        when(attendeeRepository.findByEventIdAndEmail(any(), any())).thenReturn(Optional.empty());
        attendeeService.verifyAttendeeSubscription("email", "eventId");
    }

    @Test
    void registerAttendee_SavesAttendee() {
        Attendee attendee = attendeeService.registerAttendee(new Attendee());
        assertThat(attendee).isNotNull();
        assertThat(attendee.getId()).isNotNull();
    }

    @Test
    void checkInAttendee_ThrowsAttendeeNotFoundException_WhenAttendeeIsNotFound() {
        when(attendeeRepository.findById(any())).thenReturn(Optional.empty());
        assertThatThrownBy(() -> attendeeService.checkInAttendee("attendeeId")).isInstanceOf(AttendeeNotFoundException.class);
    }

    @Test
    void checkInAttendee_ChecksInAttendee() {
        attendeeService.checkInAttendee("attendeeId");
        verify(checkInService).registerCheckIn(any());
    }

    @Test
    void getAttendee_ThrowsAttendeeNotFoundException_WhenAttendeeIsNotFound() {
        when(attendeeRepository.findById(any())).thenReturn(Optional.empty());
        assertThatThrownBy(() -> attendeeService.getAttendee("attendeeId")).isInstanceOf(AttendeeNotFoundException.class);
    }

    @Test
    void getAttendee_ReturnsAttendee() {
        Attendee attendee = attendeeService.getAttendee("attendeeId");
        assertThat(attendee).isNotNull();
        assertThat(attendee.getId()).isNotNull();
    }

    @Test
    void getAttendeeBadge_ReturnsAttendeeBadgeResponseDTO() {
        AttendeeBadgeResponseDTO attendeeBadgeResponseDTO = attendeeService.getAttendeeBadge("attendeeId", UriComponentsBuilder.newInstance());
        assertThat(attendeeBadgeResponseDTO).isNotNull();
        assertThat(attendeeBadgeResponseDTO.getAttendeeBadgeDTO()).isNotNull();
    }
}
```