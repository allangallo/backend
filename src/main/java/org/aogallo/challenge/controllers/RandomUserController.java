package org.aogallo.challenge.controllers;

import lombok.RequiredArgsConstructor;
import org.aogallo.challenge.entities.RandomUser;
import org.aogallo.challenge.entities.RandomUserDTO;
import org.aogallo.challenge.mapper.IRandomUserMapper;
import org.aogallo.challenge.services.RandomUserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/users")
@RequiredArgsConstructor
public class RandomUserController {
    private final RandomUserService randomUserService;
    private final IRandomUserMapper mapper;

    @GetMapping
    public List<RandomUserDTO> randomUser() {
        List<RandomUser> randomUsers = randomUserService.getRandomUsers();
        List<RandomUserDTO> dtos = randomUsers.stream()
                .map(mapper::mapToDTO)
                .collect(Collectors.toList());
        return dtos;
    }
}
