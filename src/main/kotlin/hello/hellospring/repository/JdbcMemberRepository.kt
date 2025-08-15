package hello.hellospring.repository

import hello.hellospring.domain.Member
import java.sql.SQLException
import java.sql.Statement
import java.util.Collections
import javax.sql.DataSource

class JdbcMemberRepository(private val dataSource: DataSource) : MemberRepository {

    override fun save(member: Member): Member {
        return dataSource.connection.use { conn ->
            val sql = "INSERT INTO MEMBER(name) VALUES(?)"

            conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS).use { pstmt ->
                pstmt.setString(1, member.name)
                pstmt.executeUpdate()

                pstmt.generatedKeys.use { rs ->
                    member.id = rs.takeIf { it.next() }?.getLong("id")
                        ?: throw SQLException("id 조회 실패")
                }
            }
            member
        }
    }

    override fun findById(id: Long): Member? {

        return dataSource.connection.use { conn ->
            val sql = "SELECT * FROM MEMBER WHERE id = ?"
            conn.prepareStatement(sql).use { pstmt ->
                pstmt.setLong(1, id)

                pstmt.executeQuery().use { rs ->
                    rs.takeIf { it.next() }?.let {
                        val id = it.getLong("id")
                        val name = it.getString("name")
                        Member(id, name)
                    }
                }
            }
        }
    }

    override fun findByName(name: String): Member? {

        return dataSource.connection.use { conn ->
            val sql = "SELECT * FROM MEMBER WHERE NAME = ?"
            conn.prepareStatement(sql).use { pstmt ->
                pstmt.setString(1, name)
                pstmt.executeQuery().use { rs ->
                    rs.takeIf { it.next() }?.let {
                        val id = it.getLong("id")
                        val name = it.getString("name")
                        Member(id, name)
                    }
                }
            }
        }
    }

    override fun findAll(): List<Member> {
        return dataSource.connection.use { conn ->
            val sql = "SELECT * FROM MEMBER"
            conn.prepareStatement(sql).use { pstmt ->
                pstmt.executeQuery().use { rs ->
                    generateSequence { if (rs.next()) rs else null }
                        .map { Member(it.getLong("id"), it.getString("name")) }
                        .toList()
                }
            }
        }
    }
}