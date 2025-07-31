package ru.itvitality.sber.ku.intr.users.jpa;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;

@Entity
    @Table(name = "users")
    @Data
    public class UserEntity {
        @Id
        public Long id;
        @Column(name = "first_name")
        private String firstName;
    @Column(name = "last_name")
    private String lastName;
    @Column
    private boolean active;
    @Column(name = "birth_date")
    private LocalDate birthDate;
    @Column
    private String login;
    @Column
    private String password;
}
