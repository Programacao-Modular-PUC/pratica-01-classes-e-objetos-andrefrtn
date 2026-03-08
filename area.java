package area;

import java.util.Scanner;

public class area {

    public class TrianguloRetangulo {

    private float c1;
    private float c2;
    private float h;



    public TrianguloRetangulo( float c1, float c2,float h) {

        this.c1=c1;
        this.c2=c2;
        this.h=h;




    }

    //getter e setter c1

        public float getC1(){
        return c1;
        }

        public void setC1(float c1){
        this.c1=c1;
        }


    //getter e setter c1

        public float getC2(){
        return c2;
        }

        public void setC2(float c2){
        this.c2=c2;
        }


    //getter e setter h


        public float getH(){
        return h;
        }

        public void setH(){
          this.h=(float)Math.sqrt(Math.pow(c1,2) + Math.pow(c2,2));
        }


        public void CalculaArea(float c1,float c2){

        float a = (c1*c2)/2;

        System.out.println("Area do triangulo = "+a);


        }

        public void CalculaHipotenusa(){

            System.out.println("Hipotenusa = "+this.h);



        }




    }


    public static void main ( String[] args){

        Scanner sc = new Scanner(System.in);

        float c1,c2,h;

        System.out.println("Valor do cateto 1: ");
        c1=sc.nextFloat();


        System.out.println("Valor do cateto 2: ");
        c2=sc.nextFloat();

        h = 0;


        area a = new area();
        area.TrianguloRetangulo m = a.new TrianguloRetangulo(c1, c2, h);



        m.setH();
        m.CalculaHipotenusa();
        m.CalculaArea(c1, c2);




    }

}
