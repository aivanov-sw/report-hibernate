package org.example.reporthibernate;

import org.springframework.boot.SpringApplication;

public class TestReportHibernateApplication {

    public static void main(String[] args) {
        SpringApplication.from(ReportHibernateApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
