package hello.hellospring

import hello.hellospring.repository.MemberRepository
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class SpringConfig(private val memberRepository: MemberRepository) {

    @Bean
    fun memberService() = MemberService(memberRepository)

//    @Bean
//    fun memberRepository() = JpaMemberRepository(em)

//    @Bean
//    fun timeTraceAop()= TimeTraceAop()
}