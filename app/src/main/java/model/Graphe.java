package model;

import java.util.LinkedList;
import java.util.Random;
import java.util.Stack;

public class Graphe {
    static int iden;
    private int nbSommets; // le nombre de sommets
    private int[][] matrice;
    private boolean oriente; // savoir si le graphe est orienté ou pas
    public  int in[];
     public int out[];
    public int edges=0;

    public Graphe(int nbSommets, boolean oriente) {
        this.nbSommets = nbSommets;
        iden++;
        this.matrice = new int[nbSommets][nbSommets];
        in=new int[nbSommets];
        out=new int[nbSommets];
        this.oriente = oriente;
        if (oriente)
            in = new int[nbSommets];
        genererMatriceRd();
        while (isEulirian() == -1) {
            genererMatriceRd();
        }
    }
    public Graphe(int [][]matrice){
        this.nbSommets = matrice.length;
        iden++;
        this.matrice = matrice;
        in=new int[nbSommets];
        out=new int[nbSommets];

    }

    public Graphe(int nbSommets, boolean oriente, String m) {
        this.nbSommets = nbSommets;
        this.matrice = new int[nbSommets][nbSommets];
        this.oriente = oriente;
        if (oriente)
            in = new int[nbSommets];
        int ligne = 0, colonne = 0;
        for (int i = 0; i < m.length(); i++) {
            if (m.charAt(i) == '/') {
                colonne = 0;
                ligne++;
            } else {
                this.matrice[ligne][colonne] = Integer.parseInt(String.valueOf(m.charAt(i)));
                colonne++;
            }
        }

    }

    public void addArrete(int source, int destination) {
        this.matrice[source][destination] = 1;
        in[destination] += 1;
        if (!oriente) {
            this.matrice[destination][source] = 1;
        }
    }

    public int nbArete(int source) {
        int somme = 0;
        for (int j = 0; j < nbSommets; j++) {
            somme = somme + matrice[source][j];
        }
        return somme;
    }

    public boolean checkArrete(int source, int destination) { // pour voir si il existe un chemin entre la source et la
                                                              // destinantion
        return matrice[source][destination] == 1;
    }

    public void genererMatriceRd() { // pour la generation de la matrice
        Random rd = new Random();
        int tmp, direction = 0;
        for (int i = 0; i < nbSommets; i++) {
            matrice[i][i] = 0;
            for (int j = i + 1; j < nbSommets; j++) {
                tmp = rd.nextInt(2);
                if (oriente) {
                    direction = rd.nextInt(2);
                    if (direction == 1) {
                        matrice[i][j] = tmp;
                        matrice[j][i] = 1 - tmp;
                        in[j] += tmp;
                        in[i] += 1 - tmp;
                    } else {
                        matrice[i][j] = 1 - tmp;
                        matrice[j][i] = tmp;
                        in[i] += tmp;
                        in[j] += 1 - tmp;
                    }
                } else {
                    matrice[i][j] = tmp;
                    matrice[j][i] = tmp;
                }
            }
        }

    }

    private int trouveSommetConnecte() {
        if (!oriente) {
            for (int i = 0; i < nbSommets; i++) { // on prend le premier sommet qui n'est pas tout seule
                for (int j = 0; j < nbSommets; j++) {
                    if (matrice[i][j] == 1) {
                        System.out.println("le premier node " + i);
                        return i;
                    }
                }
            }
        } else {
            for (int i = 0; i < nbSommets; i++) { // on prend le premier sommet qui n'est pas tout seule
                if (in[i] - nbArete(i) < 0)
                    return i;
            }
        }
        return -1;
    }

    private void DFS(int node, boolean[] v) { // Depth First Search
        v[node] = true;
        for (int j = 0; j < nbSommets; j++) {
            if (j != node && checkArrete(node, j) && !v[j]) {
                DFS(j, v);
            }
        }
    }

    Graphe getTranspose() {
        Graphe g = new Graphe(nbSommets, true);
        for (int i = 0; i < nbSommets; i++) {
            for (int j = 0; j < nbSommets; j++) {
                g.addArrete(j, i);
            }
        }
        return g;
    }

