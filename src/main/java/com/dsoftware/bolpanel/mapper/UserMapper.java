package com.dsoftware.bolpanel.mapper;

import com.dsoftware.bolpanel.dto.request.UserCreationRequest;
import com.dsoftware.bolpanel.dto.request.UserUpdateRequest;
import com.dsoftware.bolpanel.dto.response.UserResponse;
import com.dsoftware.bolpanel.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // 1. Chuyển từ Request tạo mới sang Entity User
    // Bỏ qua password vì sẽ mã hóa riêng ở Service
    @Mapping(target = "password", ignore = true)
    User toUser(UserCreationRequest request);

    // 2. Chuyển từ Entity User sang Response trả về Client
    UserResponse toUserResponse(User user);

    // 3. Cập nhật dữ liệu từ UpdateRequest vào một Entity User có sẵn
    @Mapping(target = "password", ignore = true)
    void updateUser(@MappingTarget User user, UserUpdateRequest request);
}
