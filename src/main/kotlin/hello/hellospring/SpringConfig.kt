package hello.hellospring

import hello.hellospring.repository.JpaMemberRepository
import jakarta.persistence.EntityManager
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class SpringConfig(private val em: EntityManager) {

    @Bean
    fun memberService() = MemberService(this.memberRepository())
    
    @Bean
    fun memberRepository() = JpaMemberRepository(em)
}