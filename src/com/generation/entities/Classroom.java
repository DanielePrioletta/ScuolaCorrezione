package com.generation.entities;

import java.util.ArrayList;

/**
 * Una classe è un insieme di studenti
	ha come proprietà:
 	year
 	section (singolo char)

 * Classroom 1 - N studenti
 * qui vogliamo lista studenti
 */
public class Classroom
{
    private Long id; // PK
    private int year;
    private char section;

    private ArrayList<Student> students;

    public Classroom ()
    {
        this.students =new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public char getSection() {
        return section;
    }

    public void setSection(char section) {
        this.section = section;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
	/**
	 * TODO
	 * Come quello nei treni per aggiungere ticket a Route
	 * Ricordatevi anche di fare il setter di Classroom bene in Student
	 */
	public void addStudent(Student s)
	{
        if (s != null && !students.contains(s))
        {
            students.add(s);
            s.setClassroom(this);
        }
	}
	/**
	 * TODO
	 * Voglio il numero di studenti che passano l'anno
	 */
	public int numberPromoted()
	{
		int count=0;
        for (Student s: students)
            if (s.isPromoted())
                count ++;
        return count;
	}

	/**
	 * TODO
	 * Voglio la percentuale di promossi sul totale
	 * se 10 studenti di cui 8 passano allora 0.8
	 */
	public double percentagePromoted()
	{
		if (students.isEmpty())
            return 0;
        return (double) numberPromoted() / students.size();
	}
    public String toString()
    {
        return "Classroom{" +
                "year=" + year +
                ", section=" + section +
                ", students=" + students.size() +
                '}';
    }

}
