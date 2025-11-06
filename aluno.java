package atividade;

public class aluno {
    //ATRIBUTOS
private String nome;
private double nota1;
private double nota2;
private String matricula;
    //CONSTRUTOR
public aluno(String nome, double nota1, double nota2, String matricula){
    this.nome= nome;
    this.matricula= matricula;
    this.nota1= nota1;
    this.nota2= nota2;
}
    //MÉTODOS
public double calculaMedia(){
    return (nota1 + nota2) / 2;
}
public String situacao(){
    if (calculaMedia() >= 7.0) {
        return "aprovado";
    }
    else {
        return "reprovado";
    }
}
public void exibirInf (){
    System.out.println("nome: "+ nome + "/n nota1:" + nota1 +"/n nota2:" + nota2 +"/n matricula:"+matricula+"/n Media:" + calculaMedia()+ "/n situacao:"+ situacao() );

}

}
