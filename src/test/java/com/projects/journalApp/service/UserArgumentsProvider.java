//package com.projects.journalApp.service;
//
//import com.projects.journalApp.entity.User;
//import org.junit.jupiter.api.extension.ExtensionContext;
//import org.junit.jupiter.params.provider.Arguments;
//import org.junit.jupiter.params.provider.ArgumentsProvider;
//
//import java.util.stream.Stream;
//
//public class UserArgumentsProvider implements ArgumentsProvider {
//
//    @Override
//    public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception{
//        User user1 = new User();
//        user1.setUserName("shivam");
//        user1.setPassword("Heyya");
//
//        User user2 = new User();
//        user2.setUserName("kiara");
//
//        return Stream.of(
//                Arguments.of(user1),
//                Arguments.of(user2)
//        );
//    }
//}
