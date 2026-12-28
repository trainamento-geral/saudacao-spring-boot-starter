package ao.sgul.libs.saudacao.config;

import ao.sgul.libs.saudacao.SaudacaoService;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(SaudacaoProperties.class)
public class SaudacaoAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(SaudacaoService.class)
    public SaudacaoService saudacaoService(SaudacaoProperties properties) {
        return new SaudacaoService(properties.getPrefixo());
    }
}
