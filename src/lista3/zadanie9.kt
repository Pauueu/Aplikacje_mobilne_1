package lista3

data class StudentScore(val name: String, val subject: String, val score: Int)

fun main() {

    fun analyzeResults(students: List<StudentScore>): Triple<Map<String, List<StudentScore>>, List<StudentScore>, List<String>> {
        val (passed, failed) = students.partition { it.score >= 50 }
        val passedBySubject = passed.groupBy { it.subject }
        val subjectsAllPassed = students.groupBy { it.subject }.filter { (_, students) -> students.all {it.score >= 50 } }.keys.toList()

        return Triple(passedBySubject, failed, subjectsAllPassed)
    }

    val students = listOf(
        StudentScore("Alice", "Math", 78),
        StudentScore("Bob", "Math", 45),
        StudentScore("Charlie", "Physics", 92),
        StudentScore("Dave", "Physics", 55),
        StudentScore("Eve", "Physics", 40),
        StudentScore("Frank", "CS", 60),
        StudentScore("Grace", "CS", 80),
    )

    val (passedBySubject, failed, subjectsAllPassed) = analyzeResults(students)

    println("Zdani studenci według przedmiotów: $passedBySubject")
    println("Niezdani studenci: $failed")
    println("Przedmioty, w których wszyscy zdali: $subjectsAllPassed")
}