package net.reluxa.myfarm.rest.server.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * This class provides a {@link WebMvcConfigurer} for the {@link WebInterceptor}.
 *
 * @author Nico_ND1
 */
@Configuration
@EnableRetry
public class SpringConfig {
  private final WebInterceptor webInterceptor;

  public SpringConfig(WebInterceptor webInterceptor) {
    this.webInterceptor = webInterceptor;
  }

  @Bean
  public WebMvcConfigurer webConfig() {
    return new WebMvcConfigurer() {
      @Override
      public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(SpringConfig.this.webInterceptor);
      }
    };
  }
}
