package com.voshify.identity.user.service;

import com.voshify.administration.Exceptions.ResourceNotFoundException;
import com.voshify.identity.user.database.posgress.repository.UserRepository;
import com.voshify.identity.user.dto.UserDto;
import com.voshify.identity.user.database.posgress.entity.User;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserSvc {
    private final ModelMapper modelMapper;
    private final UserRepository userRepo;
    public UserSvc(UserRepository userRepo, ModelMapper modelMapper) {
        this.userRepo = userRepo;
        this.modelMapper = modelMapper;
    }
    public Boolean checkUserName(String userName){
            return userName == null || userName.isEmpty();
    }
    public boolean checkUserDto(UserDto userDto){
        return userDto == null || userDto.getName() == null;
    }
    public ResourceNotFoundException throwResourceNotFoundExceptionWithUserName(String userName){
        throw new ResourceNotFoundException("User with name " + userName + " not found");
    }
    public List<Optional<UserDto>> getUser(String userName, Pageable pageable) {
        if(checkUserName(userName)){
            List<Optional<UserDto>> userDtoList = new ArrayList<>();
            userDtoList = userRepo.findAll(pageable).stream().map(entity -> Optional.of(entity).map(userEntity -> modelMapper.map(entity, UserDto.class))).toList();
            if(userDtoList.isEmpty()){
                throwResourceNotFoundExceptionWithUserName(userName);
            }
            return userDtoList;
        }
        Optional<User> userEntity = userRepo.findFirstByName(userName);
        if(userEntity.isEmpty()){
            throwResourceNotFoundExceptionWithUserName(userName);
        }
        return List.of(userEntity.map(entity -> modelMapper.map(entity, UserDto.class)));
    }

    public UserDto addUser(UserDto userDto) {
        if(checkUserDto(userDto)){
            return null;
        }
        if (userRepo.existsByName(userDto.getName())){
            throw new IllegalArgumentException("User with name " + userDto.getName() + " already exists");
        }
            User user = userRepo.save(modelMapper.map(userDto, User.class));
        return modelMapper.map(user, UserDto.class);
    }

    public Boolean deleteUser(String userName) {
        if(checkUserName(userName)){
            return false;
        }
        isUserExist(userName);
        Long num = userRepo.deleteByName(userName);
        if (num >= 1L) {
            return true;
        } else {
            return false;
        }
    }
   public void isUserExist(String userName) {
        if (!userRepo.existsByName(userName)) throwResourceNotFoundExceptionWithUserName(userName);
   }
    public UserDto updateUser(String userName, UserDto userDto) {
        if(checkUserName(userName) || checkUserDto(userDto)){
            return null;
        }
        isUserExist(userName);
        User user = modelMapper.map(userDto, User.class);
        user.setId(userRepo.findFirstByName(userName).map(User::getId).orElse(null));
        return modelMapper.map(userRepo.save(user), UserDto.class);
    }

    public UserDto partiallyUpdateUser(String userName, Map<String, Object> userUpdates) {
        if(checkUserName(userName)){
            return null;
        }
        isUserExist(userName);
        Optional<User> userEntityOptional = userRepo.findFirstByName(userName);
        User user = userEntityOptional.get();
        userUpdates.forEach((field, value) -> {
            Field fieldReflected = ReflectionUtils.findField(User.class, field);
            fieldReflected.setAccessible(true);
            ReflectionUtils.setField(fieldReflected, user, value);
        });

        return modelMapper.map(userRepo.save(user), UserDto.class);
    }
}
