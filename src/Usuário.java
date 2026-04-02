public class Usuário {
    public static void main(String[] args) throws Exception {
        SmartTV smartTV = new SmartTV();

        smartTV.diminuirVolume();
        smartTV.diminuirVolume();
        smartTV.diminuirVolume();
        smartTV.aumentarVolume();

        System.out.println("Canal atual: " + smartTV.canal);

        smartTV.mudarCanal(13);
        
        System.out.println("Canal atual: " + smartTV.canal);
        
        System.out.println("A TV está ligada? " + smartTV.ligada);
        
        System.out.println("Volume atual: " + smartTV.volume);

       smartTV.ligada = true;
        System.out.println("A TV está ligada ? -> Novo Status " + smartTV.ligada);

       /* smartTV.canal = 7;
        System.out.println("Canal atual: " + smartTV.canal);

        smartTV.volume = 35;
        System.out.println("Volume atual: " + smartTV.volume);*/
    }
}
