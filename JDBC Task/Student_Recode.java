
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


class Student {
    String name;
    int age;  
    String email;
    int marks;  
    int id;
    static int cont=1;
    public Student(String name, int age, String email, int marks) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.marks = marks;
        this.id = cont++;
       
    }  


   public void AddStudent(Map<Integer,Student> studentMap, Student student){

    studentMap.put(student.id, student);
   
    System.out.println("Student Name " + student.name + " Added Successfully with ID: " + student.id);
   

   }


  public void ViewStudent(Map<Integer,Student> studentMap,Student student){ 
    
   ArrayList<Student> students = new ArrayList<>(studentMap.values());

   if (students.isEmpty()) {
      System.out.println("No Students Available to Display1.");
    }
     else
    {
    for (Student s : students) {
      System.out.println("ID: " + s.id + ", Name: " + s.name + ", Age: " + s.age + ", Email: " + s.email + ", Marks: " + s.marks);
    }
  }
  }



 public void DeleteStudent(Map<Integer,Student> studentMap, long deleteId){
   
    if (studentMap.containsKey((int) deleteId)) {
        studentMap.remove((int) deleteId);
        System.out.println("Student with ID " + deleteId + " Deleted Successfully.");
    } else {
        System.out.println("Student with ID " + deleteId + " Not Found.");
    }

  }

  public void UpdateStudent(Map<Integer,Student> studentMap, int updateId, Student student, String name, int age, String email, int marks){
    if (studentMap.containsKey(updateId)) {
      
        Student s = studentMap.get(updateId);
        s.name = name;
        s.age = age;
        s.email = email;
        s.marks = marks;
        
       
        System.out.println("Student with ID " + updateId + " Updated Successfully.");
    } else 
      {
        System.out.println("Student with ID " + updateId + " Not Found.");
    }
  
  }


  }
