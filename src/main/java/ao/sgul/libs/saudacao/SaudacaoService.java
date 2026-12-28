package ao.sgul.libs.saudacao;

import java.util.Objects;

public class SaudacaoService {

    private final String prefixo;

    public SaudacaoService(String prefixo) {
        this.prefixo = Objects.requireNonNull(prefixo, "prefixo").strip();
        if (this.prefixo.isBlank()) {
            throw new IllegalArgumentException("Prefixo não pode ser vazio");
        }
    }

    public String saudar(String nome) {
        String destinatario = nome == null || nome.isBlank()
                ? "amigo" : nome.strip();
        return prefixo + ", " + destinatario + "!";
    }
}
