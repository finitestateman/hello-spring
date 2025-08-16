package hello.hellospring

import hello.hellospring.domain.Member
import hello.hellospring.repository.MemberRepository
import org.springframework.data.jpa.repository.JpaRepository

interface SpringDataJpaMemberRepository : JpaRepository<Member, Long>, MemberRepository {

    override fun findByName(name: String): Member?
}