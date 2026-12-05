import java.sql.*;

 class OfficerDAO{


    public void startWork(int id)throws Exception{


        Connection con=DBConnection.connect();


        String sql=
                "UPDATE complaints SET officer_status=? WHERE complaint_id=?";


        PreparedStatement ps=
                con.prepareStatement(sql);


        ps.setString(1,"In Progress");

        ps.setInt(2,id);


        ps.executeUpdate();


        System.out.println("Work Started");


        con.close();

    }
     public void updateStatus(int id,String status)throws Exception{


         Connection con=
                 DBConnection.connect();



         String sql=
                 "UPDATE complaints SET officer_status=? WHERE complaint_id=?";



         PreparedStatement ps=
                 con.prepareStatement(sql);



         ps.setString(1,status);

         ps.setInt(2,id);



         ps.executeUpdate();



         System.out.println(
                 "Officer Status Updated"
         );



         con.close();


     }




    public void completeWork(int id)throws Exception{


        Connection con=DBConnection.connect();


        String sql=
                "UPDATE complaints SET officer_status=? WHERE complaint_id=?";


        PreparedStatement ps=
                con.prepareStatement(sql);


        ps.setString(1,"Work Completed");

        ps.setInt(2,id);


        ps.executeUpdate();


        System.out.println(
                "Work Completed. Waiting for Citizen Verification"
        );


        con.close();

    }


}