package com.dev.sayan.learncode.grpccrudapiproject.entity;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name="blog")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class BlogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long blogId;
    private String blogName;
    private String blogOwner;
}
