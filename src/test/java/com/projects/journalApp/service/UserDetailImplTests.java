//package com.projects.journalApp.service;
//
//import com.projects.journalApp.entity.User;
//import com.projects.journalApp.repository.UserRepository;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.ArgumentMatchers;
//import static org.mockito.Mockito.when;
//
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.util.Arrays;
//
//public class UserDetailImplTests {
//
//    @InjectMocks
//    private UserDetailServiceImpl userDetailService;
//
//    @Mock
//    private UserRepository userRepository;
//
//    @BeforeEach
//    void setup(){
//        MockitoAnnotations.initMocks(this);
//    }
//
//    @Test
//    void loadUsernameTest(){
//        User user = new User();
//        user.setUserName("ram");
//        user.setPassword("Ram@123");
//        user.setRoles(Arrays.asList("USER"));
//        when(userRepository.findByUserName(ArgumentMatchers.anyString())).thenReturn(user);
//        UserDetails userFetched = userDetailService.loadUserByUsername("ram");
//        Assertions.assertNotNull(userFetched);
//    }
//}
