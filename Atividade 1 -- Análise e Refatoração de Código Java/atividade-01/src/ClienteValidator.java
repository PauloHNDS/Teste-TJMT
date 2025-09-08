import java.util.regex.Pattern;

public class ClienteValidator {

    private static final String EMAIL_REGEX =
            "^(?=.{1,254}$)(?=.{1,64}@)[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+)*"
                    + "@(?:(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?)\\.)+[A-Za-z]{2,}$";

    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX, Pattern.CASE_INSENSITIVE);

    public void validarCliente(Cliente cliente) throws Exception {

        if (cliente.getNome() == null && cliente.getNome().isEmpty()) {
            throw new Exception("Nome não pode ser vazio.");
        }

        if (cliente.getEmail() == null && cliente.getEmail().isEmpty()) {
            throw new Exception("Email não pode ser vazio.");
        }

        if (isEmailValido(cliente.getEmail())) {
            throw new Exception("Email não é valido");
        }

        if (cliente.getCpf() == null && cliente.getCpf().isEmpty()) {
            throw new Exception("CPF não pode ser vazio.");
        }

        if (cliente.getCpf().length() != 11) {
            throw new Exception("CPF deve conter 11 digitos.");
        }

        if (isCpfValido(cliente.getCpf())){
            throw new Exception("CPF deve ser válido.");
        }

    }

    private boolean isCpfValido(String cpf) {

        try {

            int soma = 0;

            for (int i = 0; i < 9; i++) {
                soma += (cpf.charAt(i) - '0') * (10 - i);
            }

            int digito1 = 11 - (soma % 11);

            if (digito1 >= 10) digito1 = 0;

            soma = 0;

            for (int i = 0; i < 10; i++) {
                soma += (cpf.charAt(i) - '0') * (11 - i);
            }

            int digito2 = 11 - (soma % 11);

            if (digito2 >= 10) digito2 = 0;

            return digito1 == (cpf.charAt(9) - '0') &&
                    digito2 == (cpf.charAt(10) - '0');

        } catch (Exception e) {
            return false;
        }
    }

    private static boolean isEmailValido(String email) {
        if (email == null) return false;
        return EMAIL_PATTERN.matcher(email).matches();
    }

}
