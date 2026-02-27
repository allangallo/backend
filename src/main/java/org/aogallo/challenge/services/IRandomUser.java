package org.aogallo.challenge.services;

import org.aogallo.challenge.entities.RandomUser;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IRandomUser {
    List<RandomUser> getRandomUsers();
}
