
package com.encora.web.MyService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.encora.web.Repo.UserRepository;
import com.encora.web.model.User;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String getUserNameById(Long id) {
        return userRepository.findById(id)
                .map(User::getName)  
                .orElse("Unknown");
    }
}
