package Woodspring.SpringY.Controller;


import Woodspring.SpringY.Entity.Member;
import Woodspring.SpringY.Service.MemberService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/SpringY/Member")
public class MemberController {
    private static Logger logger = LoggerFactory.getLogger(MemberController.class);

    private MemberService memSrv;
    public MemberController(MemberService memSrv_) {
        logger.info(" Constructor Injection====");
        this.memSrv = memSrv_;
    }
    @GetMapping("/listMembers")
    public List<Member> listMembers(){
        return memSrv.listMembers();
    }

    @GetMapping("/find/{id}")
    public Member listMembers(@PathVariable int id){
        return memSrv.getMemberById( id);
    }

    @PutMapping("/newMember/name/{memName}/memState/{memState}/status/{status}")
    public Member newMember( @PathVariable String name, @PathVariable String memState, @PathVariable String status) {
        Member aMember = new Member( 0L, name, memState, status);
        aMember = memSrv.newMember( aMember);
        return aMember;
    }
    @GetMapping("/modify/{memId}/name/{memName}/memState/{memState}/status/{status}")
    public Member modifyMember( @PathVariable long memId, @PathVariable String name,@PathVariable String memState, @PathVariable String status) {
      Member aMember = new Member( memId, name, memState, status);
      aMember = memSrv.modifyMember( aMember);
      return aMember;
    }
}
