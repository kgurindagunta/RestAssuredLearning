package com.customRequests;

public class MarksPojo {

    private int maths;
    private int science;
    private int social;

    public MarksPojo(int maths, int science,int social){
        this.maths = maths;
        this.science = science;
        this.social = social;

    }

    public int getMaths() {
        return maths;
    }

    public void setMaths(int maths) {
        this.maths = maths;
    }

    public int getScience() {
        return science;
    }

    public void setScience(int science) {
        this.science = science;
    }

    public int getSocial() {
        return social;
    }

    public void setSocial(int social) {
        this.social = social;
    }
}
