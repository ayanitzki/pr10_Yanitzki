class  PrintManage: Print{
    var printedItems = mutableListOf<String>()
    override fun ShowInfo() {
        println("Всего напечатано объектов: ${printedItems.size}")
    }
    fun print(print: Print){
        print.ShowInfo()
        when(print){
            is Cable -> printedItems.add("Кабель: ${print.calcQuality()}")
            is ShieldedCable -> printedItems.add("Экранированый кабель: ${print.calcQuality()}")
        }
    }
}