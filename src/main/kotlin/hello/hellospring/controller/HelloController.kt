package hello.hellospring.controller

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseBody

@Controller
class HelloController {

    @GetMapping("hello")
    fun hello(model: Model): String {
        model.addAttribute("data", "hello!!")
        return "hello"
    }

    @GetMapping("hello-mvc")
    fun heloMvc(@RequestParam("name", required = true) name: String, model: Model): String {
        model.addAttribute("name", name)
        return "hello-template"
    }

    @GetMapping("hello-string")
    // ResponseBody를 붙이면 템플릿이 아니라 리턴문자열 그대로를 리턴한다
    @ResponseBody
    fun helloString(@RequestParam("name") name: String): String {
        return "hello $name";
    }


    @GetMapping("hello-api")
    @ResponseBody
    fun helloApi(@RequestParam("name") name: String): Hello {
        val hello = Hello(name)
        return hello

    }

    data class Hello(val name: String)
}