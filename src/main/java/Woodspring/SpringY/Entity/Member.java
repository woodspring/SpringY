package Woodspring.SpringY.Entity;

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
}
