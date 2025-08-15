package hello.hellospring.domain

data class Member(val name: String = "") {
    var id: Long = -1L
        internal set
}
