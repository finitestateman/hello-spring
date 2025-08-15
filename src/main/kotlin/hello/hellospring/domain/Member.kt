package hello.hellospring.domain

data class Member(var name: String = "") {
    constructor(id: Long, name: String) : this(name) {
        this.id = id
    }

    var id: Long = -1L
        internal set
}
