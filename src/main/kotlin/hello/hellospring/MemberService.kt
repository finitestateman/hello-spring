package hello.hellospring

import hello.hellospring.domain.Member
import hello.hellospring.repository.MemberRepository
import hello.hellospring.repository.MemoryMemberRepository

class MemberService(private val memberRepository: MemberRepository) {

    fun join(member: Member): Long {

        validateDuplicateMember(member)
        memberRepository.save(member)
        return member.id
    }

    private fun validateDuplicateMember(member: Member) {
        memberRepository.findByName(member.name)?.let { throw IllegalStateException("이미 존재하는 회원입니다.") }
    }

    fun findMembers(): List<Member> = memberRepository.findAll()

    fun findOne(memberId: Long): Member? = memberRepository.findById(memberId)
}