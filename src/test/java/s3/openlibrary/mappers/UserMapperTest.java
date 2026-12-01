package s3.openlibrary.mappers;

import org.junit.jupiter.api.Test;
import s3.openlibrary.controllers.responses.UserResponse;
import s3.openlibrary.entities.User;

import static org.junit.jupiter.api.Assertions.*;

class UserMapperTest {

    @Test
    void toResponse_shouldMapToUserResponse() {
        // Arrange
        User user = new User();
        user.setId(1);
        user.setName("John Doe");
        user.setEmail("j.doe@email.com");

        // Act
        UserResponse response = UserMapper.toResponse(user);

        // Assert
        assertEquals(1, response.id());
        assertEquals("John Doe", response.name());
        assertEquals("j.doe@email.com", response.email());
    }

    @Test
    void toResponse_shouldReturnNullValuesAsNull() {
        // Arrange
        User user = new User();
        user.setId(1);
        user.setName("John Doe");

        // Act
        UserResponse response = UserMapper.toResponse(user);

        // Assert
        assertEquals(1, response.id());
        assertEquals("John Doe", response.name());

        assertNull(response.email());
    }

    @Test
    void toResponse_shouldReturnEmptyValuesAsEmpty() {
        // Arrange
        User user = new User();
        user.setId(1);
        user.setName("John Doe");
        user.setEmail("");

        // Act
        UserResponse response = UserMapper.toResponse(user);

        // Assert
        assertEquals(1, response.id());
        assertEquals("John Doe", response.name());

        assertNotNull(response.email());
    }
}