package br.gov.rj.pcapacitacao.config.info;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;

@Component
public class ActuatorInfoConfig implements InfoContributor {
	
	@Value("${info.application.name}")
	protected String appName;
	
	@Value("${info.application.version}")
	protected String appVersion;
	
	@Value("${info.application.description}")
	protected String appDescription;
	
    @Override
    public void contribute(Info.Builder builder) {
        builder.withDetail("version", appVersion).withDetail("appName", appName).withDetail("description", appDescription);
        
    }
}
