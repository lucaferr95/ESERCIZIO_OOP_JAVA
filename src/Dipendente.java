public abstract class Dipendente {
    private String matricola;
    private String nomeCompleto;
    private double stipendioBase;
    private Dipartimento dipartimento;

    public Dipendente(String matricola, String nomeCompleto, Dipartimento dipartimento) {
        this.matricola = matricola;
        this.nomeCompleto = nomeCompleto;
        this.stipendioBase = 1200;
        this.dipartimento= dipartimento;
    }

    public String getMatricola() {
        return matricola;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public double getStipendioBase() {
        return stipendioBase;
    }

    public Dipartimento getDipartimento() {
        return dipartimento;
    }

    public void setDipartimento(Dipartimento dipartimento) {
        this.dipartimento = dipartimento;

    }

    public String info() {
        return this.getMatricola() + " " + this.nomeCompleto + " " + " (" + this.getDipartimento() + ") ";
    }

    public abstract double calculateSalary();

    public double calcolaStipendio() {
        if (this.dipartimento.equals(Dipartimento.PRODUZIONE)) {
            return this.stipendioBase + (this.stipendioBase * 0.2);
        } else if (this.dipartimento.equals(Dipartimento.VENDITE)) {
            return this.stipendioBase + (this.stipendioBase * 0.3);
        } else if (this.dipartimento.equals(Dipartimento.AMMINISTRAZIONE)) {
            return this.stipendioBase + (this.stipendioBase * 0.4);
        }
        else {
            return this.stipendioBase;
        }
    }
    public double getStipendioDipartimento(){
        return calcolaStipendio();
    }
}
