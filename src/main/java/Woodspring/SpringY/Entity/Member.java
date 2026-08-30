package Woodspring.SpringY.Entity;

import Woodspring.SpringY.util.GenerateMemberId;

public class Member {
    private long memberId;
    private String memberName;
    private String memberState;
    private String status;

    public Member(long memberId, String memberName, String memberState, String status) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.memberState = memberState;
        this.status = status;
    }
    public Member(long memberId,  String memberState, String status) {
        this.memberId = memberId;
        this.memberName = "DEFAULT";
        this.memberState = memberState;
        this.status = status;
    }
    public Member( String memberName, String memberState, String status) {
        this.memberId = GenerateMemberId.generateMemberId().getMemberId();
        this.memberName = memberName;
        this.memberState = memberState;
        this.status = status;
    }


    public long getMemberId() {
        return memberId;
    }

    public void setMemberId(long memberId) {
        this.memberId = memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getMemberState() {
        return memberState;
    }

    public void setMemberState(String memberState) {
        this.memberState = memberState;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format(" member name:%s, member id:%ld, state:%s, status:%s",
                memberName, memberId, memberState, status);
    }
}
