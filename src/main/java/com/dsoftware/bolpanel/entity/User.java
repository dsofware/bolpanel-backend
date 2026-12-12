package com.dsoftware.bolpanel.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.sql.Date;
import java.sql.Timestamp;

@Setter
@Getter
@Entity(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;
    private Timestamp email_verified_at;
    private String two_factor_secret;
    private String two_factor_recovery_codes;
    private Timestamp two_factor_confirmed_at;
    private String profile_photo_path;

    private Byte is_skip_tutorial = 0;
    private String google_id;
    private String github_id;
    private String gitlab_id;
    private String bitbucket_id;
    private String facebook_id;

    private String timezone = "UTC";
    private String country_code = "en";

    private String language = "en";
    private Byte connected_vultr = 0;
    private Byte connected_digitalocean = 0;
    private Byte connected_linode = 0;
    private Byte connected_aws = 0;
    private Byte connected_upcloud = 0;
    private Byte connected_hetzner = 0;
    private Byte connected_katapult = 0;
    private Byte connected_gcp = 0;
    private Byte connected_azure = 0;
    private String current_team_id;
    private String remember_token;

    @CreatedDate
    private Date created_at;

    @LastModifiedDate
    private Date updated_at;

}
