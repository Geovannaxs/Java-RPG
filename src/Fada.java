public class Fada extends Personagem
{
    public Fada(String nome) {
        super(nome,110,20);
    }
    @Override
    public void atacar(Personagem inimigo) {
        System.out.println(getNome() + "joga um brilho cintilante no ar que envolve os inimigos. \uD83D\uDD25");
        inimigo.vida -= 60;
    }
}

