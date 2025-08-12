package com.fdmgroup.userapi;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fdmgroup.userapi.model.User;
import com.fdmgroup.userapi.repository.UserRepository;

@Configuration
public class LoadDatabase {
    private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);

    @Bean
    CommandLineRunner initDatavase(UserRepository userRepo) {
        return args -> {
            List<User> usersToPersist = new ArrayList<User>();
            usersToPersist.add(new User("AWolf", "Aiden Wolf", "awolf@mail.com", 789876587));
            usersToPersist.add(new User("CPetersen", "Charlie Petersen", "cpetersen@mail.com", 798124356));
            usersToPersist.add(new User("DNash", "Damian Nash", "dnash@yahoo.co.uk", 678876521));
            usersToPersist.add(new User("MSlater", "Macy Slater", "mslater@aol.com", 778734323));
            usersToPersist.add(new User("WRobinson", "Willie Robinson", "wrobinson@outlook.com", 556766532));
            usersToPersist.add(new User("MRoth", "Macie Roth", "mroth@gmail.com", 765894534));
            usersToPersist.add(new User("AKim", "Amy Kim", "amy.kim@yahoo.co.uk", 765543456));
            usersToPersist.add(new User("CMullen", "Constance Mullen", "constance.mu12@gmail.com", 776787655));
            usersToPersist.add(new User("ETerry", "Emmie Terry", "just-emile-terry98@aul.com", 798986756));
            usersToPersist.add(new User("FRosario", "Faisal Rosario", "frosario@", 072453412));
            
            System.out.println("===============================================");
            System.out.println("==============Preloading database==============");
            System.out.println("===============================================");

            usersToPersist
                .forEach(user -> {
                    userRepo.save(user);
                });

            userRepo
                .findAll()
                .forEach(user -> {
                    log.info("Preloaded user: " + user);
                });

            log.info(userRepo.findAll().size() + " Users preloaded in database.");
        
        };
    }
}
