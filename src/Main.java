import java.util.Scanner;

public class Main{

    public static void main(String[] args)throws Exception{


        Scanner sc=new Scanner(System.in);


        CitizenDAO citizenDAO=new CitizenDAO();
        ComplaintDAO complaintDAO=new ComplaintDAO();
        OfficerDAO officerDAO=new OfficerDAO();
        AdminDAO adminDAO=new AdminDAO();



        while(true){


            System.out.println("\n===== CITIZENVOICE =====");
            System.out.println("1.Admin");
            System.out.println("2.Citizen");
            System.out.println("3.Exit");


            System.out.print("Enter choice: ");

            int role=sc.nextInt();



            switch(role){
                case 1:{


                    System.out.print("Enter Admin Password: ");

                    int pass=sc.nextInt();



                    if(pass!=2004){

                        System.out.println("Wrong Password");

                        break;

                    }



                    while(true){


                        System.out.println("\n===== ADMIN MENU =====");

                        System.out.println("1.Update Officer Status");
                        System.out.println("2.View Reports");
                        System.out.println("3.Logout");


                        System.out.print("Choice: ");

                        int a=sc.nextInt();



                        if(a==1){


                            System.out.print("Enter Complaint ID: ");

                            int id=sc.nextInt();



                            System.out.println("1.In Progress");

                            System.out.println("2.Work Completed");


                            System.out.print("Select Status: ");

                            int s=sc.nextInt();



                            if(s==1){

                                officerDAO.updateStatus(
                                        id,
                                        "In Progress"
                                );

                            }


                            else if(s==2){


                                officerDAO.updateStatus(
                                        id,
                                        "Work Completed"
                                );

                            }


                            else{

                                System.out.println("Invalid Status");

                            }


                        }




                        else if(a==2){


                            adminDAO.showReports();


                        }




                        else if(a==3){


                            break;


                        }



                        else{


                            System.out.println("Invalid Choice");


                        }


                    }



                    break;

                }





                case 2:{



                    System.out.println("\n===== CITIZEN =====");

                    System.out.println("1.Register Citizen");
                    System.out.println("2.Continue as Citizen");


                    System.out.print("Choice: ");

                    int cchoice=sc.nextInt();



                    int citizenId;



                    if(cchoice==1){


                        sc.nextLine();


                        System.out.print("Name: ");
                        String name=sc.nextLine();

                        while(name.trim().isEmpty()){

                            System.out.println("Name cannot be empty");
                            System.out.print("Enter Name: ");

                            name=sc.nextLine();

                        }



                        System.out.print("Phone: ");
                        String phone=sc.nextLine();


                        while(!phone.matches("[0-9]{10}")){

                            System.out.println("Invalid Phone Number");
                            System.out.println("Phone must contain exactly 10 digits");

                            System.out.print("Enter Phone: ");

                            phone=sc.nextLine();

                        }




                        System.out.print("Email: ");
                        String email=sc.nextLine();



                        while(!email.matches("[a-zA-Z0-9._%+-]+@gmail\\.com")){


                            System.out.println("Invalid Email");
                            System.out.println("Email must end with @gmail.com");


                            System.out.print("Enter Email: ");

                            email=sc.nextLine();

                        }

                        Citizen c=
                                new Citizen(
                                        name,
                                        phone,
                                        email
                                );



                        citizenId=
                                citizenDAO.registerCitizen(c);



                        System.out.println(
                                "Registration Successful"
                        );


                        System.out.println(
                                "Your Citizen ID: "+citizenId
                        );



                    }



                    else{


                        System.out.print("Enter Citizen ID: ");

                        citizenId=sc.nextInt();


                    }



                    while(true){


                        System.out.println("\n===== CITIZEN MENU =====");

                        System.out.println("1.Raise Complaint");
                        System.out.println("2.Track Complaint");
                        System.out.println("3.Update Work Status");
                        System.out.println("4.Logout");


                        System.out.print("Choice: ");

                        int ch=sc.nextInt();



                        switch(ch){



                            case 1:{


                                sc.nextLine();


                                System.out.println("\nComplaint Types");

                                System.out.println("1.Pothole");

                                System.out.println("2.Water Supply");

                                System.out.println("3.Streetlight");

                                System.out.println("4.Garbage Collection");

                                System.out.println("5.Road Damage");



                                System.out.print("Select: ");

                                int typeChoice=sc.nextInt();


                                sc.nextLine();



                                String type="";



                                switch(typeChoice){

                                    case 1:
                                        type="Pothole";
                                        break;


                                    case 2:
                                        type="Water Supply";
                                        break;

                                    case 3:
                                        type="Streetlight";
                                        break;


                                    case 4:
                                        type="Garbage Collection";
                                        break;


                                    case 5:
                                        type="Road Damage";
                                        break;


                                    default:
                                        type="Other";

                                }




                                System.out.print("Description: ");

                                String desc=sc.nextLine();



                                System.out.print("Location: ");

                                String loc=sc.nextLine();



                                System.out.print("Priority: ");

                                String pri=sc.nextLine();




                                Complaint cp=
                                        new Complaint(
                                                citizenId,
                                                type,
                                                desc,
                                                loc,
                                                pri
                                        );



                                int complaintId=
                                        complaintDAO.createComplaint(cp);



                                System.out.println(
                                        "Complaint Registered Successfully"
                                );



                                System.out.println(
                                        "Complaint ID: "+complaintId
                                );



                                break;

                            }





                            case 2:{


                                System.out.print(
                                        "Enter Complaint ID: "
                                );



                                int id=sc.nextInt();



                                complaintDAO.trackComplaint(id);



                                break;


                            }





                            case 3:{


                                System.out.print(
                                        "Enter Complaint ID: "
                                );



                                int id=sc.nextInt();



                                System.out.println("1.Resolved");

                                System.out.println("2.Reopened");


                                System.out.print("Choice: ");


                                int s=sc.nextInt();



                                String status;



                                if(s==1){

                                    status="Resolved";

                                }

                                else{

                                    status="Reopened";

                                }



                                complaintDAO.verifyComplaint(
                                        id,
                                        status
                                );



                                break;

                            }




                            case 4:{


                                System.out.println(
                                        "Citizen Logout"
                                );


                                break;


                            }




                            default:

                                System.out.println(
                                        "Invalid Choice"
                                );


                        }



                        if(ch==4){

                            break;

                        }


                    }



                    break;

                }





                case 3:


                    System.out.println("Thank you");

                    System.exit(0);



                default:

                    System.out.println("Invalid Choice");


            }



        }


    }
}