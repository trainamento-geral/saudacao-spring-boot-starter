package ao.sgul.libs.saudacao.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "sgul.saudacao")
public class SaudacaoProperties {

    private String prefixo = "Olá";

    public String getPrefixo() {
        return prefixo;
    }

    public void setPrefixo(String prefixo) {
        this.prefixo = prefixo;
    }
}
