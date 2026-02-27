package org.aogallo.challenge.services;

import lombok.RequiredArgsConstructor;
import org.aogallo.challenge.entities.RandomUser;
import org.aogallo.challenge.repositories.IRandomUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RandomUserService implements IRandomUser{
    private final IRandomUserRepository randomUserRepository;

    @Override
    public List<RandomUser> getRandomUsers() {
        return randomUserRepository.findAll();
    }
}
