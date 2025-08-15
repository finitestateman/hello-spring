package hello.hellospring.controller

import hello.hellospring.MemberService
import org.springframework.stereotype.Controller

@Controller
class MemberController(private val memberService: MemberService) {

}