package librarynet.db;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MembersDAO {

    public void addMember(String name,String email){

        String sql="INSERT INTO members(name,email) VALUES(?,?)";

        try{

            Connection con=DatabaseConnection.getConnection();

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,name);
            ps.setString(2,email);

            ps.executeUpdate();

            System.out.println("Member Added Successfully!");

            ps.close();
            con.close();

        }catch(Exception e){
            e.printStackTrace();
        }

    }

}