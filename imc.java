
package q1;

   import java.util.Scanner; 

public class imc {
    
 


    public class Pessoa{
        
        private String nome;
        private String sobrenome;
        private int idade;
        private float altura;
       private float peso;
       private float imc;
       
        
       public Pessoa(String nome,String sobrenome,int idade,float altura, float peso, float imc){
           this.nome=nome;
           this.sobrenome=sobrenome;
           this.idade=idade;
           this.altura=altura;
           this.peso=peso;
           this.imc=imc;
           

       }
       
       
     // GETTER E SETTER DO NOME  
     public String getNome(){
     return nome;
     }
     
     public void setNome( String nome){
         this.nome = nome;
         
     }
     
     
     
     
     // GETTER E SETTER DO SOBRENOME
     public String getSobrenome(){
         return sobrenome;
     }
     
     public void setSobrenome(String sobrenome){
         this.sobrenome=sobrenome;
     }
     
     
     // GETTER E SETTER IDADE
     public int getIdade(){
     return idade;
     }
     
     public void setIdade( int idade){
         this.idade=idade;
     }
     
     
     
     // GETTER E SETTER ALTURA
     public float getAltura(){
         return altura;
     }
     
     public void setAltura(float altura){
         this.altura=altura;
     }
     
     
     
     // GETTER E SETTER PESO
     public float getPeso(){
         return peso;
     }
     
     public void setPeso(float peso){
         this.peso=peso;
     }
     
     
     
     //GETTER E SETTER IMC
     

    public float getImc(){
    return imc;
    }

    public void setImc(float imc){
    this.imc = imc;
    }

    public float calcularIMC(){
    imc = peso / (altura * altura);
    return imc;
    }
    
    
    public void InformaObesidade(){
        
        if(imc<18.5){
            System.out.println("\nAbaixo do peso");
            
        }else if(imc>=18.5 && imc<=24.9){
           System.out.println("\nPeso normal");
            
        }else if(imc>=25 && imc<=29.9){
           System.out.println("\nSobrepeso");

        }else if(imc>=30 && imc<=34.9){
           System.out.println("\nObesidade grau 1");

        }else if(imc>=35 && imc<=39.9){
           System.out.println("\nObesidade grau 2");

        }else{
           System.out.println("\nObesidade grau 3");

        }
        }
        
    }
     
    
    

    public static void main(String[] args) {

        String nome,sobrenome;
        int idade;
        float altura,peso,imc;
        
         Scanner sc = new Scanner(System.in);

        
        
         System.out.println("NOME:");
         nome=sc.nextLine();
         
         System.out.println("SOBRENOME:");
         sobrenome=sc.nextLine();
         
         System.out.println("IDADE:");
         idade=sc.nextInt();
         
         System.out.println("ALTURA:");
         altura=sc.nextFloat();
         
         System.out.println("PESO:");
         peso=sc.nextFloat();
         
         
         
        imc q = new imc();
        Pessoa p = q.new Pessoa(nome, sobrenome, idade, altura, peso, 0);

         imc = p.calcularIMC();

     System.out.println("\nIMC: " + imc);

        p.InformaObesidade();

        
    }
 
}

