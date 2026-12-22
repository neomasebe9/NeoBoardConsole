package com.neotech.neoboard

fun main(){
    val clock = SimClock(startSeconds = 3661)
    val card = Card("P-1", "Hello, Neo Masebe", Origin.PHONE, clock.now() )
    println(describe(card, clock))
    clock.advance(75)
    println(clock.format())
    println(card.age(clock))
}

