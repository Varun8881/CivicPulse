import java.sql.*;

public class CitizenDAO{

    public int registerCitizen(Citizen c)throws Exception{

        Connection con=DBConnection.connect();

        String sql=
                "INSERT INTO citizens(name,phone,email) VALUES(?,?,?)";

        PreparedStatement ps=
                con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);


        ps.setString(1,c.getName());
        ps.setString(2,c.getPhone());
        ps.setString(3,c.getEmail());


        ps.executeUpdate();


        ResultSet rs=
                ps.getGeneratedKeys();


        int id=0;


        if(rs.next()){

            id=rs.getInt(1);

        }


        con.close();


        return id;

    }

}