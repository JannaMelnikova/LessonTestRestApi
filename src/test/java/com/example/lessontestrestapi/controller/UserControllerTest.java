package com.example.lessontestrestapi.controller;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.lessontestrestapi.entity.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import com.example.lessontestrestapi.service.UserService;
import java.util.List;
import java.util.Optional;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;
    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    @Order(1)
    void getAllUsers() throws Exception {
        User user = new User();
        user.setId(1L);
        user.setName("Bolov");
        user.setEmail("asas@gmail.com");

        User user2 = new User();
        user2.setId(2L);
        user2.setName("Volkov");
        user2.setEmail("vavavav@gmail.com");

        List<User> userList = List.of(user, user2);
        Mockito.when(userService.getAllUsers()).thenReturn(userList);
        mockMvc.perform(get("/api/users")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Bolov"))
                .andExpect(jsonPath("$[0].email").value("asas@gmail.com"))

                .andExpect(jsonPath("$[1].name").value("Volkov"))
                .andExpect(jsonPath("$[1].email").value("vavavav@gmail.com"));
    }


    @Test
    @Order(2)
    void getUserById() throws Exception {
        Long id = 1L;
        User user = new User();
        user.setId(id);
        user.setName("Bolov");
        user.setEmail("asas@gmail.com");

        when(userService.getUserById(id)).thenReturn(Optional.of(user));

        mockMvc.perform(get("/api/users/{id}", id)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())

                .andExpect(jsonPath("$.name").value("Bolov"))
                .andExpect(jsonPath("$.email").value("asas@gmail.com"));
    }

    @Test
    @Order(3)
    void createUser() throws Exception {
        User user = new User();
        user.setName("Bolov");
        user.setEmail("asas@gmail.com");

        String jsonUser = """
                {
                "name":"Bolov",
                 "email":"asas@gmail.com"
                 }
                """.trim();

        when(userService.createUser(user)).thenReturn(user);

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonUser))

                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Bolov"))
                .andExpect(jsonPath("$.email").value("asas@gmail.com"));
    }

    @Test
    @Order(4)
    void updateUser() {
        User updatedUser = new User();
        updatedUser.setId(1L);
        updatedUser.setName("Golova");
        updatedUser.setEmail("ajaj@gmail.com");

        String jsonUser = """
                {
                "name":"Golova",
                 "email":"ajaj@gmail.com",
                 }
                """.trim();

        Mockito.when(userService.updateUser(Mockito.eq(1L), Mockito.any(User.class)))
                .thenReturn(updatedUser);
    }

    @Test
    @Order(5)
    void deleteUser() throws Exception {
        Long id = 1L;
        User user = new User();
        user.setId(id);
        user.setName("Bolov");
        user.setEmail("asas@gmail.com");

        doNothing().when(userService).deleteUser(id);

        mockMvc.perform(delete("/api/users/{id}", id)
                .contentType(MediaType.APPLICATION_JSON))

                .andExpect(status().isNoContent());
    }
}