package hello.hellospring

import hello.hellospring.domain.Member
import hello.hellospring.repository.MemberRepository
import hello.hellospring.repository.MemoryMemberRepository
import org.assertj.core.api.Assertions
import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.lang.IllegalStateException

class MemberServiceTest() {

    lateinit var memberService: MemberService;
    lateinit var memberRepository: MemoryMemberRepository;

    @BeforeEach
    fun beforeEach() {
        memberRepository = MemoryMemberRepository()
        memberService = MemberService(memberRepository)
    }

    @AfterEach
    fun afterEach() = memberRepository.clearStore()

    @Test
    fun join() {

        // given
        val member = Member("hello")


        // when
        val saveId = memberService.join(member)

        // then
        val findMember = memberService.findOne(saveId)!!
        assertThat(member.name).isEqualTo(findMember.name)

    }

    @Test
    fun dupeJoinException() {

        // given
        val member1 = Member("spring")
        val member2 = Member("spring")

        val findMembers = memberService.findMembers()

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

    @Test
    fun findMembers() {
    }

    @Test
    fun findOne() {
    }

}