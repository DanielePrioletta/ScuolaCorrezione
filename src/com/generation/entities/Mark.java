package com.generation.entities;

import java.time.LocalDate;

/**
 * Un voto ha 3 proprietà
 * subject
 * value (tra 1 e 10)
 * day (giorno in cui è stato dato, local date)
 *
 * Studente 1 - N Marks
 * Proprietà relazionale + pk/fk
 * qui vogliamo singola proprietà studente + fk
 *
 *
 *
 */
public class Mark
{
    private String subject;
    private int value;
    private LocalDate day;

    private Student student;

    public Mark (String subject,int value,LocalDate day,Student student)
    {
        this.subject =subject;
        setValue(value);
        this.day = day;
        this.student = student;
    }

    public String getSubject ()
    {
        return subject;
    }
    public void setSubject(String subject)
    {
        this.subject = subject;
    }

    public int getValue()
    {
        return value;
    }

    public void setValue(int value) {
        if (value < 1 || value > 10)
            throw new IllegalArgumentException("Il voto deve  essere tra 1 e 10");
        this.value = value;
    }

    public LocalDate getDay()
    {
        return day;
    }

    public void setDay(LocalDate day)
    {
        this.day = day;
    }

    public Student getStudent()
    {
        return student;
    }

    public void setStudent(Student student)
    {
        this.student = student;
    }
    public boolean isSufficient()
    {
        return value > 6;
    }

    /**
	 * TODO
	 * Deve dare true se il value è maggiore uguale a 6
	 * MACCHERONICO
	 */
	public String toString()
	{
		return "Mark{" +
                "subject='" + subject + '\'' +
                ", value=" + value +
                ", day=" + day +
                ", student=" + (student != null ? student.getName() : "N/A") +
                '}';
	}
}
