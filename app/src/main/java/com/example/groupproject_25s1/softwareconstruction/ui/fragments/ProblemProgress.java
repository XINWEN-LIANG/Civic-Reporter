//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.fragments;



public class ProblemProgress {

    public String sort;
    public int problemPictureId;

    public int solvedProgress;
    public ProblemProgress(String sort, int problemPictureId){

        this.sort = sort;
        this.problemPictureId = problemPictureId;
    }


    public int getSolvedProgress() {
        return solvedProgress;
    }

    public void setSolvedProgress(int solvedProgress){
        this.solvedProgress = solvedProgress;
    }

    public int getProblemPictureId() {
        return problemPictureId;
    }

    public String getSort() {
        return sort;
    }


}
