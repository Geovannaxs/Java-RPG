public class Dragao extends Personagem {

    public Dragao(String nome) {
        super(nome,200,70);
    }
    @Override
    public void atacar(Personagem inimigo) {
        System.out.println(getNome() + "enche o peito e libera uma rajada devastadora de energia elemental. \uD83D\uDD25");
        inimigo.vida -= 90;
    }
}