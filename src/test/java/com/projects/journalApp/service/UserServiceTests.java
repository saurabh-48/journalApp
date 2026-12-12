//package com.projects.journalApp.service;
//
//import com.projects.journalApp.entity.User;
//import com.projects.journalApp.repository.UserRepository;
//import org.junit.jupiter.api.Disabled;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.ArgumentsSource;
//import org.junit.jupiter.params.provider.CsvSource;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@SpringBootTest
//public class UserServiceTests {
//
//    @Autowired
//    UserRepository userRepository;
//
//    @Autowired
//    UserService userService;
//
//    @ParameterizedTest
//    @CsvSource({
//            "ram",
//            "shikha",
//            "saurabh_12"
//    })
//    public void testFindByUserName(String name){
//        assertNotNull(userRepository.findByUserName(name));
//    }
//
//    @ParameterizedTest
//    @ArgumentsSource(UserArgumentsProvider.class)
//    public void saveNewUser(User user){
//        assertNotNull(userService.saveNewUser(user));
//    }
//
//    @ParameterizedTest
//    @CsvSource({
//            "1, 2, 3",
//            "4, 5, 8",
//            "5, 6, 11"
//    })
//    public void test(int a, int b, int expected){
//        assertEquals(expected, a + b);
//
//    }
//}
