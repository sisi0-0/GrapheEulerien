package model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

public class Database {
    private Connection con;
    private Statement stmt;
    private HashMap<String,String>UserInfo=new HashMap<>();
    private final String GRAPHCODEFILEPATH="./graph.txt";
   
    public Database() {
        try {
           
            //Class.forName("com.mysql.cj.jdbc.Driver");

            // Connexion de BD locale
            // A remplir avec votre sql username et password
            connectionBDlocal("root","");

            //Creer une base de donnée projet
            createProjetDatabase();

            //Creer une tableau nommé User
            createUserTable();
             //create a graph table if it not exists
             createGraphTable();
            
            //Test
           signUp("Test", "Test");

            

        }catch(Exception e) {
            System.out.println(e);
        }
    }


    // la fonction Login qui prend en argument deux String : userID et mdp
    // elle vérifie dans la base de données si l'utilisateur existe.
    public boolean Login(String userID,String mdp) {
        if(existUser(userID,mdp)) {
            System.out.println("Connection succed");
            return true;
        }else {
            System.out.println("Connection failed");
            return false;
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
                UserInfo.put("id", String.valueOf(ID));
                UserInfo.put("pseudo",pseudo);
                UserInfo.put("niveau",String.valueOf(niveau));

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

    





    public void signUp(String pseudo,String mdp) {
        addnewUser(pseudo,mdp);
    }


    private void addnewUser(String pseudo,String mdp) {
        String sql="INSERT INTO User "+
                "VALUES(0,'"+pseudo+"','"+mdp+"',0)";
        System.out.println(sql);
        try {
            stmt.execute(sql);
        }catch(Exception e) {
            System.out.println(e);
        }


    }
    public void createUserTable(){
        try{
        // supprimer le tableau s'il existe
       String sql="DROP TABLE IF EXISTS User";
       stmt.execute(sql);
        
       String sql1="CREATE TABLE IF NOT EXISTS User " +
                    "(id INTEGER NOT NUll AUTO_INCREMENT,"+
                    " pseudo VARCHAR(255),"+
                    " mdp VARCHAR(255), "+
                    " niveau_actuelle INTEGER,"+
                    " PRIMARY KEY( id ))";
            stmt.execute(sql1);

        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println("Un tab User est creer");
        

    }
   

    public void connectionBDlocal(String user,String password){
        try{
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306?useSSL=false",user,password);
            stmt=con.createStatement();
            System.out.println("Connexion reussi BD locale");
        }catch(Exception e){
            System.out.println(e);
        }
        
        
    }
    public void connectionBDinline(){
        try{
            con=DriverManager.getConnection("jdbc:mysql://sql7.freesqldatabase.com:3306/sql7594611","sql7594611","m7k3mLYk65");
            stmt=con.createStatement();
        }catch(Exception e){
            System.out.println(e);
        }
        
        System.out.println("Connexion reussi BD en ligne");
    }
    public void createProjetDatabase(){
        try{
			String sql="CREATE DATABASE IF NOT EXISTS projet";
			stmt.execute(sql);
			System.out.println("Le database est creer");
			
			//Acceder à la base projet
			sql="USE PROJET";
			stmt.execute(sql);
			System.out.println("Entrer dans la base de donnee projet");
        }catch(Exception e){
            System.out.println(e);
            
        }
			
			
    }
    
    public HashMap<String,String> getUserInfo(){
        return this.UserInfo;
    }
    public void closeConnection(){
        try{
            con.close();
        }catch(Exception e){
            System.out.println(e);

        }
        
    }
    public void dropTable(String tablename){
        try{
            String sql="DROP TABLE IF EXISTS "+tablename;
            stmt.execute(sql);
        }catch(Exception e){
            System.out.println(e);

        }
    }
    public void createGraphTable(){
        try{
           
            String sql="CREATE TABLE IF NOT EXISTS graph "
                     +"(id INTEGER NOT NULL AUTO_INCREMENT,"
                     +" NbSommet INTEGER,"
                     +" Matrice VARCHAR(255),"
                     +" Sommet VARCHAR(255),"
                     +" PRIMARY KEY(id))";
            stmt.execute(sql);
                       

        }catch(Exception e){
            System.out.println(e);
        }
    }
    public void createGraphTextFile(){
        try{
            File file=new File(GRAPHCODEFILEPATH);
            if(file.createNewFile()){
                System.out.println("graph.txt created");
            }else{
                System.out.println("graph.txt already existed");
            }
            

            
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public void appendLineInFile(String filePath,String lineToAppend){
        try{
            FileWriter fw=new FileWriter(filePath,true);
            lineToAppend="\r\n"+lineToAppend;
            fw.write(lineToAppend);
            fw.close();
        }catch(Exception e){
            e.printStackTrace();
        }
        
    }


    //On ajoute chaque ligne du fichier texte dans un arraylist
    public ArrayList<String> readFile(String filePath){
        ArrayList <String> graphCodes=new ArrayList<>();
        try(FileReader fr=new FileReader(filePath)){
            BufferedReader buffer=new BufferedReader(fr);
            String line;
            while((line=buffer.readLine())!=null){
                graphCodes.add(line);
            }
        }catch(Exception e){
            e.printStackTrace();

        }
        return graphCodes;
    }
    public void addGraph(int nbsommet,String Matrice,String sommet){
        if(!estGraphexistInFile(Matrice)){
            //add a new graphCode to File 
            appendLineInFile(GRAPHCODEFILEPATH, Matrice); 
        
        }
        if(!estGraphexistInData(Matrice)){
            String sql="INSERT INTO graph "
                    +"VALUES(0,"+nbsommet+",'"+Matrice+"','"+sommet+"')";
            System.out.println(sql);
            try{
                stmt.execute(sql);
            }catch(Exception e){
                System.out.println(e);
            }
        }
        
            
    }
 
    private boolean estGraphexistInFile(String Matrice){
        ArrayList<String> contenuText=readFile("./graph.txt");
        for(String tmp:contenuText){
            if(tmp.equals(Matrice)){
                return true;
            }
        }
        return false;
    }
    private boolean estGraphexistInData(String Matrice){
        String sql="SELECT * FROM graph "+
                   "Where Matrice= '"+Matrice+"'";
        try{
            ResultSet resul=stmt.executeQuery(sql);
            return resul.next();
        }catch(Exception e){
            System.out.println(e);
        }
        return false;

    }
    public String getGraph(int graphID){
        String sql="SELECT * FROM Graph "+
                   " Where id = '"+graphID+"'";
    
        try{
            ResultSet resul=stmt.executeQuery(sql);
            while(resul.next()){
                return resul.getString("Matrice");
            }
        }catch(Exception e){
            System.out.println(e);
        }
        return null;
        
    }
    public HashMap<Integer,String> getAllGraph(){
        String sql="SELECT * FROM Graph ";
        HashMap<Integer,String>graphs=new HashMap<>();
        try{
            ResultSet resul=stmt.executeQuery(sql);
            while(resul.next()){
                graphs.put(resul.getInt("id"), resul.getString("Matrice"));
            }
        }catch(Exception e){
            System.out.println(e);
        }
        return graphs;
        
    }


    public static void main(String []args) {
       
        Database bd=new Database();
        //Test inscription
        bd.addnewUser("Test2", "Test2");
        //test login
        bd.Login("1","Test");
        bd.createGraphTextFile();
        String filePath="./graph.txt";
        //bd.appendLineInFile(filePath, "Test1");

        bd.dropTable("graph");
        bd.createGraphTable();
        bd.addGraph(1,"Test1","fsff");
        bd.addGraph(2,"Test2","fsff");
        ArrayList <String>textcontenu=bd.readFile(filePath);
        for(String tmp:textcontenu){
            System.out.println(tmp);
        }
        System.out.println(bd.getGraph(1));

    }
}