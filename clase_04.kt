// ae_2026_02_steven_jacome_clase_4


data class Student(
    val id: Long,
    val name: String,
    val email: String,
    val grade: Int,
    val isActive: Boolean
)

fun getStudentResult(student: Student): String {
    return when (student.grade) {
        in 9..10 -> "Sobresaliente"
        in 7..8 -> "Aprobado"
        in 0..6 -> "Reprobado"
        else -> "Nota invalida"
    }
}

fun main() {
    val name: String = "Steven"
    val lastName: String = "Jacome"
    println("Hola $name $lastName")

    val student = Student(
        id = 1L,
        name = "Steven",
        email = "steven@gmail.com",
        grade = 8,
        isActive = false
    )
    println(student)
    
    if(student.isActive){
        println("El estudiante ${student.name} esta activo")
    } else {
        println("El estudiante ${student.name} No esta activo")
    }

    val status: String = if(student.isActive){
        "Activo"
    } else {
        "Inactivo"
    }
    println("El estudiante ${student.name} esta $status")

    val student2 = Student(
        id = 2L,
        name = "Joel",
        email = "Joel@gmail.com",
        grade = 5,
        isActive = true
    )

    val student3 = Student(
        id = 3L,
        name = "Isaac",
        email = "Isaac@gmail.com",
        grade = 10,
        isActive = true
    )

    val students = listOf(student, student2, student3)
    println(students)

    for (miVariable in students){
        if(miVariable.isActive){
            println("${miVariable.name} - ${miVariable.grade} - ${getStudentResult(miVariable)}")
        }
    }

}

