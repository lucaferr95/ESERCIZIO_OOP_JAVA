public class GestioneDipendenti {
    public static void main(String[] args) {
        DipendenteFullTime d1= new DipendenteFullTime("DF001", "Gigi d'Alessio", Dipartimento.AMMINISTRAZIONE);
        DipendenteFullTime d2= new DipendenteFullTime("DF002", "Bruno Vespa", Dipartimento.AMMINISTRAZIONE);
        DipendentePartTime d3= new DipendentePartTime("DPT001", "Barbara d'Urso", Dipartimento.VENDITE, 20);
        DipendentePartTime d4= new DipendentePartTime("DPT002", "Tina Cipollari", Dipartimento.PRODUZIONE, 10);
        Dirigente d5= new Dirigente("DIR001", "Carlo Conti", Dipartimento.VENDITE);
        Dirigente d6= new Dirigente("DIR002", "Piersilvio Berlu", Dipartimento.AMMINISTRAZIONE);

        Dipendente[] Dipendenti= new Dipendente[6];
        Dipendenti[0]= d1;
        Dipendenti[1]= d2;
        Dipendenti[2]= d3;
        Dipendenti[3]= d4;
        Dipendenti[4]= d5;
        Dipendenti[5]= d6;

        for (int i = 0; i < Dipendenti.length; i++) {
            System.out.println(Dipendenti[i].info());

        }
    }
}
