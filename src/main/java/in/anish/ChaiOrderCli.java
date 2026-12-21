package in.anish;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ChaiOrderCli {
    public static void main(String[] args) throws IOException {
        String item = "masala chai";
        int quantity =2;

        System.out.println("order item : " +item);
        System.out.println("order quantity: " + quantity);
        System.out.println("Maven project is ready!");

        Properties properties = new Properties();
        try (InputStream inputStream =
                     ChaiOrderCli.class.getResourceAsStream("/application.properties")) {

            properties.load(inputStream);

        }
        System.out.println("Application props: "+ properties.getProperty("app.environment"));

        }
    }
