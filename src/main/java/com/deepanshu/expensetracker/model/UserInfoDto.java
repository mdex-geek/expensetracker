package com.deepanshu.expensetracker.model;

import com.deepanshu.expensetracker.Entity.UserInfo;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class UserInfoDto extends UserInfo {

    private String username;
    private String lastName;
    private Long phoneNumber;
    private String email;
}
