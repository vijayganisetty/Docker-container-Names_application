package org.docker.basics.service;

import org.docker.basics.entity.User;
import org.docker.basics.model.UserModel;
import org.docker.basics.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public UserService(UserRepository userRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    public List<UserModel> getUsers() {
        List<User> users  = userRepository.findAll();
        return  users.stream()
                .map(user -> modelMapper.map(user, UserModel.class))
                .toList();
    }

    public UserModel addUser(UserModel user) {
        User userToSave = modelMapper.map(user, User.class);
        User savedUser =  userRepository.save(userToSave);
        return modelMapper.map(savedUser, UserModel.class);
    }
}
