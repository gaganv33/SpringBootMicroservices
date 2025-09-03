package com.example.accounts.dto;

import com.example.accounts.enitity.Account;
import lombok.Data;

@Data
public class CustomerDto {
    private String name;
    private String email;
    private String phoneNumber;
    private Account account;
}
