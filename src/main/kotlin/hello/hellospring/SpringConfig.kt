package hello.hellospring

import hello.hellospring.repository.MemoryMemberRepository
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class SpringConfig {

    @Bean
    fun memberService() = MemberService(this.memberRepository())

    @Bean
    fun memberRepository() = MemoryMemberRepository()
}