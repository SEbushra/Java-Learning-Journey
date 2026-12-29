package com.educationalplatformbackend.Model;

public class ACMer extends User {
    void changeUserRole(User user , Role newRole){
            user.role = newRole;
    }
}
