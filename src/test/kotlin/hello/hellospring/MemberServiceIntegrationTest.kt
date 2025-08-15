package hello.hellospring

import hello.hellospring.domain.Member
import hello.hellospring.repository.MemberRepository
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.transaction.annotation.Transactional

@SpringBootTest
@Transactional
class MemberServiceIntegrationTest @Autowired constructor(
    private val memberService: MemberService,
    private val memberRepository: MemberRepository
) {

    @Test
//    @Commit
    fun join() {

        // given
        val member = Member("hello")

        // when
        val saveId = memberService.join(member)

        // then
        val findMember = memberService.findOne(saveId!!)!!
        assertThat(member.name).isEqualTo(findMember.name)

    }

    @Test
    fun dupeJoinException() {

        // given
        val member1 = Member("spring")
        val member2 = Member("spring")

        memberService.findMembers()

        // when
        memberService.join(member1)
        val e = assertThrows<IllegalStateException> {
            memberService.join(member2)
        }

//        try {
//            memberService.join(member2)
//            fail()
//        } catch (e: IllegalStateException) {
//            assertThat(e.message).isEqualTo("이미 존재하는 회원입니다.")
//        }

        // then
        assertThat(e.message).isEqualTo("이미 존재하는 회원입니다.")

    }
}