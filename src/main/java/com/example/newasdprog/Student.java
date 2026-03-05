package com.example.newasdprog;

public class Student implements Cloneable{
    private int id;
    private String name;
    private int math;
    private int ukr;
    private int hist;
    private int engl;
    private double serbal;

    public Student(String name, int math, int ukr, int hist, int engl) {

        this.name = name;
        this.math = math;
        this.ukr = ukr;
        this.hist=hist;
        this.engl=engl;
        refreshserbal();
        //serbal = ((double)(math+ukr+hist+engl))/4.0;
    }
    private void refreshserbal()
    {
        serbal = ((double)(math+ukr+hist+engl))/4.0;
    }

    public Student() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        refreshserbal();
    }

    public int getMath() {
        return math;
    }

    public void setMath(int math) {
        this.math = math;refreshserbal();
    }

    public int getUkr() {
        return ukr;
    }

    public void setUkr(int ukr) {
        this.ukr = ukr;refreshserbal();
    }
    public int getHist() {
        return hist;
    }

    public void setHist(int hist) {
        this.hist = hist;refreshserbal();
    }
    public int getEngl() {
        return engl;
    }

    public void setEngl(int engl) {
        this.engl = engl;refreshserbal();
    }
    public double getSerbal() {
        return serbal;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
