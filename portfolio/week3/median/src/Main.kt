// Task 7.7.1: program to compute stats for a numeric dataset
fun median(args: List<Float>): Float{
    var listSize = args.size
    var argsArray =  Array<Float>(listSize){i: Int -> args[i]}
    if(listSize == 0){
        throw IllegalArgumentException()
    }
    // Bubble sort
    var sortDone = false
    var temp: Float = 0f
    while(sortDone == false){
        sortDone = true
        var i = 0
        while(i < (argsArray.size - 1)){
            if(argsArray[i] > argsArray[i+1]){
                temp = argsArray[i+1]
                argsArray[i+1] = argsArray[i]
                argsArray[i] = temp
                sortDone = false
            }
            i = i + 1
        }
    }
    // args sorted now
    var returnVal: Float
    if(argsArray.size % 2 > 0){
        listSize = listSize - 1
        returnVal = argsArray[listSize/2]
    }
    else{
        returnVal = (argsArray[listSize/2] + argsArray[listSize/2 - 1])/2
    }
    return returnVal
}