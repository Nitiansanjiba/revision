package OOPS;

public class oop1 {
    public static void main(String[] args){
        Student sanu= new Student(34,"maharaj",746.4f);

//        sanu.roll=12;
//        sanu.name="sanu";
//        sanu.marks=44.5f;
        System.out.println(sanu.name);
        System.out.println(sanu.roll);
        System.out.println(sanu.marks);
//// int  ,float ,String  these are  the primatives  you have to memories it
        // Student() is construct  .construct helps  when the object is creat
        // sanu.roll=12;
        //        sanu.name="sanu";
        //        sanu.marks=44.5f;

        // allocate the above things.
        sanu.greeting();
    }
}


    class Student{
        String  name;
        int roll;
        float marks;
        void greeting(){
            System.out.println("my name is "+ this.name);
        }



        Student(){
            this.roll=12;
            this.name=" kumar sabar";
            this.marks=44.5f;

        }
        Student(int roll,String name,float marks){
            this.roll=roll;
            this.name=name;
            this.marks=marks;

        }
    }

