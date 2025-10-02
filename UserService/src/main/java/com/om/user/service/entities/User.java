package com.om.user.service.entities;

import com.om.user.service.dtos.Rating;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "micro_user")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @Column(name="User Id")
    private String userId;
    @Column(name = "Name", length = 20)
    private String name;
    @Column(name = "Email Id")
    private String email;
    @Column(name="About")
    private String about;

    @Transient
    public List<Rating> rating;



}
