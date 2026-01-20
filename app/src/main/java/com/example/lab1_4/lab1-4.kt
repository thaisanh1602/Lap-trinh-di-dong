package com.example.lab1_4

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.cancellation.CancellationException
import kotlin.math.PI

fun main(){
    println("Hello world")

    printBorder("Hello world! ", 2)
    printCakeBottom(5, 3)

    val myFirstDice = Dice_2(6)
    myFirstDice.roll()

    val myFirstDewelling = SquareCabin()
    println(myFirstDewelling.floorArea())

    val numbers = listOf(1, 2, 3, 4, 5, 6)
    println(numbers.size)
    println(numbers[0])

    println(listOf("red", "blue", "green").reversed())

    val entrees = mutableListOf<String>()
    entrees.add("spaghetti")
    println(entrees[0])
    entrees[0] = "lasagna"
    println(entrees[0])

    val myList = listOf("red", "blue", "green")
    for (element in myList) {
        println(element)
    }

    var index = 0
    while (index < myList.size) {
        println(myList[index])
        index++
    }

    val name1 = "Android"
    println(name1.length)

    val number = 10
    println("$number people")

    val groups = 5
    println("${number * groups} people")

    val squareCabin = SquareCabin()
    with(squareCabin) {
        println("Capacity: ${capacity}")
        println("Material: ${buildingMaterial}")
        println("Has room? ${hasRoom()}")
    }

    val radius = 2
    println(PI * radius * radius)

    fun addToppings(vararg toppings: String){
        for(topping in toppings) {
            println(topping)
        }
    }
    addToppings("mango", "apple", "banana")

    val numbers_1 = listOf(0, 3, 8, 4, 0, 5, 5, 8, 9, 2)
    val setOfNumbers = numbers_1.toSet()
    println(setOfNumbers)

    val set1 = setOf(1,2,3)
    val set2 = mutableSetOf(3, 4, 5)
    println(set1.intersect(set2))
    println(set1.union(set2))

    val peopleAges = mutableMapOf<String, Int>(
        "Fred" to 30,
        "Ann" to 23
    )
    peopleAges.put("Barbara", 42)
    peopleAges["Joe"] = 51
    peopleAges["Joe"] = 53

    println(peopleAges)
    peopleAges.forEach { print("${it.key} is ${it.value}")}

    val filteredNames = peopleAges.filter { it.key.length < 4 }
    println(filteredNames)

    println(peopleAges.map { "${it.key} is ${it.value}" }.joinToString(", ") )

    val words = listOf("about", "acute", "balloon", "best", "brief", "class")
    val filteredWords = words.filter { it.startsWith("b", ignoreCase = true) }
        .shuffled() // [brief, balloon, best]
        .take(2) // [brief, balloon]
        .sorted() // [balloon, brief]
    println(filteredWords)

    val names: String = "An"

    names?.let {
        println("Tên là $it")
    }
    class Person {
        var name: String = ""
        var age: Int = 0
    }
    val person = Person().apply {
        name = "An"
        age = 20
    }
    println(person.name) // An

    class GameViewModel {
        private var _currentScrambledWord = "test"
        val currentScrambledWord: String
            get() = _currentScrambledWord
    }

    val gameViewModel = GameViewModel()
    println(gameViewModel.currentScrambledWord)

    val triple: (Int) -> Int = {a: Int -> a*3}
    println(triple(5))

    println(DetailActivity.LETTER)

    lateinit var currentWord: String
    currentWord = "Anh"
    println(currentWord)

    var quantity : Int? = null
    quantity ?: 0 // 0
    quantity = 4
    quantity ?: 0 // 4

    suspend fun getValue(): Double {
        delay(1500)
        return 42.5
    }


    suspend fun processValue(): Double {
        val value = getValue()
        return value * 2
    }

    val job: Job = GlobalScope.launch {
        val output = getValue()
        println(output)
    }

    runBlocking {
        val output = getValue()
       println("Blocking the thread job $output")
    }

    val job1: Job = GlobalScope.launch {
        try {
            val output = getValue()
            println("Job is completed with: $output")
        } catch (e: CancellationException) {
            println("Job was canceled!")
        }
    }
    job1.cancel()

    runBlocking {
        val deferred: Deferred<Double> = async {
            getValue()
        }
        println("Doing something else while waiting...")
        val output = deferred.await()
        println("async/await output = $output")
    }

    val direction = Direction.NORTH
    println(direction)

    try {
        val result = 1/0
    } catch (exception: Exception) {
        println("Having a error");
    }
}

fun printText() {
    println("This is the text to print!")
}

// This is a comment line.
// This is another comment.

val age = "5"
val name = "Rover"

var roll = 6
var rolledValue: Int = 4

fun InMauCoChuoi() {
    println("You are already ${age}!")
    println("You are already ${age} days old, ${name}!")
}

fun printHello () {
    println ("Hello Kotlin")
}

fun printBorder(border: String, timesToRepeat: Int) {
    repeat(timesToRepeat) {
        print(border)
    }
    println()
}

fun roll(): Int {
    val randomNumber = (1..6).random()
    return randomNumber
}

val diceRange = (1..6)
val randomNumber: Int = diceRange.random()



fun printBorder() {
    repeat(23) {
        print("=")
    }
}

fun printCakeBottom(age: Int, layers: Int) {
    repeat(layers) {
        repeat(age + 2) {
            print("@")
        }
        println()
    }
}

fun ifelse() {
    val num = 4
    if (num > 4) {
        println("The variable is greater than 4")
    } else if (num == 4) {
        println("The variable is equal to 4")
    } else {
        println("The variable is less than 4")
    }
}

val rollResult: Int = (1..6).random()
val luckyNumber: Int = 10
fun RollDice() {
    when (rollResult) {
        luckyNumber -> println("You won!")
        1 -> println("So sorry! You rolled a 1. Try again!")
        2 -> println("Sadly, you rolled a 2. Try again!")
        3 -> println("Unfortunately, you rolled a 3. Try again!")
        4 -> println("No luck! You rolled a 4. Try again!")
        5 -> println("Don't cry! You rolled a 5. Try again!")
        6 -> println("Apologies! you rolled a 6. Try again!")
    }
}

enum class Direction {
    NORTH, SOUTH, WEST, EAST
}
class DetailActivity : AppCompatActivity() {

    companion object {
        const val LETTER = "letter"
    }
}


fun randomDice(): Int{
    val diceRoll = (1..6).random()
    val drawableResource = when (diceRoll) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }
    return drawableResource
}

class Dice {
    var sides = 6

    fun roll() {
        val randomNumber = (1..6).random()
        println(randomNumber)
    }
}

class Dice_2(val numSides: Int){
    fun roll() {
        val randomNumber = (1..6).random()
        println(randomNumber)
    }
}

abstract class Dwelling() {
    abstract var areaPerFloor: Double
    abstract var capacity: Int
    abstract var buildingMaterial: String
    abstract fun hasRoom() :Int
    abstract fun floorArea(): Double
}


class SquareCabin() : Dwelling(){

    val floors = 2
    override var areaPerFloor = 2.0
    override var capacity = 3
    override var buildingMaterial = "wood"
    override fun hasRoom(): Int {
        return 3 * floors
    }
    override fun floorArea(): Double {
        return 2.0 * areaPerFloor
    }
}

