package com.example.matchmaking.user.service;

import com.example.matchmaking.common.exception.ResourceNotFoundException;
import com.example.matchmaking.user.domain.User;
import com.example.matchmaking.user.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserService userService;

    @Test
    void getById_whenUserExists_returnsUser() {
        User user = User.builder().id(1L).email("a@b.com").displayName("Test").build();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User result = userService.getById(1L);
        assertThat(result).isEqualTo(user);
    }

    @Test
    void getById_whenUserNotFound_throwsResourceNotFoundException() {
        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.getById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("User").hasMessageContaining("999");
    }

    @Test
    void create_savesAndReturnsUser() {
        User user = User.builder().email("x@y.com").displayName("New").build();
        User saved = User.builder().id(1L).email("x@y.com").displayName("New").build();
        when(userRepository.save(any(User.class))).thenReturn(saved);

        User result = userService.create(user);
        verify(userRepository).save(user);
        assertThat(result.getId()).isEqualTo(1L);
    }
}
