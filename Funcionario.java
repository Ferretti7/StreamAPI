
import java.time.LocalDate;

public class Funcionario {

    private String nome;
    private LocalDate dataNascimento;
    private double salario;
    private String tipoContrato;
    private int idade;

    public Funcionario(String nome, LocalDate dataNascimento,
                       double salario, String tipoContrato, int idade) {

        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.salario = salario;
        this.tipoContrato = tipoContrato;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public double getSalario() {
        return salario;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public int getIdade() {
        return idade;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "nome='" + nome + '\'' +
                ", dataNascimento=" + dataNascimento +
                ", salario=" + salario +
                ", tipoContrato='" + tipoContrato + '\'' +
                ", idade=" + idade +
                '}';
    }
}
