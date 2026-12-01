
import java.util.List;

public class ProcessadorStream {

    // 1. Filtrar funcionários nascidos entre 1975 e 1985
    // com salário menor ou igual a R$ 3.000,00
    public List<Funcionario> filtrarFuncionarios(List<Empresa> empresas) {

        return empresas.stream()
                .flatMap(empresa -> empresa.getFuncionarios().stream())
                .filter(funcionario ->
                        funcionario.getDataNascimento().getYear() >= 1975 &&
                                funcionario.getDataNascimento().getYear() <= 1985)
                .filter(funcionario -> funcionario.getSalario() <= 3000)
                .toList();
    }

    // 2. Somar os números pares de uma lista
    public int somarNumerosPares(List<Integer> numeros) {

        return numeros.stream()
                .filter(numero -> numero % 2 == 0)
                .reduce(0, Integer::sum);
    }

    // 3. Encontrar os 30 maiores salários de funcionários CLT
    // com menos de 25 anos
    public List<Funcionario> encontrarMaioresSalarios(List<Empresa> empresas) {

        return empresas.stream()
                .flatMap(empresa -> empresa.getFuncionarios().stream())
                .filter(funcionario -> funcionario.getTipoContrato().equalsIgnoreCase("CLT"))
                .filter(funcionario -> funcionario.getIdade() < 25)
                .sorted((f1, f2) ->
                        Double.compare(f2.getSalario(), f1.getSalario()))
                .limit(30)
                .toList();
    }
}
