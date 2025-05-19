//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.fragments;

public class ProblemProgressForData {
    public String sort;
    public int problemPictureId;

    public String time;

    public String location;
    public ProblemProgressForData(String sort, String time, String location ,int problemPictureId){
        this.location = location;
        this.time = time;
        this.sort = sort;
        this.problemPictureId = problemPictureId;
    }


    public String getTime() {
        return time;
    }

    public int getProblemPictureId() {
        return problemPictureId;
    }

    public String getSort() {
        return sort;
    }


    public String getLocation() {
        return location;
    }
}
