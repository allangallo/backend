package org.aogallo.challenge.mapper;

import org.aogallo.challenge.entities.RandomUser;
import org.aogallo.challenge.entities.RandomUserDTO;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface IRandomUserMapper {
    RandomUserDTO mapToDTO(RandomUser randomUser);
}
