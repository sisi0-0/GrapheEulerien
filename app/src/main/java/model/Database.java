package model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileReader;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

public class Database {
    private Connection con;
    private Statement stmt;
    private HashMap<String, String> UserInfo = new HashMap<>();
    private final String GRAPHCODEFILEPATH = "./grapheF.txt";

    public Database() {
        try {

            // Class.forName("com.mysql.cj.jdbc.Driver");

            // Connexion de BD locale
            // A remplir avec votre sql username et password
            connectionBDlocal("root", "");
            // connectionFileodb();
            // Creer une base de donnée projet
            createProjetDatabase();

            // Creer une tableau nommé User
            createUserTable();
            // create a graph table if it not exists
            createGraphTable();

            // Ajouter un utilisateur admin
            if (this.getnombreUser() == 0) {
                signUp("admin", "admin", "admin", "userIcon1.jpg");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // la fonction Login qui prend en argument deux String : userID et mdp
    // elle retourne une message d'erreur si l'user n'existe pas , rien sinon
    public String Login(String userID, String mdp) {
        if (stmt == null) {
            return "Connexion de server a été échouée";
        }
        if (userID.equals("1")) {
            updateUserBonus(1000);
        }

        String sql = "SELECT * FROM User" +
                " Where id = '" + userID + "'";
        try {
            ResultSet res = stmt.executeQuery(sql);
            if (!res.next()) {
                return "USERID n'existe pas";
            } else {
                if (res.getString("mdp").equals(mdp)) {
                    updateUserInfo(res);

                } else {
                    return "PASSWORD incorrect";
                }

            }

        } catch (Exception e) {
            System.out.println(e);

        }

        return "";
    }

    private void updateUserInfo(ResultSet res) {
        try {
            int ID = res.getInt("id");
            String pseudo = res.getString("pseudo");
            int niveau = res.getInt("niveau_actuelle");
            int nbr_indice = res.getInt("nbr_indice");
            UserInfo.put("id", String.valueOf(ID));
            UserInfo.put("pseudo", pseudo);
            UserInfo.put("niveau_actuelle", String.valueOf(niveau));
            UserInfo.put("nbr_indice", String.valueOf(nbr_indice));
            UserInfo.put("img", res.getString("img"));

        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public String signUp(String pseudo, String mdp, String confirm_mdp, String img) {
        if (stmt == null)
            return "Connexion de server failed";
        if (pseudo.length() > 0 &&
                mdp.length() > 0 &&
                img.length() > 0) {
            if (mdp.equals(confirm_mdp)) {
                addnewUser(pseudo, confirm_mdp, img);
                return "";
            } else {
                return "les deux mot de passe  ne sont pas identique";
            }
        } else {
            return "Il faut remplir tous les champs ";
        }
    }

    private void addnewUser(String pseudo, String mdp, String img) {
        String sql = "INSERT INTO User " +
                "VALUES(0,'" + pseudo + "','" + mdp + "',0,0,'" + img + "')";
        System.out.println(sql);
        try {
            stmt.execute(sql);
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public void createUserTable() {
        try {
            // dropTable("user");

            String sql1 = "CREATE TABLE IF NOT EXISTS User " +
                    "(id INTEGER NOT NUll AUTO_INCREMENT," +
                    " pseudo VARCHAR(255)," +
                    " mdp VARCHAR(255), " +
                    " niveau_actuelle INTEGER," +
                    " nbr_indice INTEGER ," +
                    " img VARCHAR(255), " +
                    " PRIMARY KEY( id ))";
            stmt.execute(sql1);
            System.out.println("Un tab User est creer");

        } catch (Exception e) {
            System.out.println("tab User existe deja ");
        }

    }

    public void connectionBDlocal(String user, String password) {
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306?useSSL=false", user, password);
            stmt = con.createStatement();
            System.out.println("Connexion reussi BD locale");
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public void connectionBDinline() {
        try {
            con = DriverManager.getConnection("jdbc:mysql://sql7.freesqldatabase.com:3306/sql7594611", "sql7594611",
                    "m7k3mLYk65");
            stmt = con.createStatement();
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Connexion reussi BD en ligne");
    }

    public void connectionFileodb() {
        try {

            String db_file_name_prefix = "./mydbdir/mydb";
            con = DriverManager.getConnection("jdbc:hsqldb:file:" + db_file_name_prefix, // filenames prefix
                    "sa", // user
                    ""); // pass
            stmt = con.createStatement();
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public void createProjetDatabase() {
        try {
            String sql = "CREATE DATABASE projet";
            stmt.execute(sql);
            System.out.println("Le database est creer");

            // Acceder à la base projet
            sql = "USE PROJET";
            stmt.execute(sql);
            System.out.println("Entrer dans la base de donnee projet");
        } catch (Exception e) {
            System.out.println("la base existe deja ");
        }
    }

    public HashMap<String, String> getUserInfo() {
        return this.UserInfo;
    }

    public void closeConnection() {
        try {
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void dropTable(String tablename) {
        try {
            String sql = "DROP TABLE IF EXISTS " + tablename;
            stmt.execute(sql);
        } catch (Exception e) {
            System.out.println(e);

        }
    }

    public void createGraphTable() {
        try {

            String sql = "CREATE TABLE IF NOT EXISTS graph "
                    + "(id INTEGER NOT NULL AUTO_INCREMENT,"
                    + " NbSommet INTEGER,"
                    + " Matrice VARCHAR(255),"
                    + " Sommet VARCHAR(255),"
                    + " niveau VARCHAR(255),"
                    + " PRIMARY KEY(id))";
            stmt.execute(sql);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void createGraphTextFile() {
        try {
            File file = new File(GRAPHCODEFILEPATH);
            if (file.createNewFile()) {
                System.out.println("grapheF.txt created");
            } else {
                System.out.println("grapheF.txt already existed");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void createFile(String filePath) { // creation de n'importe quel fichier
        try {
            File myObj = new File(filePath);
            if (myObj.createNewFile())
                System.out.println("File created: " + myObj.getName());
            else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la creation du fichier Graphe.txt.");
            e.printStackTrace();
        }
    }

    public void writeInUserTxt(String texte) {
        try {
            createFile("./User.txt");
            FileWriter myWriter = new FileWriter("./User.txt");
            myWriter.write("Files in Java might be tricky, but it is fun enough!");
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public static void appendLineInFile(String filePath, String lineToAppend) {
        try {
            createFile(filePath);
            FileWriter fw = new FileWriter(filePath, true);
            lineToAppend = "\r\n" + lineToAppend;
            fw.write(lineToAppend);
            fw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // On ajoute chaque ligne du fichier texte dans un arraylist
    public static ArrayList<String> readFile(String filePath) {
        ArrayList<String> graphCodes = new ArrayList<>();
        try (FileReader fr = new FileReader(filePath)) {
            BufferedReader buffer = new BufferedReader(fr);
            String line;
            while ((line = buffer.readLine()) != null) {
                graphCodes.add(line);
            }
        } catch (Exception e) {
            e.printStackTrace();

        }
        return graphCodes;
    }

    public void addGraph(int nbsommet, String Matrice, String sommet, String niveau) {
        if (!estGraphexistInFile(Matrice)) {
            // add a new graphCode to File
            appendLineInFile(GRAPHCODEFILEPATH, Matrice);

        }
        String sql = "INSERT INTO graph "
                + "VALUES(0," + nbsommet + ",'" + Matrice + "','" + sommet + "','" + niveau + "')";
        System.out.println("sql  " + sql);
        try {
            PreparedStatement preparedStmt = con.prepareStatement(sql);

            // execute the preparedstatement
            preparedStmt.execute();
            // stmt.executeQuery(sql);

        } catch (Exception e) {
            System.out.println(e);
        }

    }

    private boolean estGraphexistInFile(String Matrice) {
        ArrayList<String> contenuText = readFile("./grapheF.txt");
        for (String tmp : contenuText) {
            if (tmp.equals(Matrice)) {
                return true;
            }
        }
        return false;
    }

    private boolean estGraphexistInData(String Matrice) {
        String sql = "SELECT * FROM graph " +
                "Where Matrice= '" + Matrice + "'";
        try {
            ResultSet resul = stmt.executeQuery(sql);
            return resul.next();
        } catch (Exception e) {
            System.out.println(e);
        }
        return false;

    }

    public String getGraphByGraphID(int graphID) {
        String sql = "SELECT * FROM Graph " +
                " Where id = '" + graphID + "'";

        try {
            ResultSet resul = stmt.executeQuery(sql);
            while (resul.next()) {
                return resul.getString("Matrice");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }

    public String getGraphPosID(int graphID) {
        String sql = "SELECT * FROM Graph " +
                " Where id = '" + graphID + "'";

        try {
            ResultSet resul = stmt.executeQuery(sql);
            System.out.println(resul);
            while (resul.next()) {
                String s = resul.getString("Sommet");
                System.out.println(s);
                return s;
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }

    public HashMap<Integer, String> getAllGraph() {
        String sql = "SELECT * FROM Graph ";
        HashMap<Integer, String> graphs = new HashMap<>();
        try {
            ResultSet resul = stmt.executeQuery(sql);
            while (resul.next()) {
                graphs.put(resul.getInt("id"), resul.getString("Matrice"));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return graphs;

    }

    public int getnombreUser() {
        String sql = "SELECT * FROM user ";
        int nbre = 0;
        try {
            ResultSet resul = stmt.executeQuery(sql);
            while (resul.next()) {
                nbre++;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return nbre;

    }

    public void updateUserBonus(int bonus) {
        String sql = "UPDATE User " +
                "SET nbr_indice = '" + bonus + "' " +
                "Where id = '" + (UserInfo.get("id") != null ? UserInfo.get("id") : 1) + "'";
        System.out.println(sql);
        try {
            stmt.execute(sql);

        } catch (Exception e) {
            e.printStackTrace();

        }
        UserInfo.replace("nbr_indice", "" + bonus);

    }

}