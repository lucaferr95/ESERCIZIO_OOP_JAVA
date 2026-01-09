public class Dirigente extends Dipendente{
    public Dirigente(String matricola, String nomeCompleto, Dipartimento dipartimento) {
        super(matricola, nomeCompleto, dipartimento);
    }

    @Override
    public double calculateSalary() {
        return getStipendioDipartimento() * 2;
    }

    @Override
    public String info() {
        return super.info() + " -> € " + this.calculateSalary();
    }
}
