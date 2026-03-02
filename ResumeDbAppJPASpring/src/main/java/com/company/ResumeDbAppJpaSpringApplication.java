package com.company;

import com.company.entity.UserSkill;
import com.company.service.inter.UserServiceInter;
import com.company.service.inter.UserSkillServiceInter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;

@SpringBootApplication
//@EnableCaching
public class ResumeDbAppJpaSpringApplication {

//    @Autowired
//    @Qualifier("userDao")
//    private UserServiceInter userDao;
//
//    public static void main(String[] args) {
//        SpringApplication.run(ResumeDbAppJpaSpringApplication.class, args);
//    }
//
//    @Bean
//    public CommandLineRunner run() {
//        CommandLineRunner clr = new CommandLineRunner() {
//
//            @Override
//            public void run(String... args) throws Exception {
//                userDao.updateUser(null);
//            }
//        };
//        return clr;
//    }
    @Autowired
    private UserServiceInter serviceInter;
    @Autowired
    private UserSkillServiceInter userSkillServiceInter;

    public static void main(String[] args) {
        SpringApplication.run(ResumeDbAppJpaSpringApplication.class, args);
    }

    @Bean
    public CommandLineRunner run() {
        CommandLineRunner clr = new CommandLineRunner() {

            @Override
            public void run(String... args) throws Exception {
                List<UserSkill> list = userSkillServiceInter.getAllSkillByUserId(29);
                for (UserSkill us : list) {
                    System.out.println("skill= " + us.getSkill().getName() + ", power= " + us.getPower());
                }
            }
        };
        return clr;
    }
}
