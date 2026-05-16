//ae_2026_02_steven_jacome_clase_4
fun main() {
    val name: String = "Steven"
    
    val lastName: String = "Jacome"
    println("Hola $name $lastName" )
}

fun main() {
    val student= Student(
    	id= 1,
    	name= "Steven",
    	email= "steven@gmail.com"
    )
    println(student)
}
//tercer comit
fun main() {
    val student= Student(
    	id= 1,
    	name= "Steven",
    	email= "steven@gmail.com",
        grade= 8,
        isActive= true
    )
    println(student)
    if(student.isACtive){
        println("El estudiante ${student.name} esta activo")
    } else{
        println("El estudiante %{student.name} No esta activo")
    }
}

    val status: String = if(student.isActive){
        "Activo"
    } else {
        "Inactivo"
    }
    println("El estudiante ${student.name} esta $status")
