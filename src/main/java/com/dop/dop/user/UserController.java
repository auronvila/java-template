package com.dop.dop.user;

import com.dop.dop.auth.dto.TokenUserResponse;
import com.dop.dop.user.dto.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateUserResponse createUser(@RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    @PostMapping("/sign-in")
    @ResponseStatus(HttpStatus.OK)
    public SignInResponse signIn(@RequestBody SignInUserRequest request) {
        return userService.signIn(request);
    }

    @GetMapping("/me/token")
    public TokenUserResponse getCurrentUserFromToken(@RequestHeader("Authorization") String authorizationHeader) {
        return userService.getCurrentUserFromToken(authorizationHeader);
    }

    @GetMapping("{email}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse getUserByEmail(@PathVariable String email) {
        return userService.findByEmail(email);
    }

}
