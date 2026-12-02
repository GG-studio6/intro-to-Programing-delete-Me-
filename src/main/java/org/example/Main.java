package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
/*
1. git pull (obligated if work in group)
2. git add
3. git commit (give a memo with details)
4. git push (launch the rocket)

* git clone ( download the entire git repo)
* git status

command
cd: change diractory
ls: list, or display unhidden files/ directories
ls -a: list all files/directories
 */

        Student student = new Student("Mike");

        Course course = new Course("java");

        student.registerCourse(course);

        System.out.println(student);   // toString
    }
}
