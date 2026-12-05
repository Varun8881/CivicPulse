import java.sql.*;

public class AdminDAO{


    public void showReports()throws Exception{


        Connection con=DBConnection.connect();


        String sql=
                "SELECT complaint_type,COUNT(*) total FROM complaints GROUP BY complaint_type";


        Statement st=
                con.createStatement();


        ResultSet rs=
                st.executeQuery(sql);


        System.out.println("\n===== ADMIN REPORT =====");


        while(rs.next()){


            System.out.println(
                    rs.getString("complaint_type")
                            +" : "
                            +rs.getInt("total")
            );


        }


        con.close();


    }

}