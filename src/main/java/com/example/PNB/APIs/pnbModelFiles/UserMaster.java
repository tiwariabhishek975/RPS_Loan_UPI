package com.example.PNB.APIs.pnbModelFiles;

import javax.persistence.*;

@Entity
@Table(name = "user_master")
public class UserMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userid")
    private Long userId;

    @Column(name = "user_name")
    private String userName;

    @Column(name = "user_type")
    private int userType;

    @Column(name = "asm_id")
    private String asmId; // Changed to String as per the database schema

    public Long getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public int getUserType() {
        return userType;
    }

    public String getAsmId() {
        return asmId; // Updated to String
    }
}
//chnage
