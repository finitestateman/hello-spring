package hello.hellospring.repository

import hello.hellospring.domain.Member
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.jdbc.core.RowMapper
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource
import org.springframework.jdbc.core.simple.SimpleJdbcInsert
import javax.sql.DataSource

class JdbcTemplateMemberRepository(dataSource: DataSource) : MemberRepository {

    private val jdbcTemplate: JdbcTemplate = JdbcTemplate(dataSource)

    override fun save(member: Member): Member {
        val jdbcInsert = SimpleJdbcInsert(jdbcTemplate)
        jdbcInsert.withTableName("member").usingGeneratedKeyColumns("id")

        val parameters = mapOf("name" to member.name)

        val key = jdbcInsert.executeAndReturnKey(MapSqlParameterSource(parameters))
        member.id = key.toLong()

        return member
    }

    override fun findById(id: Long): Member? =
        jdbcTemplate
            .query("SELECT * FROM MEMBER WHERE id = ?", memberRowMapper(), id)
            .first()

    override fun findByName(name: String): Member? =
        jdbcTemplate
            .query("SELECT * FROM MEMBER WHERE name = ?", memberRowMapper(), name)
            .first()

    override fun findAll(): List<Member> =
        jdbcTemplate.query("SELECT * FROM MEMBER", memberRowMapper())

    private fun memberRowMapper(): RowMapper<Member> =
        RowMapper { rs, _ -> Member(rs.getLong("id"), rs.getString("name")) }
}