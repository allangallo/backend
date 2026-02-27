package org.aogallo.challenge.repositories;

import org.aogallo.challenge.entities.RandomUser;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IRandomUserRepository extends JpaRepository<RandomUser, Integer> {
}
