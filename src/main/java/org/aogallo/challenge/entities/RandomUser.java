package org.aogallo.challenge.entities;

import lombok.*;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.util.Date;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RandomUser {
    @Id
    private Long id;

    @Column(nullable = false)
    private String firstname;

    @Column(nullable = false)
    private String lastname;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false)
    private String country;

    @Column(nullable = false)
    private String avatar;

    @Column(nullable = false)
    private Date created_at;
}
