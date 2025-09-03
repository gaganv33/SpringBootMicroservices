package com.example.accounts.enitity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Account extends BaseEntity {
    @Id
    private Long accountNumber;
    private String accountType;
    private String branchAddress;
    @OneToOne(mappedBy = "account", fetch = FetchType.LAZY)
    private Customer customer;
}
