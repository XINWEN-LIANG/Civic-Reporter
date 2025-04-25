package com.example.groupproject_25s1.softwareconstruction.ui.fragments;



public class ProblemProgress {

    public String sort;
    public int problemPictureId;
    public ProblemProgress(String sort, int problemPictureId){

        this.sort = sort;
        this.problemPictureId = problemPictureId;
    }

    public int getProblemPictureId() {
        return problemPictureId;
    }

    public String getSort() {
        return sort;
    }


}
