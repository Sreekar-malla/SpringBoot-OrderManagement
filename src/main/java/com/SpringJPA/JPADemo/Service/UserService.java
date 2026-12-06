package com.SpringJPA.JPADemo.Service;

import com.SpringJPA.JPADemo.DTO.CreateUserDto;
import com.SpringJPA.JPADemo.DTO.UserDto;
import com.SpringJPA.JPADemo.Repository.UserRepository;
import com.SpringJPA.JPADemo.entities.User;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;


    public UserDto saveto(CreateUserDto createUserDto) {
        User user = new User();
        user.setName(createUserDto.getName());
        user.setEmail(createUserDto.getEmail());
        User savedUser = userRepository.save(user);
        return new UserDto(savedUser.getId(),savedUser.getName(),savedUser.getEmail());
    }

    public  List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<UserDto> userDtoList = new ArrayList<>();
        for(User user : users ){
            UserDto userDto = new UserDto(user.getId(),user.getName(),user.getEmail());
            userDtoList.add(userDto);
        }
        return userDtoList;
    }

    public  UserDto getUSerByID(Long id) {
        User user = userRepository.findById(id).orElseThrow();
        UserDto userDto = new UserDto(user.getId(), user.getName(),user.getEmail());
        return userDto;
    }

    public void deleteUserByID(Long id) {
        userRepository.deleteById(id);
    }
    @Transactional
    public  UserDto Update(Long id, CreateUserDto createUserDto) {
        User user = userRepository.findById(id).orElseThrow();
        user.setName(createUserDto.getName());
        user.setEmail(createUserDto.getEmail());
        return new UserDto(user.getId(), user.getName(), user.getEmail());
    }
    @Transactional
    public UserDto patch(Long id, CreateUserDto createUserDto) {
        User user = userRepository.findById(id).orElseThrow();
        if(createUserDto.getName()!= null) user.setName(createUserDto.getName());
        if(createUserDto.getEmail()!=null) user.setEmail(createUserDto.getEmail());
        return new UserDto(user.getId(),user.getName(),user.getEmail());
    }
}
