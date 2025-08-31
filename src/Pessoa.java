public class Pessoa {
    String nome;
    short anoDeNascimento;
    byte peso;
    float altura;

    public float IMC(){
        return  (peso/(altura*altura));
    }

    public byte idade(){
        return (byte)(2025 - anoDeNascimento);

    }

    public short agua(){
        return (short) ((short)(35 * peso));
    }

    public void mostrar(){
        System.out.printf(
                "Olá, %s. O seu IMC é %.2f kg/m². Você tem %d anos e deve beber %d ml de água por dia%n",
                nome, IMC(), idade(), agua()
        );
    }
}
