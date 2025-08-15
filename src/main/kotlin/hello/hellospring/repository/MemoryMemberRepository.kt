package hello.hellospring.repository

import hello.hellospring.domain.Member

class MemoryMemberRepository : MemberRepository {

    companion object {
        private val store = HashMap<Long, Member>()
        private var sequence = 0L
    }

    override fun save(member: Member): Member {
        val id = ++sequence
        member.id = id
        store[id] = member
        return member
    }

    override fun findById(id: Long): Member? {
        return store.get(id)
    }

    override fun findByName(name: String): Member? {
        return store.values.firstOrNull { it.name == name }
    }

    override fun findAll(): List<Member> {
        return store.values.toList()
    }

    fun clearStore() {
        store.clear()
    }
}