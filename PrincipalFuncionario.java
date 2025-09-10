package aula5;

public class PrincipalFuncionario {
	public static void main(String[] args) {
        Jornada funcionario1 = new Jornada(1, "Lucca", "93399-1111", 123, "Rua A", 20.0, 160);
        Horista funcionario2 = new Horista(2, "Mariane", "99988-2222", 456, "Rua B", 25.0, 100);
        Juridica funcionario3 = new Juridica(3, "Empresa W", "99977-3333", 789, "Rua C", 10000.0, 2500.0);

        System.out.println("Salário Jornada: R$" + funcionario1.calculaSalario());
        System.out.println("Salário Horista: R$" + funcionario2.calculaSalario());
        System.out.println("Salário Pessoa Jurídica: R$" + funcionario3.calculaSalario());
	}
}
