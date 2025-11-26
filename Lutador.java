package aula07;
public class Lutador {
    private String nome;
    private String nacionalidade;
    private Integer idade;
    private float altura;
    private float peso;
    private String categoria;
    private Integer vitorias, derrotas, empates;


    public Lutador(String nm, String nc, Integer id, float a, float p, Integer v, Integer d, Integer e){
        this.nome = nm;
        this.nacionalidade = nc;
        this.idade = id;
        this.altura = a;
        this.setPeso(p);
        this.vitorias = v;
        this.derrotas = d;
        this.empates = e;
    }


public void apresentar(){
    System.out.println("-------------------------------------------------");
    System.out.println("Lutador: " + this.getNome());
    System.out.println("Nacionalidade: " + this.getNacionalidade());
    System.out.println("Idade: " + this.getIdade() + " anos");
    System.out.println("Altura: " + this.getAltura() + " m");
    System.out.println("Peso: " + this.getPeso() + " kg");
    System.out.println("Categoria: " + this.getCategoria());
    }


public void status(){
    System.out.println(this.getNome() + " do peso" + this.getCategoria());
    System.out.println("Ganhou: " + this.getVitorias());
    System.out.println("Empatou: " + this.getEmpates());
    System.out.println("Perdeu: " + this.getDerrotas());
}

public void ganharLuta(){
        this.setVitorias(this.getVitorias() + 1);
    }


public void perderLuta(){
        this.setDerrotas(this.getDerrotas() + 1);
    }


public void empatarLuta(){
        this.setEmpates(this.getEmpates() + 1);
    }
 
    

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNacionalidade(){
        return this.nacionalidade;
    }

    public void setNacionalidade(String Nacionalidade){
        this.nacionalidade = nacionalidade;
    }

    public Integer getIdade(){
        return this.idade;
    }

    public void setIdade(int idade){
        this.idade = idade;
    }

    public float getAltura(){
        return altura;
    }

    public void setAltura(float altura){
        this.altura = altura;
    }

    public Float getPeso(){
        return peso;
    }

    public void setPeso(float peso){
        this.peso = peso;
        this.setCategoria();
    }

    public String getCategoria(){
        return this.categoria;
    }

    public void setCategoria(){
        if (this.peso < 52.2){
            this.categoria = "Invalido";
        } else if (this.peso <= 70.3){
            this.categoria = "Leve";
        } else if (this.peso <= 83.9){
            this.categoria = "Medio";
        } else if (this.peso <= 120.2){
            this.categoria = "Pesado";
        } else {
            this.categoria = "Invalido";
        }
    }

    public Integer getVitorias(){
        return this.vitorias;
    }

    public void setVitorias(Integer vitorias){
        this.vitorias = vitorias;
    }

    public Integer getDerrotas(){
        return this.derrotas;
    }

    public void setDerrotas(Integer derrotas){
        this.derrotas = derrotas;
    }

    public Integer getEmpates(){
        return this.empates;
    }

    public void setEmpates(Integer empates){
        this.empates = empates;
    }
}