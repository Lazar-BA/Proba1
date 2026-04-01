package vujovic.net.Proba1.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vujovic.net.Proba1.entity.User;
import vujovic.net.Proba1.service.UserService;

import java.util.List;

@RestController
@RequestMapping("api/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> insertNewUser(@RequestBody User user){
        return new ResponseEntity<User>(userService.insertUser(user), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@RequestBody User user,@PathVariable("id") Long id){
        return new ResponseEntity<User>(userService.updateUserById(user,id), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable("id") Long id){
        userService.deleteUserById(id);
        return new ResponseEntity<String>("User has been uccsessfully deleted!", HttpStatus.OK);
    }

    @GetMapping
    public List<User> getUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserByItsId(@PathVariable("id") Long id){
        return new ResponseEntity<User>(userService.getUserById(id), HttpStatus.OK);
    }

}
