
package com.ms.user.services;
import org.springframework.stereotype.Service;

import com.ms.user.Models.UserModel;
import com.ms.user.interfaces.IUser;
import com.ms.user.producers.UserProducer;
import com.ms.user.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService implements IUser
{

    //poderiamos utilizar da notação @AutoWired para gerar o código abaixo até o construtor
    final UserRepository userRepository;
    final UserProducer userProducer;

    public UserService(UserRepository userRepository, UserProducer userProducer) {
        this.userRepository = userRepository;
        this.userProducer = userProducer;
    }


    @Transactional // o Transactional nos garante utilizar o rollback em uma operação falha
    public UserModel saveUser(UserModel userModel){
        userRepository.save(userModel);
        userProducer.publishMessageEmail(userModel);
        return userModel;
    }
    
}
