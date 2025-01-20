package com.example.PNB.APIs.PNBEntity;

import javax.persistence.*;

@Entity
@Table(name = "user_master")
public class UserMasterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userid;

    @Column(name = "user_name")
    private String userName;

    @Column(name = "cert_link")
    private String certLink;

   @Column(name = "rupenet_code")
    private String rupenetCode;

    @Column(name = "state")
    private String state;

    @Column(name = "user_type")
    private int userType;

    @Column(name = "asm_id")
    private String asmId;

    public Long getUserid() {
        return userid;
    }

    public void setUserid(Long userid) {
        this.userid = userid;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getCertLink() {
        return certLink;
    }

    public void setCertLink(String certLink) {
        this.certLink = certLink;
    }

    public String getRupenetCode() {
        return rupenetCode;
    }

    public void setRupenetCode(String rupenetCode) {
        this.rupenetCode = rupenetCode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
    public int getUserType() {
        return userType;
    }

    public void setUserType(int userType) {
        this.userType = userType;
    }

    public String getAsmId() {
        return asmId;
    }

    public void setAsmId(String asmId) {
        this.asmId = asmId;
    }
}
