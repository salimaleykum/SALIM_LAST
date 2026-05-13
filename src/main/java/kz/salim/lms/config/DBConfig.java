package kz.salim.lms.config;

import com.mysql.cj.callback.MysqlCallback;
import com.mysql.cj.jdbc.MysqlDataSource;
import kz.salim.lms.property.DBProperty;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
@RequiredArgsConstructor
public class DBConfig {
    private final DBProperty dbProperty;

    @Bean
    public DataSource dataSource() {
        MysqlDataSource dataSource = new MysqlDataSource();
        dataSource.setURL(dbProperty.getUrl());
        dataSource.setUser(dbProperty.getUsername());
        dataSource.setPassword(dbProperty.getPassword());
        return dataSource;
    }
}
