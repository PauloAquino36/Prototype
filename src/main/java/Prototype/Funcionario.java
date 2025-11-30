package Prototype;

public class Funcionario implements Cloneable {
    private int id;
    private String nome;
    private Empresa empresa;
    private String departamento;

    public Funcionario(int id, String nome, Empresa empresa, String departamento) {
        this.id = id;
        this.nome = nome;
        this.empresa = empresa;
        this.departamento = departamento;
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

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public Funcionario clone() throws CloneNotSupportedException {
        Funcionario funcionarioClone = (Funcionario) super.clone();
        funcionarioClone.empresa = (Empresa) funcionarioClone.empresa.clone();
        return funcionarioClone;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", empresa=" + empresa +
                ", departamento='" + departamento + '\'' +
                '}';
    }
}