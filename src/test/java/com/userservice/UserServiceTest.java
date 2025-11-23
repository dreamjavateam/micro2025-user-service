package com.userservice;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class UserServiceTest {

    @Mock
    private UserRepository repository;

    @InjectMocks
    private UserService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // =====================================================================
    // getAllUsers()
    // =====================================================================
    @Test
    void testGetAllUsers_Positive() {
        List<User> mockUsers = Arrays.asList(
                new User(1L, "Alice", "alice@mail.com"),
                new User(2L, "Bob", "bob@mail.com")
        );
        when(repository.findAll()).thenReturn(mockUsers);

        List<User> result = service.getAllUsers();

        assertEquals(2, result.size());
    }

    @Test
    void testGetAllUsers_Negative_EmptyList() {
        when(repository.findAll()).thenReturn(List.of());

        List<User> result = service.getAllUsers();

        assertTrue(result.isEmpty());
    }

    // =====================================================================
    // getUserById()
    // =====================================================================
    @Test
    void testGetUserById_Positive() {
        User user = new User(1L, "John", "john@mail.com");
        when(repository.findById(1L)).thenReturn(Optional.of(user));

        User result = service.getUserById(1L);

        assertEquals("John", result.getName());
    }

    @Test
    void testGetUserById_Negative_NotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> service.getUserById(1L));
    }

    // =====================================================================
    // createUser()
    // =====================================================================
    @Test
    void testCreateUser_Positive() {
        User user = new User(null, "Vikram", "vikram@mail.com");
        User savedUser = new User(1L, "Vikram", "vikram@mail.com");

        when(repository.save(user)).thenReturn(savedUser);

        User result = service.createUser(user);

        assertEquals(1L, result.getId());
        assertEquals("Vikram", result.getName());
    }

    @Test
    void testCreateUser_Negative_NameEmpty() {
        User user = new User(null, "", "test@mail.com");

        assertThrows(UserValidationException.class, () -> service.createUser(user));
    }

    @Test
    void testCreateUser_Negative_EmailEmpty() {
        User user = new User(null, "Vikram", "");

        assertThrows(UserValidationException.class, () -> service.createUser(user));
    }

    @Test
    void testCreateUser_Negative_NameNull() {
        User user = new User(null, null, "test@mail.com");

        assertThrows(UserValidationException.class, () -> service.createUser(user));
    }

    @Test
    void testCreateUser_Negative_EmailNull() {
        User user = new User(null, "Vikram", null);

        assertThrows(UserValidationException.class, () -> service.createUser(user));
    }

    // =====================================================================
    // updateUser()
    // =====================================================================
    @Test
    void testUpdateUser_Positive() {
        User user = new User(null, "Updated", "updated@mail.com");
        User savedUser = new User(1L, "Updated", "updated@mail.com");

        when(repository.existsById(1L)).thenReturn(true);
        when(repository.save(any(User.class))).thenReturn(savedUser);

        User result = service.updateUser(1L, user);

        assertEquals(1L, result.getId());
        assertEquals("Updated", result.getName());
    }

    @Test
    void testUpdateUser_Negative_NotFound() {
        when(repository.existsById(1L)).thenReturn(false);

        assertThrows(UserNotFoundException.class, () -> service.updateUser(1L, new User()));
    }

    // =====================================================================
    // deleteUser()
    // =====================================================================
    @Test
    void testDeleteUser_Positive() {
        when(repository.existsById(1L)).thenReturn(true);

        service.deleteUser(1L);

        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteUser_Negative_NotFound() {
        when(repository.existsById(1L)).thenReturn(false);

        assertThrows(UserNotFoundException.class, () -> service.deleteUser(1L));
    }
}
