package colaborador;

public class Colaborador {
    private int id;
    private String nome;
    private String setor;
    private String buddy;
    private double nota;

    public Colaborador(int id, String nome, String setor, String buddy, double nota) {
        this.id = id;
        this.nome = nome;
        this.setor = setor;
        this.buddy = buddy;
        this.nota = nota;
    }

    @Override
    public String toString() {
        return "Colaborador -->" + " ID = " + id + " | Nome = " + nome + " | Setor = " + setor + " | Buddy = " + buddy + " | Nota = " + nota;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public String getBuddy() {
        return buddy;
    }

    public void setBuddy(String buddy) {
        this.buddy = buddy;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
}
