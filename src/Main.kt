fun sumArray(arr: IntArray):Int{
    var total=0
    for (i in arr.indices){
        total+=arr[i]
    }
    return  total
}

fun maxOfNumbers(vararg numbers: Int):Int{
    if (numbers.isEmpty()){
        throw IllegalArgumentException("One argument please?")
    }

    var max = numbers[0]
    for (i in 1 until numbers.size){
        if (numbers[i]>max){
            max = numbers[i]
        }
    }
    return max
}

fun main(){
    //1
    val numbers= intArrayOf(5,8,3,12,7)
    val sumResult=sumArray(numbers)
    println("Sum element of array: $sumResult")

    //2
    println("\nSearch max:")
    println("Max 1: ${maxOfNumbers(3,7,2,9,1)}")
    println("Max 2: ${maxOfNumbers(10,4,6)}")
    println("Max 3: ${maxOfNumbers(5)}")
    println("Max 4: ${maxOfNumbers(8,3,12,7,4,9)}")

}