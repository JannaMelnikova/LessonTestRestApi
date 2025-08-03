package com.example.lessontestrestapi.controller;
import com.example.lessontestrestapi.entity.User;
import com.example.lessontestrestapi.repository.UserRepository;
import com.example.lessontestrestapi.service.UserService;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import java.util.List;
import static org.hamcrest.Matchers.equalTo;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UserControlIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    public void setup() {
        RestAssured.port = port;
    }

    @Test
    @Order(1)
    public void createUserTest() throws Exception {
        User user = new User();
        user.setName("Bolov");
        user.setEmail("asas@gmail.com");

        RestAssured.given()
                .contentType("application/json")
                .body(user)
                .when()
                .post("/api/users")
                .then()
                .statusCode(201)
                .body("name", equalTo("Bolov"))
                .body("email", equalTo("asas@gmail.com"));
    }

    @Test
    @Order(2)
    public void getAllUsers() {
        User user1 = new User();
        user1.setName("Bolov");
        user1.setEmail("asas@gmail.com");

        User user2 = new User();
        user2.setName("Volkov");
        user2.setEmail("vavavav@gmail.com");

        List<User> userList = List.of(user1, user2);

        RestAssured.given()
                .contentType("application/json")
                .when()
                .get("/api/users")
                .then()
                .statusCode(200);
    }

    @Test
    @Order(3)
    public void getUserById() {
        User user = new User();
        user.setName("Bolov");
        user.setEmail("asas@gmail.com");

        User savedUser = userRepository.save(user);
        Long id = savedUser.getId();

        RestAssured.given()
                .contentType("application/json")
                .when()
                .get("/api/users/{id}", id)
                .then()
                .statusCode(200)
                .body("name", equalTo("Bolov"))
                .body("email", equalTo("asas@gmail.com"));
    }

    @Test
    @Order(4)
    public void updateUser() throws Exception {
        createUserTest();
        Long id = 1L;
        User userDetails = new User();
        userDetails.setId(id);
        userDetails.setName("Golova");
        userDetails.setEmail("ajaj@gmail.com");

        RestAssured.given()
                .contentType("application/json")
                .body(userDetails)
                .when()
                .put("/api/users/{id}", id)
                .then()
                .statusCode(200)
                .body("name", equalTo("Golova"))
                .body("email", equalTo("ajaj@gmail.com"));
    }

    @Test
    @Order(5)
    public void deleteUser() throws Exception {
        createUserTest();
        Long id = 1L;

        User user = new User();
        user.setId(id);
        user.setName("Bolov");
        user.setEmail("asas@gmail.com");

        RestAssured.given()
                .contentType("application/json")
                .when()
                .delete("/api/users/{id}", id)
                .then()
                .statusCode(204);
    }

}