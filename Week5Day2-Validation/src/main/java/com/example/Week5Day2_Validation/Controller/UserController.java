package com.example.Week5Day2_Validation.Controller;


import com.example.Week5Day2_Validation.Api.ApiResponse;
import com.example.Week5Day2_Validation.Modle.User;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    ArrayList<User> users = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<ArrayList<User>> getUsers() {
        return ResponseEntity.status(200).body(users);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).
                    body(new ApiResponse(message));
        }
        users.add(user);
        return ResponseEntity.status(HttpStatus.OK).
                body(new ApiResponse("User added successfully"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateUser(@PathVariable int index, @RequestBody @Valid User user, Errors errors) {
        if (index < 0 || index >= users.size()) {
            return ResponseEntity.status(400).body("user not found");
        }
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        users.set(index, user);
        return ResponseEntity.status(HttpStatus.OK).
                body(new ApiResponse("User updated successfully"));
    }
    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteUser(@PathVariable int index) {
        if (index < 0 || index >= users.size()) {
            return ResponseEntity.status(400).body("user not found");
        }
        users.remove(index);
        return ResponseEntity.status(HttpStatus.OK).
                body(new ApiResponse("User delete successfully"));
    }

//    @GetMapping("/get/{age}")
//    public ResponseEntity<?> getUsersBeasedAge(@PathVariable int age) {
//       ArrayList<User> userAge = new ArrayList<>();
//        for (User user: users) {
//                if (user.getAge() > age){
//                  userAge.add(user);
//            }
//            return ResponseEntity.status(400).body("not found user more or equal "+ age);
//        }
//
//        return ResponseEntity.status(400).body(users);
//    }
@GetMapping("/get/{age}")
public ResponseEntity<?> getUsersBeasedAge(@PathVariable int age) {
    ArrayList<User> userAge = new ArrayList<>();

    for (int i = 0; i < users.size(); i++) {
        if (users.get(i).getAge() == age) {
            userAge.add(users.get(i));
        }
    }
    if (userAge.isEmpty()) {
        return ResponseEntity.status(400).body("not found user with this " + age);
    }

    return ResponseEntity.status(200).body(userAge);
}
}

