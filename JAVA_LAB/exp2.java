class Student{
   String name;
   int id;
   String branch;
   Student(String n,int i,String b){
       name=n;
       id=i;
       branch=b;
   }
   void display(){
       System.out.println("student name:"+name);
       System.out.println("student id="+id);
       System.out.println("student branch="+branch);
       System.out.println("----------------------");
   }
   public static void main(String[] args){
       Student s1=new Student("Manasa",58,"CSD");
       Student s2=new Student("Anusha",15,"CSE");
       Student s3=new Student("Akshaya",57,"CSD");
       s1.display();
       s2.display();
       s3.display();
   }
}