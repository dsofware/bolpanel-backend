package com.dsoftware.bolpanel.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.sql.Date;
import java.sql.Timestamp;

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

    private byte is_skip_tutorial = 0;
    private String google_id;
    private String github_id;
    private String gitlab_id;
    private String bitbucket_id;
    private String facebook_id;

    private String timezone = "UTC";
    private String country_code = "en";

    private String language = "en";
    private byte connected_vultr = 0;
    private byte connected_digitalocean = 0;
    private byte connected_linode = 0;
    private byte connected_aws = 0;
    private byte connected_upcloud = 0;
    private byte connected_hetzner = 0;
    private byte connected_katapult = 0;
    private byte connected_gcp = 0;
    private byte connected_azure = 0;
    private String current_team_id;
    private String remember_token;

    @CreatedDate
    private Date created_at;

    @LastModifiedDate
    private Date updated_at;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Timestamp getEmail_verified_at() {
        return email_verified_at;
    }

    public void setEmail_verified_at(Timestamp email_verified_at) {
        this.email_verified_at = email_verified_at;
    }

    public String getTwo_factor_secret() {
        return two_factor_secret;
    }

    public void setTwo_factor_secret(String two_factor_secret) {
        this.two_factor_secret = two_factor_secret;
    }

    public String getTwo_factor_recovery_codes() {
        return two_factor_recovery_codes;
    }

    public void setTwo_factor_recovery_codes(String two_factor_recovery_codes) {
        this.two_factor_recovery_codes = two_factor_recovery_codes;
    }

    public Timestamp getTwo_factor_confirmed_at() {
        return two_factor_confirmed_at;
    }

    public void setTwo_factor_confirmed_at(Timestamp two_factor_confirmed_at) {
        this.two_factor_confirmed_at = two_factor_confirmed_at;
    }

    public String getProfile_photo_path() {
        return profile_photo_path;
    }

    public void setProfile_photo_path(String profile_photo_path) {
        this.profile_photo_path = profile_photo_path;
    }

    public byte getIs_skip_tutorial() {
        return is_skip_tutorial;
    }

    public void setIs_skip_tutorial(byte is_skip_tutorial) {
        this.is_skip_tutorial = is_skip_tutorial;
    }

    public String getGoogle_id() {
        return google_id;
    }

    public void setGoogle_id(String google_id) {
        this.google_id = google_id;
    }

    public String getGithub_id() {
        return github_id;
    }

    public void setGithub_id(String github_id) {
        this.github_id = github_id;
    }

    public String getGitlab_id() {
        return gitlab_id;
    }

    public void setGitlab_id(String gitlab_id) {
        this.gitlab_id = gitlab_id;
    }

    public String getBitbucket_id() {
        return bitbucket_id;
    }

    public void setBitbucket_id(String bitbucket_id) {
        this.bitbucket_id = bitbucket_id;
    }

    public String getFacebook_id() {
        return facebook_id;
    }

    public void setFacebook_id(String facebook_id) {
        this.facebook_id = facebook_id;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getCountry_code() {
        return country_code;
    }

    public void setCountry_code(String country_code) {
        this.country_code = country_code;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public byte getConnected_vultr() {
        return connected_vultr;
    }

    public void setConnected_vultr(byte connected_vultr) {
        this.connected_vultr = connected_vultr;
    }

    public byte getConnected_digitalocean() {
        return connected_digitalocean;
    }

    public void setConnected_digitalocean(byte connected_digitalocean) {
        this.connected_digitalocean = connected_digitalocean;
    }

    public byte getConnected_linode() {
        return connected_linode;
    }

    public void setConnected_linode(byte connected_linode) {
        this.connected_linode = connected_linode;
    }

    public byte getConnected_aws() {
        return connected_aws;
    }

    public void setConnected_aws(byte connected_aws) {
        this.connected_aws = connected_aws;
    }

    public byte getConnected_upcloud() {
        return connected_upcloud;
    }

    public void setConnected_upcloud(byte connected_upcloud) {
        this.connected_upcloud = connected_upcloud;
    }

    public byte getConnected_hetzner() {
        return connected_hetzner;
    }

    public void setConnected_hetzner(byte connected_hetzner) {
        this.connected_hetzner = connected_hetzner;
    }

    public byte getConnected_katapult() {
        return connected_katapult;
    }

    public void setConnected_katapult(byte connected_katapult) {
        this.connected_katapult = connected_katapult;
    }

    public byte getConnected_gcp() {
        return connected_gcp;
    }

    public void setConnected_gcp(byte connected_gcp) {
        this.connected_gcp = connected_gcp;
    }

    public byte getConnected_azure() {
        return connected_azure;
    }

    public void setConnected_azure(byte connected_azure) {
        this.connected_azure = connected_azure;
    }

    public String getCurrent_team_id() {
        return current_team_id;
    }

    public void setCurrent_team_id(String current_team_id) {
        this.current_team_id = current_team_id;
    }

    public String getRemember_token() {
        return remember_token;
    }

    public void setRemember_token(String remember_token) {
        this.remember_token = remember_token;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    public Date getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Date updated_at) {
        this.updated_at = updated_at;
    }
}
