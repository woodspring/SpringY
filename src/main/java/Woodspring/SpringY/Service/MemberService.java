package Woodspring.SpringY.Service;


import Woodspring.SpringY.Entity.Member;
import Woodspring.SpringY.Repository.MemberRepository;
import Woodspring.SpringY.util.MemberGen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class MemberService {
    private static Logger logger = LoggerFactory.getLogger(MemberService.class);
    private static MemberRepository memberRepos;
    ConcurrentHashMap<Long, Member> members = new ConcurrentHashMap<>();
    public MemberService(MemberRepository memberRepos_) {
        logger.info("MemberService constructor injection");
        this.memberRepos = memberRepos_;

    }

    public List<Member> listMembers() {
        List<Member> memList = List.of( new Member(101, "ALFRED Huang", "GOLD", "active"),
                new Member(1001, "NANCY Tseng", "PRIMARY", "active"),
                new Member( 1201, "CINDY Huang", "Secondary", "active"),
                new Member( 1202, "DAPHNE HUang", "Secondary", "active"));
        memberRepos.insertMembers( memList);
        return memList;
    }
    public Member newMember( Member member_) {
        member_.setMemberId( getLastMemberId()+1L);
        memberRepos.putMember( member_);
        return member_;
    }

    public Member modifyMember( Member member_) {
        Member _member = memberRepos.modifyMember( member_);
        return _member;
    }

    public Member getMemberById(int id) {
        return memberRepos.getMemberById(id);
    }

    public long getLastMemberId() {
        return memberRepos.getLastMemberId();
    }

    public boolean init() {
        MemberGen genMem = new MemberGen();
        genMem.createMember(10).stream()
                .forEach( item -> {
                    members.putIfAbsent( item.getMemberId(), item);
                });
        return true;
    }

    public String listMember() {
        StringBuffer stBuf = new StringBuffer();
        for ( Long keyItem : members.keySet()) {
            stBuf.append("  Key:"+keyItem +" member:"+ members.get( keyItem).toString()+ " | ");
        }
        return stBuf.toString();
    }


}
