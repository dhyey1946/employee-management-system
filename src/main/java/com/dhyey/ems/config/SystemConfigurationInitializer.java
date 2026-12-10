
package com.dhyey.ems.config;

import com.dhyey.ems.entity.SystemConfiguration;
import com.dhyey.ems.repository.SystemConfigurationRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
//aa code e check kare je if repo exist karti hoy to singup karvanu, otherwise nai
@Component
public class SystemConfigurationInitializer
        implements CommandLineRunner {

    private final SystemConfigurationRepository repository;

    public SystemConfigurationInitializer(
            SystemConfigurationRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        if (!repository.existsById(1L)) {

            SystemConfiguration configuration =
                    new SystemConfiguration(1L, false);

            repository.save(configuration);

            System.out.println(
                    "EMS initial setup is required."
            );

        } else {

            System.out.println(
                    "EMS setup status loaded."
            );
        }
    }
}
