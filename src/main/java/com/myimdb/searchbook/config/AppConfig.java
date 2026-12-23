package com.myimdb.searchbook.config;

//import com.myimdb.searchbook.model.User;
import com.myimdb.searchbook.model.NewTypeOfBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

//    @Bean
//    public User createUser()
//    {
////        System.out.println("Creating User");
//        return new User("Dev",1);
//    }

    @Bean
    @ConditionalOnProperty(
            prefix="keyP1",
            value="keyP2",
            havingValue = "MongoDB",
            matchIfMissing = true
    )
    public NewTypeOfBean getNewTypeOfBean() {
        return new NewTypeOfBean();
    }
}