    public boolean allConnected() {// pour checker si tous nos sommets sont bien relies entre eux
        boolean[] visite = new boolean[nbSommets];
        // if (node == -1)
        // return true;
        int node = trouveSommetConnecte();
        if (node == -1)
            node = 0;
        // ------ DFS -------------
        DFS(node, visite);
        for (int i = 0; i < nbSommets; i++) {
            if (!visite[i]) {// si un sommet n'a pas ete visite retouner faux
                return false;
            }
        }
        if (!oriente) // si il est non oriente et tous les sommets ont été visités alors Vrai
            return true;
        Graphe grT = getTranspose();
        // 4: marquer tous les sommets comme non visité
        for (int i = 0; i < nbSommets; i++)
            visite[i] = false;
        // 5: faire un DFS pour le grapheT en commencant par le meme node que celui du
        // premier parcours
        grT.DFS(node, visite);
        // si on ne visite pas tous les sommets dans le éeme Dfs alors Faux
        for (int i = 0; i < nbSommets; i++)
            if (visite[i] == false)
                return false;
        return true;
    }

    public LinkedList<Integer> trouveCheminEulerian() {
        Stack<Integer> pile = new Stack<>();
        LinkedList<Integer> path = new LinkedList<>();
        int[][] mat = getMatrice();
        int courant = 0;
        if (isEulirian() == 1) { // si ils ne sont pas tous pairs on recherche le premier un nombre imapire
            System.out.println("impaaair");
            for (int s = 0; s < nbSommets; s++) {
                if (nbArete(s) % 2 != 0) {
                    courant = s;
                    break;
                }
            }
        }
        while (!pile.isEmpty() || nbArete(courant) != 0) {
            if (nbArete(courant) == 0) {
                path.add(courant);
                courant = pile.pop();
            } else {
                for (int i = 0; i < nbSommets; i++) {
                    if (checkArrete(courant, i)) {
                        pile.add(courant);
                        matrice[courant][i] = 0;
                        matrice[i][courant] = 0;
                        courant = i;
                        break;
                    }
                }
            }
        }
        for (int ele : path)
            System.out.print(ele + " -> ");
       //On ajoute aussi le sommet courant ; 
        path.add(courant);
       System.out.println(courant);
        matrice = mat;
        System.out.println(this.toString());
        return path;

    }

    public int isEulirian() {
        if (!allConnected())
            return -1; // faux
        if (!oriente) {
            int impaire = 0;
            for (int i = 0; i < nbSommets; i++) { // on check si le nombre d'arrtes pour chaque sommet est pair ou on
                                                  // trouve impaires
                if (nbArete(i) % 2 != 0)
                    impaire++;
                if (impaire > 2)
                    return -1;
            }
            if (impaire == 2)
                return 1; // y'a 2 sommets avec nb impair d'aretes
            return 0; // tous impaire
        } else {
            // le graphe est orienté
            // a. At most one vertex in the graph has `out-degree = 1 + in-degree`.
            // b. At most one vertex in the graph has `in-degree = 1 + out-degree`.
            // c. Rest all vertices have `in-degree == out-degree`.
            boolean x = false, y = false;
            for (int i = 0; i < nbSommets; i++) {
                int out_degree = nbArete(i);
                int in_degree = in[i];

                if (out_degree != in_degree) {
                    if (!x && out_degree - in_degree == 1) {
                        x = true;
                    } else if (!y && in_degree - out_degree == 1) {
                        y = true;
                    } else {
                        return -1;
                    }
                }
            }
            return 0;
        }
    }

    boolean isEulerianCycle() {
        if (!allConnected())
            return false;
        for (int i = 0; i < nbSommets; i++)
            if (nbArete(i) != in[i])
                return false;
        return true;
    }

    public int getNbSommets() {
        return this.nbSommets;
    }

    public int[][] getMatrice() {
        int[][] mat = new int[nbSommets][nbSommets];
        for (int i = 0; i < nbSommets; i++) {
            for (int j = 0; j < nbSommets; j++) {
                mat[i][j] = matrice[i][j];
            }
        }
        return mat;
    }

