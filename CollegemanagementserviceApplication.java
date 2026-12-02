
package com.vcube.Collegemanagementservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(
    basePackages = "com.vcube.CollegemanagementserviceRepo"
)
public class CollegemanagementserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(
            CollegemanagementserviceApplication.class, args);
    }
}
