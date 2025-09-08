public class ClienteService {

    private ClienteValidator clienteValidator;

    public ClienteService(ClienteValidator clienteValidator) {
        this.clienteValidator = clienteValidator;
    }

    public void salvarCliente(Cliente cliente) throws Exception {

        try  {

            System.out.println("iniciando processo para salvar cliente.");

            this.clienteValidator.validarCliente(cliente);

            System.out.println("cliente salvo com sucesso.");

        } catch (Exception exception) {

            System.out.println("Erro ao salvar cliente, motivo:".concat(exception.getMessage()));

            throw new Exception("Não foi possivel salvar cliente,".concat(exception.getMessage()));

        }
    }

}
