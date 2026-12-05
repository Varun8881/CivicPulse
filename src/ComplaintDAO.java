import java.sql.*;
import java.time.LocalDate;

public class ComplaintDAO{


    public int createComplaint(Complaint c)throws Exception{

        Connection con=DBConnection.connect();


        String sql=
                "INSERT INTO complaints(citizen_id,complaint_type,description,location,priority,officer_status,citizen_status,created_date) VALUES(?,?,?,?,?,?,?,?)";


        PreparedStatement ps=
                con.prepareStatement(
                        sql,
                        Statement.RETURN_GENERATED_KEYS
                );


        ps.setInt(1,c.citizenId);

        ps.setString(2,c.type);

        ps.setString(3,c.description);

        ps.setString(4,c.location);

        ps.setString(5,c.priority);


        ps.setString(6,"Pending");

        ps.setString(7,"Pending");


        ps.setDate(
                8,
                Date.valueOf(LocalDate.now())
        );


        ps.executeUpdate();



        ResultSet rs=
                ps.getGeneratedKeys();


        int complaintId=0;


        if(rs.next()){

            complaintId=rs.getInt(1);

        }


        con.close();


        return complaintId;

    }



    public void trackComplaint(int id)throws Exception{


        Connection con=DBConnection.connect();


        String sql=
                "SELECT * FROM complaints WHERE complaint_id=?";


        PreparedStatement ps=
                con.prepareStatement(sql);


        ps.setInt(1,id);


        ResultSet rs=
                ps.executeQuery();


        while(rs.next()){


            System.out.println("\nComplaint ID: "
                    +rs.getInt("complaint_id"));


            System.out.println("Type: "
                    +rs.getString("complaint_type"));


            System.out.println("Location: "
                    +rs.getString("location"));


            System.out.println("Officer Status: "
                    +rs.getString("officer_status"));


            System.out.println("Citizen Status: "
                    +rs.getString("citizen_status"));


        }


        con.close();

    }




    public void verifyComplaint(int id,String status)throws Exception{


        Connection con=DBConnection.connect();


        String sql=
                "UPDATE complaints SET citizen_status=? WHERE complaint_id=?";


        PreparedStatement ps=
                con.prepareStatement(sql);


        ps.setString(1,status);

        ps.setInt(2,id);


        ps.executeUpdate();


        System.out.println("Complaint Updated");


        con.close();

    }


}