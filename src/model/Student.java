package model;

public class Student {
    private String nim;
    private String name;
    private int score;

    public Student(String nim, String name, int score) {
        this.nim = nim;
        this.name = name;
        this.score = score;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "Student{" +
                "nim=" + nim +
                ", name='" + name + '\'' +
                ", score='" + score + '\'' +
                '}';
    }

    
}
