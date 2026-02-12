package com.atguigu.project;

public class ArrayUtils {
    private ArrayUtils(){

    }

    public static int findIndexById(student[] students,int id,int count){
        for (int i = 0; i <count; i++) {
            if(id==students[i].getId()){
                return i;
            }
        }
        return -1;
    }
}
