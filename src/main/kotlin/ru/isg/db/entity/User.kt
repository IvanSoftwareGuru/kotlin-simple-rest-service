package ru.isg.db.entity

import jakarta.persistence.*

@Entity
@Table(name = "users")
class User(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    var name: String,

    @OneToMany(
        mappedBy = "user",
        cascade = [CascadeType.ALL],
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    var emails: MutableList<Email> = mutableListOf()
) {

    fun addEmail(email: Email) {
        emails.add(email)
        email.user = this
    }

    fun removeEmail(email: Email) {
        emails.remove(email)
        email.user = null
    }
}