// ae_2026_02_steven_jacome_clase_4


data class Student(
    val id: Int,
    val name: String,
    val email: String,
    val grade: Int = 0,
    val isActive: Boolean = false
)


fun main() {
    
    // --- PARTE 1 ---
    val name: String = "Steven"
    val lastName: String = "Jacome"
    println("Hola $name $lastName" )

    
    val student1 = Student(
        id= 1,
        name= "Steven",
        email= "steven@gmail.com"
    )
    println(student1)

    // --- PARTE 3 (Tercer commit) ---
    val student = Student(
        id= 1,
        name= "Steven",
        email= "steven@gmail.com",
        grade= 8,
        isActive= true
    )
    println(student)
    
    if(student.isActive){ 
        println("El estudiante ${student.name} esta activo")
    } else{
        println("El estudiante ${student.name} No esta activo") 
    }

    val status: String = if(student.isActive){
        "Activo"
    } else {
        "Inactivo"
    }
    println("El estudiante ${student.name} esta $status")

    val student2 = Student(
        id= 2,
        name= "Joel",
        email= "Joel@gmail.com",
        grade= 5,
        isActive= true
    )
    
    val student3 = Student(
        id= 3,
        name= "Isaac",
        email= "Isaac@gmail.com",
        grade= 10,
        isActive= true
    )
    
    val students = listOf(student, student2, student3) 
    println(students) 
    
    
    for (estudianteIterado in students){ 
        if(estudianteIterado.isActive){ 
            println("${estudianteIterado.name} - ${estudianteIterado.grade}")
        }
    }
}
