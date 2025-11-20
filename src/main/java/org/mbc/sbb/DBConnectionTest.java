package org.mbc.sbb;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;

@Component
public class DBConnectionTest implements CommandLineRunner {
    @Autowired
    private DataSource ds;

    @Override
    public void run(String... args) throws Exception{
        try(Connection connection = ds.getConnection()){
            System.out.println("DB connected!");
            System.out.println("DB URL : " + connection.getMetaData().getURL());
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
