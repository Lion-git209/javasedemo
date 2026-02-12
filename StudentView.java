package com.atguigu.project;

import java.util.Scanner;

public class StudentView {
    /*
    后面会反复键盘录入,所以我们没必要new一次对象就用一次Scanner所以将Scanner对象放到成员位置
     */
    Scanner sc=new Scanner(System.in);

    /*
          数组,长度为50,代表班级最多能放50个人
          后面每个功能都需要使用数组,所以可以将数组放到成员位置
     */
    student[] students=new student[50];
    int count=0;//记录输入的个数

    /*
    定义一个新数组,一会删除元素之后需要将删除后剩下的元素复制到新数组之中
    因为数组定长,不能直接在原来的数组基础上随意改变长度
    由于一次删除一个,所以新数组长度为老数组长度-1
    后面可能会反复使用新数组,所以定义到成员位置
     */
    student[] newstudents=new student[students.length-1];
    /*
    start方法用于展示我们的页面以及调用对应的功能
    */
    public void start(){
        while(true) {
            System.out.println("---------学生管理系统---------");
            System.out.println("1 添加学生");
            System.out.println("2 修改学生");
            System.out.println("3 删除学生");
            System.out.println("4 查看学生");
            System.out.println("5 退出系统");
            System.out.println("请选择(1-5)");

            int num=sc.nextInt();
            System.out.println("-----------------------------");
            switch(num)
            {
                case 1:
                    addStudent();
                    break;
                case 2:
                    updateStudent();
                    break;
                case 3:
                    deleteStudent();
                    break;
                case 4:
                    findAllStudent();
                    break;
                case 5:
                    System.out.println("是否退出?按0退出/按9取消");
                    int key=sc.nextInt();
                    if(key==0)
                    {
                        System.out.println("再见,欢迎再来");
                        return;//结束方法
                    }else if(key==9)
                    {
                        break;
                    }
            }

        }
    }

    private void findAllStudent() {
        System.out.println("学号"+" "+"姓名"+" "+"年龄"+" "+"性别");
        //如果count为0(证明没有添加过),证明没有学生

        /*
        排序是为了防止:删除完之后再重新添加之前删除的序号对应的学生而发生乱序情况
         */
        for(int j=0;j<count-1;j++)
        {
            for(int i=0;i<count-1-j;i++)
            {
                if(students[i].getId()>students[i+1].getId())
                {
                    student temp=students[i];
                    students[i]=students[i+1];
                    students[i+1]=temp;
                }
            }
        }
        if(count==0)
        {
            System.out.println("对不起,现在班级没有学生,待开班......");
        }
        else {
            for (int i = 0; i < count; i++) {
                System.out.println(students[i].getId()+"\t"+students[i].getName()+"\t"+students[i].getAge()+"\t"+students[i].getSex());
            }
        }
    }

    private void deleteStudent() {
        System.out.println("删除功能");
        //1.输入要删除的学生学号
        System.out.println("请您输入要删除的学生学号:");
        int id=sc.nextInt();
        //2.根据id查询学生对应的索引位置
        int removeIndex=ArrayUtils.findIndexById(students,id,count);
        //复制被删除元素前面的一部分
        System.arraycopy(students,0,newstudents,0,removeIndex);
        //再复制被删除元素后开那一部分
        System.arraycopy(students,removeIndex+1,newstudents,removeIndex,students.length-removeIndex-1);

        //将新数组的地址值给老数组
        students=newstudents;
        //删除完之后count--;
        count--;
        System.out.println("删除成功!!!");
    }

    private void updateStudent() {
        System.out.println("修改功能");
        //1.录入要修改的学生学号
        System.out.println("请输入要修改的学生学号");
        int id=sc.nextInt();
        /*
        2.注意:修改完之后不能直接将id当成索引去存储新的
         */
        int updateIndex=ArrayUtils.findIndexById(students,id,count);
        System.out.println("请您输入学生姓名");
        String name=sc.next();
        System.out.println("请您输入学生年龄");
        int age=sc.nextInt();
        System.out.println("请您输入学生性别");
        String sex=sc.next();
        student student2=new student(id,name,age,sex);
        students[updateIndex]=student2;
    }

    private void addStudent() {
        //1.键盘录入学生信息
        System.out.println("添加功能");
        System.out.println("请您输入学生学号");
        int id=sc.nextInt();
        System.out.println("请您输入学生姓名");
        String name=sc.next();
        System.out.println("请您输入学生年龄");
        int age=sc.nextInt();
        System.out.println("请您输入学生性别");
        String sex=sc.next();
        //2.将学生信息封装到student对象里
        student student1=new student(id,name,age,sex);
        //将封装好的student1对象放到students数组中
        students[count++]=student1;
        System.out.println("添加成功!!!");
    }
}
