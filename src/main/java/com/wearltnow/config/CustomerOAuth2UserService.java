package com.wearltnow.config;

import com.wearltnow.model.User;
import com.wearltnow.repository.UserRepository;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CustomerOAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

    public CustomerOAuth2UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        // Lấy thông tin người dùng từ Google
        OAuth2User oAuth2User = super.loadUser(userRequest);

        // Lấy các thuộc tính trả về từ Google
        Map<String, Object> attributes = oAuth2User.getAttributes();

        // Lấy thông tin cần thiết
        String email = (String) attributes.get("email");
        String name = (String) attributes.get("name");

        // Kiểm tra xem người dùng đã tồn tại trong DB chưa
        userRepository.findByEmail(email)
                .orElseGet(() -> {
                    // Nếu chưa tồn tại, tạo mới và lưu vào DB
                    User newUser = new User();
                    newUser.setEmail(email);
                    newUser.setUsername(email);
                    newUser.setFirstname(name);
                    newUser.setLastname(name);
                    return userRepository.save(newUser);
                });

        return new DefaultOAuth2User(
                oAuth2User.getAuthorities(),
                oAuth2User.getAttributes(),
                "sub" // Tham chiếu đến trường ID chính trong payload
        );
    }
}
