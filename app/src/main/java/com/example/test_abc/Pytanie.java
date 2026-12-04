package com.example.test_abc;

public class Pytanie {

    private String trescPytania;
    private String[] odpowiedzi;
    private int poprawnaodp;
    private boolean czypoprawnie;

    public Pytanie(String trescPytania, int poprawnaodp, String odpA , String odpB, String odpC, String odpD) {
        odpowiedzi = new String[] {
                odpA,
                odpB,
                odpC,
                odpD
        };
        this.trescPytania = trescPytania;
        this.poprawnaodp = poprawnaodp;
        czypoprawnie = false;
    }

    public void setCzypoprawnie(boolean czypoprawnie) {
        this.czypoprawnie = czypoprawnie;
    }

    public String getTrescPytania() {
        return trescPytania;
    }

    public String[] getOdpowiedzi() {
        return odpowiedzi;
    }

    public int getPoprawnaodp() {
        return poprawnaodp;
    }

    public boolean isCzypoprawnie() {
        return czypoprawnie;
    }
}
