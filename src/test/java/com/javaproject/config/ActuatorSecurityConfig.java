import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
public class ActuatorSecurityConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .authorizeRequests()
                .antMatchers("/actuator/prometheus").permitAll() // allow Prometheus endpoint
                .antMatchers("/actuator/**").authenticated()     // (optional) require auth for other actuator endpoints
                .anyRequest().permitAll()                        // adjust as needed for your app
            .and()
            .csrf().disable(); // Disable CSRF for simplicity (optional, but often needed for actuator)
    }
}