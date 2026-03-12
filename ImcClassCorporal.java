package ImcClassCorporal;



import java.util.Date;


import java.util.Calendar;
import java.util.Scanner;


public class ImcClassCorporal {


    public class Data{
        int dia;
        int mes;
        int ano;


        public Data(int dia, int mes, int ano){
            this.dia=dia;
            this.mes=mes;
            this.ano=ano;

        }

                    // GETTER E SETTER DIA
                    public int getDia() {
                        return dia;
                    }

                    public void setDia(int dia) {
                        this.dia = dia;
                    }


                    // GETTER E SETTER MES
                    public int getMes() {
                        return mes;
                    }

                    public void setMes(int mes) {
                        this.mes = mes;
                    }


                    // GETTER E SETTER ANO

                    public int getAno() {
                        return ano;
                    }

                    public void setAno(int ano) {
                        this.ano = ano;
                    }


    }




    public class Pessoa {

        Data data_nascimento;  //

        private String nome;
        private String sobrenome;
        private float altura;
        private float peso;
        private float imc;


        public Pessoa(Data data_nascimento,String nome, String sobrenome, float altura, float peso, float imc) {
            this.data_nascimento=data_nascimento;
            this.nome = nome;
            this.sobrenome = sobrenome;
            this.altura = altura;
            this.peso = peso;
            this.imc = imc;


        }

                public int calculaIdade(){

                    Calendar hoje = Calendar.getInstance();
                    int idd = hoje.get(Calendar.YEAR) - data_nascimento.ano;


                    if(hoje.get(Calendar.MONTH)<data_nascimento.mes-1){
                        idd--;
                    }else if(hoje.get(Calendar.MONTH) == data_nascimento.mes-1 && hoje.get(Calendar.DAY_OF_MONTH) < data_nascimento.dia){
                        idd--;
                    }

                    return idd;


                }



            // GETTER E SETTER DO NOME
            public String getNome() {
                return nome;
            }

            public void setNome(String nome) {
                this.nome = nome;

            }


                // GETTER E SETTER DO SOBRENOME
                public String getSobrenome() {
                    return sobrenome;
                }

                public void setSobrenome(String sobrenome) {
                    this.sobrenome = sobrenome;
                }


            // GETTER E SETTER IDADE
            public Data getData_nascimento() {
                return data_nascimento;
            }

            public void setData_nascimento(Data data_nascimento) {
                this.data_nascimento = data_nascimento;
            }


                // GETTER E SETTER ALTURA
                public float getAltura() {
                    return altura;
                }

                public void setAltura(float altura) {
                    this.altura = altura;
                }


            // GETTER E SETTER PESO
            public float getPeso() {
                return peso;
            }

            public void setPeso(float peso) {
                this.peso = peso;
            }


                //GETTER E SETTER IMC


                public float getImc() {
                    return imc;
                }

                public void setImc(float imc) {
                    this.imc = imc;
                }

                public float calcularIMC() {
                    imc = peso / (altura * altura);
                    return imc;
                }

        public String classificarIMC(){
            if(imc < 18.5) return "Abaixo do peso";
            else if(imc < 25) return "Normal";
            else if(imc < 30) return "Sobrepeso";
            else if(imc < 35) return "Obesidade I";
            else if(imc < 40) return "Obesidade II";
            else return "Obesidade III";
        }

    }




    public static void main(String[] args) {

        ImcClassCorporal app = new ImcClassCorporal();

        Scanner sc = new Scanner(System.in);

        ImcClassCorporal.Pessoa[] pessoas = new ImcClassCorporal.Pessoa[10];




        int c=0;

        for(int i =0;i<10;i++){

            System.out.println("Nome: ");
            String nome=sc.nextLine();

            System.out.println("Sobrenome: ");
            String sobrenome=sc.nextLine();

            if(i > 0 && nome.equals(pessoas[i-1].getNome()) && sobrenome.equals(pessoas[i-1].getSobrenome())){
                break;
            }

            System.out.println("altura: ");
            Float altura=sc.nextFloat();

            sc.nextLine();

            System.out.println("peso: ");
            Float peso=sc.nextFloat();

            sc.nextLine();

            System.out.println("Data de nascimento: ");
            String data_nascimento=sc.nextLine();

            String[] partes = data_nascimento.split("/");
            int dia = Integer.parseInt(partes[0]);
            int mes = Integer.parseInt(partes[1]);
            int ano = Integer.parseInt(partes[2]);

            Data d = app.new Data(dia, mes, ano);
            pessoas[i] = app.new Pessoa(d, nome, sobrenome, altura, peso, 0);



            c++;
        }

        for(int i =0;i<c;i++){
            System.out.println("Cadastro "+(i+1)+":");
            System.out.println("Nome completo: "+pessoas[i].getNome()+" "+pessoas[i].getSobrenome()
            );
            System.out.println("Nome de referencia: "+pessoas[i].getSobrenome() +", "+pessoas[i].getNome().toUpperCase());
            System.out.println("Idade: "+pessoas[i].calculaIdade());
            System.out.println("Altura: "+pessoas[i].getAltura());
            System.out.println("Peso: "+pessoas[i].getPeso());
            System.out.println("IMC: "+pessoas[i].calcularIMC());
            System.out.println("Classificacao: "+pessoas[i].classificarIMC());

        }


    }
}
