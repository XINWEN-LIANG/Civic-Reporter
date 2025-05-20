//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.logic;

import com.google.firebase.firestore.DocumentSnapshot;

import java.util.List;

public class AVLTree {

    public DocumentSnapshot data;

    public AVLTree leftNode;

    public AVLTree rightNode;


//Here we refer to some design thoughts and a few code of AVLTree in the lab04. But the content are very different.
//We design its DocumentSnapshot attribute and design our own method to compare the value of the node. Here are two methods
// isLarger() and isLarger2() for us to compare the "Time" record in every DocumentSnapshot.
//And we use it to design the way of inserting and rotating and finding, which can improve the efficient of searching.


    public AVLTree(DocumentSnapshot data, AVLTree leftNode, AVLTree rightNode){
        this.data = data;
        this.leftNode = leftNode;
        this.rightNode = rightNode;
    }

    public AVLTree(){
        this.data = null;
        this.leftNode = null;
        this.rightNode = null;
    }


    public AVLTree(DocumentSnapshot data){
        this.data = data;
        this.leftNode = new AVLTree();
        this.rightNode = new AVLTree();
    }

    public void setData(DocumentSnapshot data) {
        this.data = data;
    }

    public void setLeftNode(AVLTree leftNode) {
        this.leftNode = leftNode;
    }

    public void setRightNode(AVLTree rightNode) {
        this.rightNode = rightNode;
    }








    public DocumentSnapshot getData() {
        return data;
    }

    public void insert(DocumentSnapshot element) {

        if (element == null)
            throw new IllegalArgumentException("Input cannot be null");


        if (this.data == null){
            this.data = element;
            this.leftNode = new AVLTree();
            this.rightNode = new AVLTree();
        }else {

            if (this.isLarger(element)) {
                this.leftNode.insert(element);
            }
            if (!this.isLarger(element)){
                this.rightNode.insert(element);
            }

        }
            if (this.getBalanceFactor() > 1 && this.leftNode.getBalanceFactor() >= 0) {
                //left-left
                this.rightRotate();
            }
            else if (this.getBalanceFactor() > 1 && this.leftNode.getBalanceFactor() < 0) {
                //left-right
               this.leftNode.leftRotate();
               this.rightRotate();
            }

            else if (this.getBalanceFactor() < -1 && this.rightNode.getBalanceFactor() > 0) {
                //right-left
                this.rightNode.rightRotate();
                this.leftRotate();
            }

            else if (this.getBalanceFactor() < -1) {
                //right-right
               this.leftRotate();
            }

    }


    public void leftRotate() {

        AVLTree newParent = this.rightNode;
        AVLTree newRightOfCurrent = newParent.leftNode;
        if (newParent != null) {
           DocumentSnapshot saved = this.data;
           AVLTree savedLeftTree = this.leftNode;
            this.data = rightNode.data;
            this.rightNode = rightNode.rightNode;
            this.leftNode = new AVLTree(saved, savedLeftTree, newRightOfCurrent);
        }
    }

    public void rightRotate() {

        AVLTree newParent = this.leftNode;
        AVLTree newLeftCurrent = newParent.rightNode;
        if (newParent != null) {
            DocumentSnapshot saved = this.data;
            AVLTree savedRightTree = this.rightNode;
            this.data = leftNode.data;
            this.leftNode = leftNode.leftNode;
            this.rightNode = new AVLTree(saved, newLeftCurrent, savedRightTree);
        }
    }



    public int getBalanceFactor() {
        int leftNodeHeight = (leftNode  == null ? 0 : leftNode.getHeight());
        int rightNodeHeight = (rightNode == null ? 0 : rightNode.getHeight());
        return leftNodeHeight - rightNodeHeight;
    }

    public int getHeight() {
        if (data == null) {
            return 0;
        }
        int leftNodeHeight = (leftNode  == null ? 0 : leftNode.getHeight());
        int rightNodeHeight = (rightNode == null ? 0 : rightNode.getHeight());
        return Math.max(leftNodeHeight, rightNodeHeight) + 1;
    }



    public void find(String time, String problem,List<DocumentSnapshot> searchResult) {
        try {
            if (time == null || problem == null) {
                throw new IllegalArgumentException("Input cannot be null");
            }

            if (this.data == null){}
            else if (this.data.getString("Time").substring(0,10).equals(time)) {
                if (this.data.getString("Problem").toLowerCase().equals(problem)) {
                    searchResult.add(this.data);
                }
                leftNode.find(time,problem,searchResult);
                rightNode.find(time,problem,searchResult);
            } else if (this.isLarger2(time)){
                leftNode.find(time,problem,searchResult);
            }else {
                rightNode.find(time,problem,searchResult);
            }

        }catch (IllegalArgumentException prblem2){

        }

    }


    public boolean isLarger2(String time){

        DocumentSnapshot thisTreeData = this.getData();

        String timeOfTreeData = thisTreeData.getString("Time");

        String compareOfTree1 = timeOfTreeData.substring(6, 7) + timeOfTreeData.substring(8, 10);

        String compareOfInsert2 = time.substring(6,7) + time.substring(8,10);


        int dataOfTree = Integer.parseInt(compareOfTree1);

        int dataOfInsert = Integer.parseInt(compareOfInsert2);

        return dataOfTree > dataOfInsert;

    }




    public boolean isLarger(DocumentSnapshot documentSnapshot){

        DocumentSnapshot thisTreeData = this.getData();

        String timeOfTreeData = thisTreeData.getString("Time");
        String timeToInsert = documentSnapshot.getString("Time");

        String compareOfTree1 = timeOfTreeData.substring(6, 7) + timeOfTreeData.substring(8, 10) +
                timeOfTreeData.substring(11, 13) + timeOfTreeData.substring(14, 16) + timeOfTreeData.substring(17, 19);

        String compareOfInsert2 = timeToInsert.substring(6,7) + timeToInsert.substring(8,10) +
                timeToInsert.substring(11,13) + timeToInsert.substring(14,16) +timeToInsert.substring(17,19);

        int dataOfTree = Integer.parseInt(compareOfTree1);

        int dataOfInsert = Integer.parseInt(compareOfInsert2);

        return dataOfTree > dataOfInsert;

    }






}
