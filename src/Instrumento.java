public abstract class Instrumento {
    protected String Som;

    public Instrumento (String Som){
        this.Som = Som;
    }


    public void emtirSom(){
        System.out.println(Som);
    }
}