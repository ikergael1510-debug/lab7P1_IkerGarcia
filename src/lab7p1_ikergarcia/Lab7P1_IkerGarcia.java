/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab7p1_ikergarcia;
import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author CLT
 */
public class Lab7P1_IkerGarcia {
static Scanner leer = new Scanner (System.in);
static Random r = new Random();
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int op= menu();
        while(op!=0){
            switch(op){
                case 1:{ejercicio1();
                    
                }
                    break;
                case 2: ejercicio2();
                    break;
                case 3:
                    break;
                default:{
                    
                }
                op= menu();
    }
        
    
}//
        
    }
    public static int menu(){
        System.out.println("menu");
        System.out.println("1.SucesionRam");
        System.out.println("2.cifrado");
        System.out.println("3.OcADec");
        System.out.println("4.salir");
        int op=leer.nextInt();
        return op;
    }
    public static void ejercicio1(){
        System.out.println("ingrese size");
                int size = leer.nextInt(); 
                int [][] matrix = new int [size][size];
                    System.out.println("ingrese el valor minimo del random");
                    int vm = leer.nextInt();
                    System.out.println("ingrese el valor maximo del random");
                    int vmx = leer.nextInt();
                   int fin = OperacionZ(size, vm, vmx);
                   System.out.println("resultado: "+ fin );
                   while(size<=4||size>=9|| vm<0 || vmx<0|| vmx<vm){
                       System.out.println("ingrese los datos validos size(4-9),min r (o<r), max r (max>min)");
                       size=leer.nextInt();
                       vm=leer.nextInt();
                       vmx=leer.nextInt();
                       
                       
                   }
    }
    public static int [][]  genMatriz (int fila,  int l1, int l2){
        int [][]temporal=new int [fila][fila];
        for (int i = 0; i < fila; i++) {
            for (int j = 0; j < fila; j++) {
                temporal[i][j]=1+r.nextInt(l1,l2);
            }
            
        }
        return temporal;
                
    }
    public static int sumaZ(int [][] m ) {
        int acum = 0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if(i==0||i==m.length-1||i+j==m.length-1){
                    acum+=m[i][j];
                }
            }
            
        }
        return acum;
    }
    public static void PrintMatriz(int [][] m){
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.printf(" [%2d]",m[i][j]);
            }
            System.out.println();
            
        }
        
    }
    public static int sumaDiag(int [][] m){
        int acum= 0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j< m[i].length; j++) {
                if(i==j){
                         acum+=m[i][j];
                     }
            }
            
        }
        return acum;
    }
    public static int OperacionZ(int tam , int min , int max){
        int  [][]       matrix=genMatriz(tam,min,max);
                    PrintMatriz(matrix);
                    
                    int z = sumaZ(matrix);
                    System.out.println("la suma en z " + z);
                    int d= sumaDiag(matrix);
                    System.out.println("la suma diagonal es "+d);
                    int f = z*d;
                    return f;
    }
    public static void ejercicio3(){
        
    }
}