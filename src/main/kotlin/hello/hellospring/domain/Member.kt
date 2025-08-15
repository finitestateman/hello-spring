package hello.hellospring.domain

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
class Member(

//    @Column(name = "username")
    var name: String = ""

) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    constructor(id: Long, name: String) : this(name) {
        this.id = id
    }
}