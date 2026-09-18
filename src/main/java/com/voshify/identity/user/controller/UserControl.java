package com.voshify.identity.user.controller;

import com.voshify.identity.user.dto.UserDto;
import com.voshify.identity.user.service.UserSvc;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping(path = "/user")
public class UserControl {
    final UserSvc userSvc;
    public UserControl(UserSvc userSvc){
        this.userSvc = userSvc;
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getUser(@RequestParam(required = false) String userName, @RequestParam(defaultValue = "1") Integer pageNumber, @RequestParam(defaultValue = "name") String orderBy) {

        List<Optional<UserDto>> optionalList =  userSvc.getUser(userName, PageRequest.of(pageNumber, 4, Sort.by(orderBy).ascending()));
        List<UserDto> userDtoList = new ArrayList<>();
        optionalList.forEach(optional ->
                optional.ifPresent(userDtoList::add));
        return ResponseEntity.ok(userDtoList);
    }
    @PostMapping
    public UserDto postUser(@RequestBody @Valid UserDto userDto) {
        return userSvc.addUser(userDto);
    }
    @DeleteMapping
    public Boolean deleteUser(@RequestParam String userName) {
        return userSvc.deleteUser(userName);
    }
    @PutMapping
    public UserDto putUser(@RequestParam(required = true) String userName, @RequestBody @Valid UserDto userDto) {
        return userSvc.updateUser(userName, userDto);
    }
    @PatchMapping
    public UserDto patchUser(@RequestParam(required = true) String userName, @RequestBody Map<String,Object> userUpdates){
        return userSvc.partiallyUpdateUser(userName,userUpdates);
    }

}
