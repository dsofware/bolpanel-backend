package com.dsoftware.bolpanel.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    String id;
    String name;
    String username;
    String email;
    String profile_photo_path;
    Byte is_skip_tutorial;
    String timezone;
    String country_code;
    String language;
    Date created_at;
    Date updated_at;
}