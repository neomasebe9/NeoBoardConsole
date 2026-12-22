package com.neotech.neoboard

enum class Origin {PHONE, LAPTOP}
enum class Status {WAITING, SENT, FAILED}
enum class SendResult {OK, OFFLINE}

data class Card(
    var id: String,
    var text: String,
    var origin: Origin,
    var createdAt: Long,
    var status: Status = Status.SENT,
    var attempts: Int = 0,
    var pinned: Boolean = false
)

fun Card.age(clock: SimClock): Long{
    return (clock.now() - createdAt)
}

fun String.preview(max: Int = 30): String {
    if (this.length <= max){
        return this
    }
    return this.substring(0, 30) + "..."
}

class SimClock(var startSeconds: Long = 32400){
    fun now(): Long{
        return startSeconds
    }

    fun advance(by: Long){
        startSeconds += by
    }

    fun format(t: Long = startSeconds): String{
        var hours = (t / 3600).toString().padStart(2,'0')
        var minutes = ((t % 3600) / 60).toString().padStart(2,'0')
        var seconds = (t % 60).toString().padStart(2,'0')

        return "$hours:$minutes:$seconds"
    }
}

class Connectivity(var online: Boolean = true)

fun describe(card: Card, clock: SimClock): String{
    return "${card.id.padEnd(4,' ')} >> [${card.createdAt}] ${card.text.preview()} (${card.status})"
}

fun log(clock: SimClock, who: Origin, message: String): String {
    return "${clock.format()}" + "$who".padStart(6, ' ') + "$message"
}