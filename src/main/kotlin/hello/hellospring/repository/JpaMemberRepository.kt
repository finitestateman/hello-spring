package hello.hellospring.repository

import hello.hellospring.domain.Member
import jakarta.persistence.EntityManager

class JpaMemberRepository(private val em: EntityManager) : MemberRepository {

    override fun save(member: Member) =
        member.also { em.persist(it) }

    override fun findById(id: Long): Member? =
        em.find(Member::class.java, id)


    override fun findByName(name: String): Member? =
        em.createQuery("SELECT m FROM Member m WHERE m.name = :name", Member::class.java)
            .setParameter("name", name)
            .resultList
            .firstOrNull()

    override fun findAll(): List<Member> =
        em.createQuery("SELECT m FROM Member m", Member::class.java)
            .resultList
}