    public String getMatriceStr() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < nbSommets; i++) {
            for (int j = 0; j < nbSommets; j++) {
                builder.append(matrice[i][j] + ",");
            }
            builder.append("/");
        }
        return (builder.toString());
    }

    public boolean isOriented() {
        return oriente;
    }

    //fonction qui compte le degreeIn et degreeOut de chaque sommet
    // complexité teta n^2

    public void countInOutDegrees(){
        for (int i=0;i<matrice.length;i++){
           
            for(int j=0;j<matrice.length;j++){
                if(matrice[i][j]>0){
                    //System.out.println(matrice[i][j]);
                    out[i]+=matrice[i][j];
                    edges+=matrice[i][j];
                    
                }
                if(matrice[j][i]>0){
                    in[i]+=matrice[j][i];
                }
            }
        }
    afficheTab(out);
    System.out.println(edges);
        

    }


    //fonction qui affiche le contenu d'un tableau .

    public void afficheTab(int []tab){
        for (int i=0;i<nbSommets;i++){
            System.out.println(tab[i]+" ");
        }
    }
    //fonction qui verifie s'il existe un chemin eulerien dans un graph orienté
    // 
    //Retourne true si il existe au plus un sommet i avec out[i]-in[i]==1 et  au plus un sommet j qui a in[j]-out[j]==1
    // (On a un circuit eulerien si tous les sommets ont leur out[i]=in[i]). 
    // Retourne false sinon
    //complexité:n
    public boolean isEulerianDG(){ 
        int vertexOut=0; 
        int vertexIn=0; 
        
        for (int i=0;i<matrice.length;i++){
            if(in[i]-out[i]>1 || out[i]-in[i]>1){
                System.out.println(1);
                return false;
            }
           
            if(in[i]-out[i]==1){
                vertexIn++;
            }
            if(out[i]-in[i]==1){
                vertexOut++;
            }
            if(vertexIn>1 || vertexOut>1){
                System.out.println(2);
                return false;
            }
           
        }
        if( (vertexIn==1 && vertexOut==0) || (vertexOut==1 || vertexIn==0) ){
            return false;

        }
        
        return true;

    }

    // fonction pour trouver le sommet de depart dans un graphe orienté 
    // si il y a un sommet i où le degreeout - degreein =1 retourne i 
      // sinon retourne un sommet quelconque.
      // teta n
    public int findStartNode(){ 
        int start=0;
        for(int i=0;i<nbSommets;i++){
            if(out[i]-in[i]==1){
                return i;
             }
             if( out[i]>0 ) start=i; 
        }
        return start; // si c'est un circuit eulerien ,on retourne un sommet qui a au moins un arc sortant

    }

  
    //fonction dfs , recherche en parcours profondeur 
    // a partir un sommet de depart trace un visité d'un arcs sortante s'il existe un 
    //( pour indiquer qu'on l'a tracé on decremente 1 à la matrice[i][j] et le tableu out[i] avec i est l'indice de sommet de depart et j l'indice de sommet d'arrivé)
    // puis le sommet arrivé j deviendra mon sommet de depart 
    // on fait cette processus tant qu'il reste encore des arcsSortant non tracée
    // nombre d'arc * n , donc c'est teta n^2
    public void dfsDG(int node,int [][]matrice,LinkedList<Integer> path){
        while (out[node]!=0){
            int succ=successeurs(node,matrice);
            dfsDG(succ, matrice,path);   

        }
        path.addFirst(node);
    }
    //complexité teta n
    public int successeurs(int pred,int [][]matrice){
        for(int j=0;j<nbSommets;j++){
            if(matrice[pred][j]>0){
                matrice[pred][j]--;
                out[pred]--;
                return j;
            }
            
        }
        return -1; //s'il y a plus de successeur

    }
    //fonction qui trouve un chemin eulerien s'il existe on retourne un liste d'entiers où l'ordre des éléments indiques le chemin eulerien à tracer 
    //complexité ->n^2
    // complexité d'espace : 2 tableau de taille n (pour tab in et out ) et 1 tableau de tableaux de taille n*n
    public LinkedList<Integer> findEulerianPathDG(){
        countInOutDegrees(); //n^2
        if(!isEulerianDG()) { // n
            System.out.println("ne contient pas de chemin eulerien");
            return null ;
        }
        LinkedList<Integer>path=new LinkedList<>(); 

        dfsDG(findStartNode(), getMatrice(),path); // teta n pour finStartNode, dfsDG -> n^2
        if(path.size()==edges+1 ) return path;
        return null;

    }
    
  
    


<<<<<<< HEAD

=======
>>>>>>> 0564f5e93cd847306fcb3818944d216aa78352ea
}
