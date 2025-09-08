public class Main {
    public static void main(String[] args) {


        Cliente cliente01 = new Cliente(); // cliente válido
        cliente01.setNome("Paulo Henrique");
        cliente01.setCpf("90556879015");
        cliente01.setEmail("paulo@gmail.com");
        cliente01.setTelefone(null);

        Cliente cliente02 = new Cliente(); // cliente invalido
        cliente02.setNome("Amanda Silva");
        cliente02.setCpf("15471245784"); // o cpf está errado
        cliente02.setEmail("amanda.silva@gmail.com");
        cliente02.setTelefone(null);

        Cliente cliente03 = new Cliente(); // cliente invalido
        cliente03.setNome("Pedro Jorge");
        cliente03.setCpf("60685674002");
        cliente03.setEmail("pedro..jorge@gmail.com"); // o email possui 2 pontos seguidos não sendo aceito em email.
        cliente03.setTelefone(null);

        Cliente cliente04 = new Cliente(); // cliente valido
        cliente04.setNome("Hugo Souza");
        cliente04.setCpf("01809436001");
        cliente04.setEmail("hugo.souza@gmail.com");
        cliente04.setTelefone("11789523457");


        ClienteService clienteService = new ClienteService(new ClienteValidator());

        try {
            clienteService.salvarCliente(cliente01);
        } catch (Exception exception) {
            System.out.println(exception.getMessage());
        }

        try {
            clienteService.salvarCliente(cliente02);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            clienteService.salvarCliente(cliente03);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            clienteService.salvarCliente(cliente04);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

}