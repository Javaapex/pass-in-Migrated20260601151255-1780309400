**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Assertions |
| --- | --- | --- |
| `PassInApplication` | Main application class | None |
| `ExceptionEntityHandler` | Exception handling class | Exceptions are handled correctly |
| `AttendeeController` | Attendee controller class | Attendee badge is retrieved correctly, check-in is registered correctly |
| `AttendeeService` | Attendee service class | Attendee badge is retrieved correctly, check-in is registered correctly |
| `CheckInService` | Check-in service class | Check-in is registered correctly |

### Automated Test Plan

#### Integration/API Checks

| Test Case | Description | Expected Result |
| --- | --- | --- |
| API: Get Attendee Badge | Send GET request to `/attendees/{attendeeId}/badge` | 200 OK with attendee badge |
| API: Register Check-in | Send POST request to `/attendees/{attendeeId}/check-in` | 201 Created with check-in URI |

#### Regression Suite

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Attendee Already Exists | Send POST request to `/attendees/{attendeeId}/check-in` with existing attendee | 409 Conflict |
| Attendee Not Found | Send GET request to `/attendees/{attendeeId}/badge` with non-existent attendee | 404 Not Found |
| Event Full | Send POST request to `/events/{eventId}/check-in` with full event | 400 Bad Request |
| Event Not Found | Send GET request to `/events/{eventId}/badge` with non-existent event | 404 Not Found |

### Manual Test Cases

| Test Case | Steps | Expected Result |
| --- | --- | --- |
| Register Attendee | 1. Send POST request to `/attendees` with attendee data | Attendee is created successfully |
| Get Attendee Badge | 1. Send GET request to `/attendees/{attendeeId}/badge` | Attendee badge is retrieved correctly |
| Register Check-in | 1. Send POST request to `/attendees/{attendeeId}/check-in` | Check-in is registered successfully |

### Version-Migration Focus

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Dependency Version Change | Update dependency version in `pom.xml` | No compilation errors, no runtime errors |
| Runtime Version Change | Update runtime version in `application.properties` | No runtime errors |
| Database Schema Change | Update database schema to match new version | No database errors |
| API Compatibility Change | Update API endpoints to match new version | No API errors |