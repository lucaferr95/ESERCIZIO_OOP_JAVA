public class DipendenteFullTime extends Dipendente{
    public DipendenteFullTime(String matricola, String nomeCompleto, Dipartimento dipartimento) {
        super(matricola, nomeCompleto, dipartimento);
    }

    @Override
    public double calculateSalary() {
        return getStipendioDipartimento();
    }

    public String info(){
        return super.info() + " -> € " + this.calculateSalary();
    }
}
