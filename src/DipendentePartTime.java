public class DipendentePartTime extends Dipendente {
    private int oreLavorate;

    public DipendentePartTime(String matricola, String nomeCompleto, Dipartimento dipartimento, int oreLavorate) {
        super(matricola, nomeCompleto, dipartimento);
        this.oreLavorate = oreLavorate;
    }

    @Override
    public double calculateSalary() {
        double base= getStipendioDipartimento();
        if (this.oreLavorate == 30) {
            return base*0.8;
        } else if (this.oreLavorate == 20) {
            return base*0.6;
        } else if (this.oreLavorate == 10) {
            return base*0.4;
        } else {
            return base;
        }
    }
    public String info(){
        return super.info() + "ore lavorate = " + this.oreLavorate + " -> € " + this.calculateSalary();
    }
}

