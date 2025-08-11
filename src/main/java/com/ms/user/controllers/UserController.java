package com.ms.user.controllers;
import org.springframework.web.bind.annotation.RestController;
import com.ms.user.Models.UserModel;
import com.ms.user.dtos.UserRecordDto;
import com.ms.user.interfaces.IUser;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class UserController {

    final IUser userInterface;

    public UserController(IUser userInterface) {
        this.userInterface = userInterface;
    }

    @PostMapping("/users")
    public ResponseEntity<UserModel> saveUser(@RequestBody @Valid UserRecordDto userRecordDto) {
        
        var userModel = new UserModel();
        BeanUtils.copyProperties(userRecordDto, userModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(userInterface.saveUser(userModel));
    }
    
}
