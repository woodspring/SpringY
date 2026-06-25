package Woodspring.SpringY.Repository;

import Woodspring.SpringY.Entity.Member;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.ConcurrentSkipListMap;

@Component
public class MemberRepository {
    private static Logger logger = LoggerFactory.getLogger(MemberRepository.class);

    private ConcurrentSkipListMap<Long, Member> members = new ConcurrentSkipListMap<>();

    public void insertMembers( List<Member> members_) {
        members_.stream().forEach( item -> {
            members.put( item.getMemberId(), item);
        });
    }
    public boolean putMember( Member member_) {
        boolean returnB = true;
        if  (members.putIfAbsent( member_.getMemberId(), member_) == null) {
            modifyMember( member_);
            returnB = false;
        }
        return returnB;
    }

    public Member modifyMember(Member member_) {
        Member member = member_;
        if ( members.get( member_.getMemberId()) == null) {
            members.put(member_.getMemberId(), member_);
        } else {
            Member theMember = members.get( member_.getMemberId());
            if (member_.getMemberName() != null &&  !(member_.getMemberName().isEmpty()) &&
                    !(theMember.getMemberName().equals(member_.getMemberName()))) {
                theMember.setMemberName(member_.getMemberName());
            }
            if (member_.getMemberState() != null &&  !(member_.getMemberState().isEmpty()) &&
                    !(theMember.getMemberState().equals(member_.getMemberState()))) {
                theMember.setMemberState(member_.getMemberState());
            }
            if (member_.getStatus() != null &&  !(member_.getStatus().isEmpty()) &&
                    !(theMember.getStatus().equals(member_.getStatus()))) {
                theMember.setStatus(member_.getStatus());
            }
            members.put( theMember.getMemberId(), theMember);
            member = theMember;
        }
        return member;
    }

    public Member getMemberById( long id ) {
        return members.get(id);
    }

    public long getLastMemberId() {
        return members.lastKey().longValue();
    }


}
