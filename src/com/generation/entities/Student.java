package com.generation.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/**
 * Uno studente ha come proprietà
 * name - surname - dob (data di nascita, local date, formato base yyyy-mm-dd)
 *
 * Classroom 1 - N studenti
 * Proprietà relazionale + pk/fk
 * qui vogliamo fk classroom + singola proprietà classroom
 *
 * Studente 1 - N Marks
 * Proprietà relazionale + pk/fk
 * qui vogliamo lista Marks
 */
public class Student
{

	/**
	 * TODO
	 * Come quello nei treni per aggiungere ticket a Route
	 * Ricordatevi anche di fare il setter di Student bene in Mark
	 */
    private Long id;
	private String name;
    private String surname;
    private LocalDate dob;

    private Classroom classroom;
    private Long classroomId;
    private ArrayList<Mark> marks;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public Student ()
    {
        this.marks = new ArrayList<>();
    }

    public Long getClassroomId() {
        return classroomId;
    }

    public void setClassroomId(Long classroomId) {
        this.classroomId = classroomId;
    }

    public String getName ()
    {
        return name;
    }
    public void setName (String name)
    {
        this.name = name;
    }

    public String getSurname ()
    {
        return surname;
    }
    public void setSurname(String surname)
    {
        this.surname = surname;
    }

    public LocalDate getDob ()
    {
        return dob;
    }
    public void setDob(LocalDate dob)
    {
        this.dob = dob;
    }

    public Classroom getClassroom ()
    {
        return classroom;
    }
    public void setClassroom(Classroom classroom)
    {
        if (this.classroom== classroom)
            return;
        this.classroom = classroom;
        this.classroomId = classroom.getId();
        classroom.addStudent(this);
    }

    public ArrayList<Mark> getMarks()
    {
        return marks;
    }

    public void addMark(Mark m)
	{
        if (m != null && !marks.contains(m))
        {
            marks.add(m);
            m.setStudent(this);
        }
	}

	/**
	 * TODO
	 * Deve restituire la media totale dei value dei voti
	 */
	public double averageMark()
	{
		if (marks.isEmpty())
            return 0;

        double sum = 0;
        for (Mark m : marks)
            sum += m.getValue();
        return sum/marks.size();
	}

	/**
	 * TODO
	 * Voglio sapere quante insufficienze ha in percentuale
	 * es: 10 voti di cui 2 insufficienti allora deve restituire 0.2
	 */
	public double failingPercentage()
	{
		if (marks.isEmpty())
            return 0;

        int failing = 0;
        for (Mark m :marks)
            if (!m.isSufficient())
                failing++;
        return (double) failing/marks.size();
	}

	/**
	 * TODO
	 * Uno studente passa l'anno se ha media maggiore uguale di 7
	 * e meno del 0.15 di insufficienze
	 */
	public boolean isPromoted()
	{
		return averageMark() >=7 && failingPercentage() <0.15;
	}

	/**
	 * TODO
	 * PER ULTIMISSIMO MI RACCOMANDO
	 * Voglio che restituisca una mappa dove le chiavi sono i nomi
	 * delle materie e i valori la media per quella materia
	 */
	public HashMap<String,Double> averagePerSubject()
	{
		HashMap<String,ArrayList<Integer>> temp = new HashMap<>();
        for (Mark m : marks)
            if(!temp.containsKey(m.getSubject()))
            {
                ArrayList<Integer> voti = new ArrayList<>();
                voti.add(m.getValue());
                temp.put(m.getSubject(),voti);
            }
            else
                temp.get(m.getSubject()).add(m.getValue());



        HashMap <String,Double> result = new HashMap<>();
        for (String subject : temp.keySet())
        {
            ArrayList<Integer> values = temp.get(subject);
            int sum = 0;
            for (int v : values)
                sum += v;
            result.put(subject,(double) sum/values.size());
        }
        return result;
	}
    public String toString()
    {
        return "Student{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", dob=" + dob +
                ", marks=" + marks.size() +
                '}';
    }
}
