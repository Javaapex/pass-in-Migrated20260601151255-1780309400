```java
package rocketseat.com.passin.controllers;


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
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import rocketseat.com.passin.dto.attendee.AttendeeIdDTO;
import rocketseat.com.passin.dto.attendee.AttendeeRequestDTO;
import rocketseat.com.passin.dto.attendee.AttendeesListResponseDTO;
import rocketseat.com.passin.dto.event.EventIdDTO;
import rocketseat.com.passin.dto.event.EventRequestDTO;
import rocketseat.com.passin.dto.event.EventResponseDTO;
import rocketseat.com.passin.services.AttendeeService;
import rocketseat.com.passin.services.EventService;

@ExtendWith(MockitoExtension.class)
public class EventControllerTest {

    @Mock
    private EventService eventService;

    @Mock
    private AttendeeService attendeeService;

    @InjectMocks
    private EventController eventController;

    @BeforeEach
    public void setup() {
        when(eventService.getEventDetail(any())).thenReturn(new EventResponseDTO());
        when(eventService.createEvent(any())).thenReturn(new EventIdDTO());
        when(eventService.registerAttendeeOnEvent(any(), any())).thenReturn(new AttendeeIdDTO());
        when(attendeeService.getEventsAttendee(any())).thenReturn(new AttendeesListResponseDTO());
    }

    @Test
    public void testGetEvent() {
        String id = "123";
        ResponseEntity<EventResponseDTO> response = eventController.getEvent(id);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(new EventResponseDTO(), response.getBody());
    }

    @Test
    public void testGetEventNotFound() {
        when(eventService.getEventDetail(any())).thenReturn(null);
        String id = "123";
        ResponseEntity<EventResponseDTO> response = eventController.getEvent(id);
        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    public void testCreateEvent() {
        EventRequestDTO body = new EventRequestDTO();
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromUriString("");
        ResponseEntity<EventIdDTO> response = eventController.createEvent(body, uriComponentsBuilder);
        assertEquals(201, response.getStatusCodeValue());
        assertEquals(new EventIdDTO(), response.getBody());
    }

    @Test
    public void testCreateEventInvalidBody() {
        when(eventService.createEvent(any())).thenThrow(new RuntimeException());
        EventRequestDTO body = new EventRequestDTO();
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromUriString("");
        assertThrows(RuntimeException.class, () -> eventController.createEvent(body, uriComponentsBuilder));
    }

    @Test
    public void testRegisterParticipant() {
        String eventId = "123";
        AttendeeRequestDTO body = new AttendeeRequestDTO();
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromUriString("");
        ResponseEntity<AttendeeIdDTO> response = eventController.registerParticipant(eventId, body, uriComponentsBuilder);
        assertEquals(201, response.getStatusCodeValue());
        assertEquals(new AttendeeIdDTO(), response.getBody());
    }

    @Test
    public void testRegisterParticipantNotFound() {
        when(eventService.registerAttendeeOnEvent(any(), any())).thenReturn(null);
        String eventId = "123";
        AttendeeRequestDTO body = new AttendeeRequestDTO();
        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromUriString("");
        ResponseEntity<AttendeeIdDTO> response = eventController.registerParticipant(eventId, body, uriComponentsBuilder);
        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    public void testGetEventAttendees() {
        String id = "123";
        ResponseEntity<AttendeesListResponseDTO> response = eventController.getEventAttendees(id);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(new AttendeesListResponseDTO(), response.getBody());
    }

    @Test
    public void testGetEventAttendeesNotFound() {
        when(attendeeService.getEventsAttendee(any())).thenReturn(null);
        String id = "123";
        ResponseEntity<AttendeesListResponseDTO> response = eventController.getEventAttendees(id);
        assertEquals(404, response.getStatusCodeValue());
    }
}
```