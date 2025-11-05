public class Main {

    public static void main(String[] args) {

        Funcionario func = new Funcionario("Carlos Base", "111.111.111-11", 3000.00);

        Gerente ger = new Gerente("Ana Silva", "222.222.222-22", 8000.00, "TI", 15.0);

        Desenvolvedor dev = new Desenvolvedor("Bruno Costa", "333.333.333-33", 6000.00, "Java", 1200.00);

        System.out.println("--- Cálculo de Salários (Herança) ---");

        System.out.println("\nColaborador: " + func.getNome());
        System.out.printf("Salário Total: R$ %.2f\n", func.calcularSalarioTotal());

        System.out.println("\nColaborador: " + ger.getNome());
        System.out.printf("Salário Total: R$ %.2f\n", ger.calcularSalarioTotal());

        System.out.println("\nColaborador: " + dev.getNome());
        System.out.printf("Salário Total: R$ %.2f\n", dev.calcularSalarioTotal());
    }
}