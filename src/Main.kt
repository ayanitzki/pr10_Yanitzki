fun main(){
    var cables = Array(3) { Cable() }
    for (i in 0 .. 1){
        println("Введите тип кабеля")
        cables[i].type = readln()
        println("Введите количество жил")
        cables[i].coresCount = readln()!!.toInt()
        if(cables[i].coresCount < 1){
            return println("Кол-во жил не может быть меньше 1")
        }
        println("Введите диаметр кабеля")
        cables[i].diametr = readln()!!.toDouble()
        if(cables[i].diametr < 0){
            return println("Диаметр не может быть меньше нуля")
        }
    }
    var shieldedCables = Array(3) { ShieldedCable() }
    for (i in 0 .. 1){
        println("Введите тип кабеля")
        shieldedCables[i].type = readln()
        println("Введите количество жил")
        shieldedCables[i].coresCount = readln()!!.toInt()
        if(cables[i].coresCount < 1){
            return println("Кол-во жил не может быть меньше 1")
        }
        println("Введите диаметр кабеля")
        shieldedCables[i].diametr = readln()!!.toDouble()
        if(cables[i].diametr < 0){
            return println("Диаметр не может быть меньше нуля")
        }
        println("Есть ли защита (true/false)")
        shieldedCables[i].hasBraid = readln()!!.toBoolean()
    }

    println("---------ВЫВОД ИНФОРМАЦИИ----------")
    for(i in 0..1){
        cables[i].ShowInfo()
    }
    for(i in 0..1){
        shieldedCables[i].ShowInfo()
    }

    var printManage = PrintManage()

    for(i in 0 .. 1){
        printManage.print(cables[i])
    }
    for(i in 0 .. 1){
        printManage.print(shieldedCables[i])
    }
    printManage.ShowInfo()

    readln()
}