public class Student_Recode{
public static void main(String[] args) {
 
  Scanner scanner = new Scanner(System.in);
  //ArrayList<Student> students = new ArrayList<>();
  Map<Integer,Student> studentMap = new HashMap<>();
  //int id = 1;
  int id;
  String name = null;
  int age = 0;
  String email = null;
  int marks = 0;
  Student student=null;
  boolean condition = true;
  while (condition) {
    System.out.println("<===========================================>");
    System.out.println("1.Add Student");
    System.out.println("2.Delete Student");
    System.out.println("3.View Student");
    System.out.println("4.Update Student");
    System.out.println("5.Exit");
    System.out.println("<===========================================>");
    System.out.print("Enter your choice: ");
    if(scanner.hasNextInt())
    {
    int choice = scanner.nextInt();
    switch (choice) {
      case 1:
        

        System.out.println("<--- Add Student Selected --->");
         
         boolean validName = true;
         while(validName){
         System.out.print("Enter Student Name: ");
         name = scanner.next();

           if(name.matches("[a-zA-Z ]+"))
             {
               validName = false;

             }else {
               System.out.println("Invalid Name. Please Enter alphabets only.");
             }
            }
   


        boolean valiage=true;
        while(valiage)
        {
          System.out.print("Enter Student Age: "); 
          if(scanner.hasNextInt())
           {
             age = scanner.nextInt();
             scanner.nextLine();
             if(age>=5 &&  age<=100)
              {
                valiage=false;
              }
              else
              {
                System.out.println("Invalid Age ! Please Enter Valid Age Between(Min:5 To Max:100)");
              }
           }
           else 
           {
             System.out.println("Invalid input. Please Enter a Numeric value for age.");
             scanner.next(); 
           }
        }


       boolean validEmail = true;
       while (validEmail) 
        {
         System.out.print("Enter Student Email Example(abc@gmail.com): ");
         email = scanner.nextLine().trim();

         if (!email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$"))
           { 
           System.out.println("Invalid Email Format. Please Enter a Valid Email.");
           continue;
           }

            boolean emailExists = false;
           for(Student s :studentMap.values())
           {
              if(s.email.equalsIgnoreCase(email))
              { 
                emailExists = true;
                break;  
              }
            }

              if(emailExists)
              {
                 System.out.println("Email Already Exists! Please Enter a Different Email.");
              }
              else
              {
                validEmail = false;
              }
       }
       

       boolean validMarks = true;
       while (validMarks) {
         System.out.print("Enter Student Marks:");
       
         if (scanner.hasNextInt()) {
           marks = scanner.nextInt();

           if (marks >= 0 && marks <= 100) {
             validMarks = false;
           } else {
             System.out.println("Invalid Marks! Please Enter Marks Between (0-100).");
           }
         } else {
           System.out.println("Invalid input. Please Enter a Numeric value for marks.");
           scanner.next(); 
         }
        }


        student = new Student(name, age, email, marks);
        student.AddStudent(studentMap, student);
        //id++;
        break;


       
      case 2:

        System.out.println("<--- Delete Student Selected --->");
           
        boolean validIdInput = true;
        
        while (validIdInput) 
          {
              System.out.print("Enter Student ID to Delete: ");
                if (scanner.hasNextInt()) 
                  {
                    long deleteId = scanner.nextInt();
                    if (!studentMap.containsKey((int) deleteId)) 
                     {
                       System.out.println("Student with ID " + deleteId + " Not Found.");
                       validIdInput = false;
                     }
                    else
                    {
                   boolean suretime = true;
                   while(suretime)
                    {
                     System.out.print("Are you sure you want to delete the Student (yes/no):");
                     String sure = scanner.next();
                     if(sure.equalsIgnoreCase("yes"))
                      {
                       student.DeleteStudent(studentMap, deleteId);
                       suretime = false;
                       validIdInput = false;
                      }
                      else if(sure.equalsIgnoreCase("no"))
                        {
                         System.out.println("Deletion Cancelled.");
                         suretime = false;
                         validIdInput = false;
                        }
                      else
                        {
                          System.out.println("Invalid Input! Please Enter yes or no.");
                        }
                    }   
                  }          
                  } else {
                     System.out.println("Invalid input. Please Enter a Numeric value for ID.");
                   scanner.next(); 
                  }
         }

        break;

      case 3:
        System.out.println("<--- View Student Selected --->");
        if(studentMap.isEmpty()){
          System.out.println("No Students Available to Display.");
        }
        else{
        student.ViewStudent(studentMap,  student);
        }
        break;

      case 4:
        System.out.println("<--- Update Student Selected --->");
       
        
        boolean validUpdateIdInput = true;
       while(validUpdateIdInput){
        System.out.print("Enter Student ID to Update: ");
        if(scanner.hasNextInt()){
          int updateId = scanner.nextInt();
          
          if(!studentMap.containsKey(updateId)){
            System.out.println("Student with ID " + updateId + " Not Found.");
            validUpdateIdInput = false;
          }else{
          Student studentToUpdate = studentMap.get(updateId);
          boolean vaildinner = true;
          while(vaildinner){
            System.out.println("Select Field to Update:");
            System.out.println("1.Name: ");
            System.out.println("2.Age: ");
            System.out.println("3.Email: ");  
            System.out.println("4.Marks: ");
            System.out.println("5.Exit...");
            System.out.print("Enter your choice: ");
            if(!scanner.hasNextInt()){
              System.out.println("Invalid input. Please Enter Only Number(Between 1-5).");
              scanner.next(); 
              continue;
            }
            int updateChoice = scanner.nextInt();

            switch(updateChoice){
              case 1:
                boolean validNewName = true;
                while(validNewName)
                  {  
                   System.out.print("Enter New Name: ");
                   String newName = scanner.next();
                   if(newName.matches("[a-zA-Z ]+"))
                    {
                     name = newName;
                 // student.name = name;
                    studentToUpdate.name = name;
                    System.out.println("Name Updated Successfully!");
                    validNewName = false;
                    validUpdateIdInput = false;
                    }else{
                    System.out.println("Invalid Name. Please Enter alphabets only.");
                    }
                  }
                break;
              case 2:
                boolean validNewAge = true;
                while(validNewAge){
                System.out.print("Enter New Age: ");
                int newAge = scanner.nextInt();
                  if(newAge>=5 &&  newAge<=100)
                  {
                    age = newAge;
                    //student.age = age;
                    studentToUpdate.age = age;
                    System.out.println("Age Updated Successfully!");
                    validNewAge = false;
                    validUpdateIdInput = false;
                  }
                  else
                  {
                    System.out.println("Invalid Age ! Please Enter Valid Age Between(Min:5 To Max:100)");
                    
                  }
                }
                break;
              case 3:
                    scanner.nextLine();
                    boolean validNewEmail = true;
                    while (validNewEmail)
                      {
                       System.out.print("Enter Student New Email Example(abc@gmail.com): ");
                       String newEmail =scanner.nextLine().trim();
                       if(!newEmail.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$"))
                        { 
                         System.out.println("Invalid Email Format. Please Enter a Valid Email.");
                         continue;
                        } 
                      boolean emailExists = false;                 
                      for(Student s :studentMap.values())
                       {
                        if(s.id==updateId)
                         {
                          continue;
                         }else{
                          if(s.email.equalsIgnoreCase(newEmail))
                           { 
                            emailExists = true;
                            break;  
                           }
                          }
                      }
 
                    if(emailExists)
                      {                     
                        System.out.println("Email Already Exists! Please Enter a Different Email.");
                      }else{
                             email = newEmail;
                             System.out.println("Email Updated Successfully!");
                             //student.email = email;
                             studentToUpdate .email = email;
                             validNewEmail = false;
                             validUpdateIdInput = false;
                           }
                     }
                break;

              case 4:
                boolean validNewMarks = true;
                while (validNewMarks)
                   {  
                    System.out.print("Enter New Marks: ");
                    int newMarks = scanner.nextInt();
                    if(newMarks>=0 && newMarks<=100)
                     {
                      marks = newMarks;
                   // student.marks = marks;
                      studentToUpdate.marks = marks;
                      System.out.println("Marks Updated Successfully!");
                      validNewMarks = false;
                      validUpdateIdInput = false;
                     }else{
                     System.out.println("Invalid Marks! Please Enter Marks Between (0-100).");
                     }
                   }
              break;
              case 5:
                 vaildinner = false;
                 validUpdateIdInput = false;
                 break;
              default:
                 System.out.println("Invalid choice. Please select a valid option.");
            }
          }
        }
        }else{
          System.out.println("Invalid input. Please Enter a Numeric value for ID.");
          scanner.next(); 
        }
       }
        validUpdateIdInput = false;
        break;

      case 5:
        System.out.println("Exiting...");
        condition = false;
        break;
      default:
        System.out.println("Invalid choice.(Enter Number Between 1-5 Only!) Please try again.");
    }
  }else{
    System.out.println("Invalid input. Please Enter Only Number(Between 1-5).");
    scanner.next(); 
  }
  }
}
}
