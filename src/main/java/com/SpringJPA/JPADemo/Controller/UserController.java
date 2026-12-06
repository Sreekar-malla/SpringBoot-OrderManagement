package com.SpringJPA.JPADemo.Controller;

import com.SpringJPA.JPADemo.DTO.CreateUserDto;
import com.SpringJPA.JPADemo.DTO.UserDto;
import com.SpringJPA.JPADemo.Service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@AllArgsConstructor
public class UserController {
    private final UserService userService;
    @PostMapping
    public ResponseEntity<UserDto> create(@RequestBody  CreateUserDto createUserDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.saveto(createUserDto));
    }
    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUSers(){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers());
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserByID(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUSerByID(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> DeleteUserByID(@PathVariable Long id){
        userService.deleteUserByID(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @PatchMapping("/{id}")
    public ResponseEntity<UserDto> patch(@PathVariable Long id,@RequestBody CreateUserDto createUserDto){
        return ResponseEntity.status(HttpStatus.OK).body(userService.patch(id,createUserDto));
    }
    @PutMapping("/{id}")
    public ResponseEntity<UserDto> update(@PathVariable Long id,@RequestBody CreateUserDto updateuser){
        return ResponseEntity.status(HttpStatus.OK).body(userService.Update(id,updateuser));
    }
}
