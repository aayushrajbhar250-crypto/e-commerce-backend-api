package e_commerce_platform.mapper;

import e_commerce_platform.dto.UserDto;
import e_commerce_platform.entity.User;
import org.springframework.stereotype.Component;

@Component
public class EntityDtoMapper {

    //user entity to user Dto

    public UserDto MapUserToDtoBasic(User user) {
        UserDto userDto = new UserDto ();
        userDto.setId ( user.getId () );
        userDto.setPhoneNumber ( user.getPhoneNumber () );
        userDto.setEmail ( user.getEmail () );
        userDto.setRole ( user.getRole () );
        userDto.setName ( user.getName () );
        return userDto;
    }

}
