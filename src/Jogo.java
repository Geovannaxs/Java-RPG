public class Jogo {

    public static void main(String[] args) {

        Guerreiro guerreiro = new Guerreiro("Thor");
        Mago mago = new Mago("Merlin");
        Fada fada = new Fada("tinkerbell");

        System.out.println("⚔\uFE0F BATALHA INICIADA! ⚔\uFE0F ");

        while (guerreiro.estaVivo() || mago.estaVivo() || fada.estaVivo()) {

            guerreiro.atacar(mago);
            mago.mostrarStatus();
            fada.atacar(guerreiro);

            if (!mago.estaVivo()) break;

            mago.atacar(guerreiro);
            guerreiro.mostrarStatus();
            guerreiro.atacar(fada);
            fada.mostrarStatus();

            System.out.println("-----------------------");
        }

        System.out.println(" FIM DE JOGO! \uD83C\uDFC6");

    }
}
