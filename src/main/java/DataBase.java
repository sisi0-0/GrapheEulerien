package main.java;
import java.io.File;
import java.sql.*;
public class DataBase {
    private Connection con;
    private Statement stmt;
    public DataBase() {
        try {
           // File file=new File(".");
            //System.out.println(file.getAbsoluteFile());
            //Class.forName("com.mysql.cj.jdbc.Driver");

            // Connexion de BD en ligne
            con=DriverManager.getConnection("jdbc:mysql://sql7.freesqldatabase.com:3306/sql7593932","sql7593932","8JI7u9s5G6");
            stmt=con.createStatement();
            System.out.println("Connexion reussi");


            // supprimer le tableau s'il existe
            String sql="DROP TABLE IF EXISTS User";
            stmt.execute(sql);

            //Creer une tableau nommé User
            sql="CREATE TABLE IF NOT EXISTS User " +
                    "(id INTEGER NOT NUll AUTO_INCREMENT,"+
                    " pseudo VARCHAR(255),"+
                    " mdp VARCHAR(255), "+
                    " niveau_actuelle INTEGER,"+
                    " PRIMARY KEY( id ))";
            stmt.execute(sql);

            System.out.println("Un tab User est creer");
            //Test
            sql="INSERT INTO User "+
                    "VALUES(0,'Test','Test',1)";
            stmt.execute(sql);


        }catch(Exception e) {
            System.out.println(e);
        }
    }


    // la fonction Login qui prend en argument deux String : userID et mdp
    // elle vérifie dans la base de données si l'utilisateur existe.
    public void Login(String userID,String mdp) {
        if(existUser(userID,mdp)) {
            System.out.println("Connection succed");
        }else {
            System.out.println("Connection failed");
        }
    }


    //fonction auxilliaire de Login
    private boolean existUser(String userID,String mdp) {

        String sql="SELECT * FROM User"+
                " Where id = '"+userID+"' AND mdp = '"+mdp+"'";
        try {
            ResultSet res=stmt.executeQuery(sql);

            while(res.next()) {
                int ID=res.getInt("id");
                String pseudo=res.getString("pseudo");
                int niveau=res.getInt("niveau_actuelle");
                System.out.println("ID : "+ID);
                System.out.println("Pseudo : "+pseudo);
                System.out.println("Niveau Actuelle : "+niveau);
                return true;

            }
        }catch(Exception e) {
            System.out.println(e);
        }
        return false;

    }





    public void incription(String pseudo,String mdp) {
        ajouterUser(pseudo,mdp);
    }


    private void ajouterUser(String pseudo,String mdp) {
        String sql="INSERT INTO User "+
                "VALUES(0,'"+pseudo+"','"+mdp+"',0)";
        System.out.println(sql);
        try {
            stmt.execute(sql);
        }catch(Exception e) {
            System.out.println(e);
        }


    }




    public static void main(String []args) {
        File file=new File(".");
        System.out.println(file.getAbsoluteFile());
        DataBase bd=new DataBase();
        //Test ajouter un
        bd.ajouterUser("Test2", "Test2");
        //test pour la fonction login
        bd.Login("1","Test");


    }
}
