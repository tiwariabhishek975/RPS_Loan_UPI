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

    @Column(name = "rupenet_bc_name")
    private String rupenetBcName;

    @Column(name = "rupenet_bc_id")
    private String rupenetBcId;

    @Column(name = "rupenet_bc_state")
    private String rupenetBcState;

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

    public String getRupenetBcName() {
        return rupenetBcName;
    }

    public void setRupenetBcName(String rupenetBcName) {
        this.rupenetBcName = rupenetBcName;
    }

    public String getRupenetBcId() {
        return rupenetBcId;
    }

    public void setRupenetBcId(String rupenetBcId) {
        this.rupenetBcId = rupenetBcId;
    }

    public String getRupenetBcState() {
        return rupenetBcState;
    }

    public void setRupenetBcState(String rupenetBcState) {
        this.rupenetBcState = rupenetBcState;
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
