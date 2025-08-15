package hello.hellospring.controller

import hello.hellospring.MemberService
import hello.hellospring.domain.Member
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping

@Controller
class MemberController(private val memberService: MemberService) {

    @GetMapping("/members/new")
    fun createForm() = "members/createMemberForm"

    @PostMapping("/members/new")
    fun create(form: MemberForm): String {
        val member = Member(form.name)
        memberService.join(member)

        return "redirect:/"
    }


}