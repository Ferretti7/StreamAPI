
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Criando empresas
        Empresa empresa1 = new Empresa("Tech Solutions");
        Empresa empresa2 = new Empresa("Digital Systems");

        // Adicionando funcionários à empresa 1
        empresa1.adicionarFuncionario(
                new Funcionario("Lucas", LocalDate.of(1980, 5, 10),
                        2800, "CLT", 24));

        empresa1.adicionarFuncionario(
                new Funcionario("Maria", LocalDate.of(1978, 8, 15),
                        3500, "CLT", 23));

        empresa1.adicionarFuncionario(
                new Funcionario("Pedro", LocalDate.of(1985, 3, 20),
                        2500, "PJ", 30));

        empresa1.adicionarFuncionario(
                new Funcionario("Ana", LocalDate.of(2005, 2, 12),
                        5000, "CLT", 21));

        // Adicionando funcionários à empresa 2
        empresa2.adicionarFuncionario(
                new Funcionario("João", LocalDate.of(1975, 7, 5),
                        3000, "CLT", 22));

        empresa2.adicionarFuncionario(
                new Funcionario("Carla", LocalDate.of(2004, 9, 18),
                        6500, "CLT", 20));

        empresa2.adicionarFuncionario(
                new Funcionario("Roberto", LocalDate.of(1982, 4, 25),
                        2700, "PJ", 35));

        // Lista de empresas
        List<Empresa> empresas = Arrays.asList(empresa1, empresa2);

        // Criando o processador
        ProcessadorStream processador = new ProcessadorStream();

        // TESTE 1 - Filtrar funcionários
        System.out.println("===== FUNCIONÁRIOS FILTRADOS =====");

        List<Funcionario> filtrados =
                processador.filtrarFuncionarios(empresas);

        filtrados.forEach(System.out::println);

        // TESTE 2 - Somar números pares
        System.out.println("\n===== SOMA DOS NÚMEROS PARES =====");

        List<Integer> numeros =
                Arrays.asList(10, 15, 20, 25, 30, 35, 40);

        int soma = processador.somarNumerosPares(numeros);

        System.out.println("Soma dos números pares: " + soma);

        // TESTE 3 - Maiores salários
        System.out.println("\n===== 30 MAIORES SALÁRIOS CLT =====");

        List<Funcionario> maioresSalarios =
                processador.encontrarMaioresSalarios(empresas);

        maioresSalarios.forEach(System.out::println);
    }
}
