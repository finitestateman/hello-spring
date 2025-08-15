package hello.hellospring

import hello.hellospring.repository.JdbcMemberRepository
import hello.hellospring.repository.MemberRepository
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import javax.sql.DataSource

@Configuration
class SpringConfig(private val dataSource: DataSource) {

    @Bean
    fun memberService() = MemberService(this.memberRepository())
    
    @Bean
    fun memberRepository() = JdbcMemberRepository(dataSource)
}