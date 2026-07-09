package Teste.Final.demo.CooperativeMagmentSystem.Members;

import Teste.Final.demo.CooperativeMagmentSystem.Exception.DuplicateResourceException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private  final  MemberRepository memberRepository;


   public  List<Member> getAllMembers(){
       return  memberRepository.findAll();
   }
   public  Member getMemberById(Long id){
       return memberRepository.findById(id)
               .orElseThrow(()-> new RuntimeException("Member not found"+id));
   }
   public Member saveMember(Member member){
       if (memberRepository.existsByMembershipNo(member.getMembershipNo())){
           throw new DuplicateResourceException("Membership Number already exists");


       }
       return  memberRepository.save(member);
   }
   public Member updateMember(Long id, Member member){
       Member existing = getMemberById(id);

       existing.setMembershipNo(member.getMembershipNo());
       existing.setFirstname(member.getFirstname());
       existing.setLastname(member.getLastname());
       existing.setGender(member.getGender());
       existing.setDateOfBirth(member.getDateOfBirth());
       existing.setPhone(member.getPhone());
       existing.setEmail(member.getEmail());
       existing.setAddress(member.getAddress());
       existing.setRegistrationDate(member.getRegistrationDate());
       existing.setStatus(member.getStatus());
       existing.setUser(member.getUser());
       return  memberRepository.save(existing);
   }

   public void deleteMember(Long id){
       memberRepository.deleteById(id);
   }
}
