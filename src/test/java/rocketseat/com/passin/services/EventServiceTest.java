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
public class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @Mock
    private AttendeeService attendeeService;

    @InjectMocks
    private EventService eventService;

    @BeforeEach
    void setup() {
        when(eventRepository.findById(any())).thenReturn(Optional.of(new Event()));
    }

    @Test
    void getEventDetail_ReturnsEventResponseDTO_WhenEventExists() {
        EventIdDTO eventIdDTO = eventService.createEvent(new EventRequestDTO("Test Event", "Test Details", 10));
        EventResponseDTO eventResponseDTO = eventService.getEventDetail(eventIdDTO.id());

        assertThat(eventResponseDTO.getEvent().getTitle()).isEqualTo("Test Event");
        assertThat(eventResponseDTO.getEvent().getDetails()).isEqualTo("Test Details");
        assertThat(eventResponseDTO.getAttendeeCount()).isEqualTo(0);
    }

    @Test
    void getEventDetail_ReturnsEventNotFoundException_WhenEventDoesNotExist() {
        assertThatThrownBy(() -> eventService.getEventDetail("non-existent-event-id"))
                .isInstanceOf(EventNotFoundException.class)
                .hasMessageContaining("Event not found with ID:non-existent-event-id");
    }

    @Test
    void createEvent_ReturnsEventIdDTO_WhenEventIsCreated() {
        EventIdDTO eventIdDTO = eventService.createEvent(new EventRequestDTO("Test Event", "Test Details", 10));

        assertThat(eventIdDTO.id()).isNotNull();
    }

    @Test
    void createEvent_ThrowsIllegalArgumentException_WhenTitleIsEmpty() {
        assertThatThrownBy(() -> eventService.createEvent(new EventRequestDTO("", "Test Details", 10)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void registerAttendeeOnEvent_RegisterAttendee_WhenAttendeeIsRegistered() {
        AttendeeIdDTO attendeeIdDTO = eventService.registerAttendeeOnEvent("existing-event-id", new AttendeeRequestDTO("John Doe", "john.doe@example.com"));

        assertThat(attendeeIdDTO.id()).isNotNull();
    }

    @Test
    void registerAttendeeOnEvent_ThrowsEventFullException_WhenEventIsFull() {
        when(eventRepository.findById(any())).thenReturn(Optional.of(new Event()));
        when(attendeeService.getAllAttendeesFromEvent(any())).thenReturn(List.of(new Attendee()));

        assertThatThrownBy(() -> eventService.registerAttendeeOnEvent("existing-event-id", new AttendeeRequestDTO("John Doe", "john.doe@example.com")))
                .isInstanceOf(EventFullException.class)
                .hasMessageContaining("Event is full");
    }

    @Test
    void registerAttendeeOnEvent_ThrowsEventNotFoundException_WhenEventDoesNotExist() {
        when(eventRepository.findById(any())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> eventService.registerAttendeeOnEvent("non-existent-event-id", new AttendeeRequestDTO("John Doe", "john.doe@example.com")))
                .isInstanceOf(EventNotFoundException.class)
                .hasMessageContaining("Event not found with ID:non-existent-event-id");
    }
}
```