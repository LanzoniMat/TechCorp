package br.techcorp.main;

import br.techcorp.departamento.Departamento;
import br.techcorp.funcionario.Funcionario;

public class Main {
    public static void main(String[] args) {
        Departamento departamento = new Departamento("TI01", "TI");
        departamento.adcionarFuncionario(new Funcionario("01", "XX", "Diretor", 85000));
        departamento.adcionarFuncionario(new Funcionario("02", "YY", "Gerente", 30000));
        departamento.adcionarFuncionario(new Funcionario("03", "ZZ", "Estagiário", 1200));

        System.out.println(departamento.exibirRelatorio());

        departamento.removerFuncionario("02");

        System.out.println(departamento.exibirRelatorio());
    }
}
