package Woodspring.SpringY.util;

import Woodspring.SpringY.Entity.Member;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MemberGen {

   public  List<Member> createMember(int num) {
        return IntStream.rangeClosed(0, num).mapToObj( item ->{

            Long id = GenerateMemberId.generateMemberId().getMemberId();
            String memName = new String("TOR-"+item+"=--=ONTARIO");
            String state = ( item % 4 ==0 ) ? "GOLD" :
                            ( item % 4 ==1) ? "PRIEUM" :
                                    ( item % 4 == 2) ? "SLIVER" : "BROWN";
            return new Member(id, memName, state);
        } ).collect(Collectors.toList());

    }
    public  List<Member> createMembers(int num, String tag) {
        return IntStream.rangeClosed(0, num).mapToObj( item ->{

            Long id = GenerateMemberId.generateMemberId().getMemberId();
            String memName = new String("TOR-"+item+"="+tag+"=ONTARIO");
            String state = ( item % 4 ==0 ) ? "GOLD" :
                    ( item % 4 ==1) ? "PRIEUM" :
                            ( item % 4 == 2) ? "SLIVER" : "BROWN";
            return new Member(id, memName, state);
        } ).collect(Collectors.toList());

    }
}
