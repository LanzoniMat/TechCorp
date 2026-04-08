package br.techcorp.funcionario;

import java.text.DecimalFormat;

public class Funcionario {
    private String matricula;
    private String nome;
    private String cargo;
    private double salarioBase;
    private double percentualBonus;
    private boolean ativo;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getMatricula() {
        return matricula;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public double getPercentualBonus() {
        return percentualBonus;
    }

    public Funcionario(String matricula, String nome, String cargo, double salarioBase) {
        this.matricula = matricula;
        this.nome = nome;
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.ativo = true;
    }

    public String exibirResumo() {
        DecimalFormat df = new DecimalFormat("#,##0.00");
        String aux = "";
        aux += "Matrícula: " + matricula + "\n";
        aux += "Nome: " + nome + "\n";
        aux += "Cargo: " + cargo + "\n";
        aux += "Salário Líquido: " + df.format(calcularSalarioLiquido()) + "\n";

        return aux;
    }

    public void definirBonus(double percentual) {
        if (percentual > 0) {
            percentualBonus = percentual;
        }
    }

    public void desligar() {
        ativo = false;
        percentualBonus = 0;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void aplicarAumento(double percentual) {
        salarioBase *= (1 + percentual / 100);
    }

    public double calcularSalarioLiquido() {
        double salarioLiquido = salarioBase + salarioBase * percentualBonus / 100;
        return salarioLiquido * 0.85;
    }
}
