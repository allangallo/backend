package org.aogallo.challenge.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Id;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RandomUserDTO {
    private Long id;

    private String firstname;

    private String lastname;

    private Integer age;

    private String country;

    private String avatar;

    private Date created_at;
}
