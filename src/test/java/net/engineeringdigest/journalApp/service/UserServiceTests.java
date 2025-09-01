//package net.engineeringdigest.journalApp.service;
//
//import net.engineeringdigest.journalApp.entity.User;
//import net.engineeringdigest.journalApp.repository.UserRepository;
//import org.junit.jupiter.api.*;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.ArgumentsSource;
//import org.junit.jupiter.params.provider.CsvSource;
//import org.junit.jupiter.params.provider.ValueSource;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@SpringBootTest
//public class UserServiceTests {
//   @Autowired
//   private UserRepository userRepository;
//
//   @Autowired
//   private UserService userService;
//
////   @BeforeEach
////    @BeforeAll
////    @AfterAll
////    @AfterEach
////    @Disabled
//    @ParameterizedTest
////    @ValueSource(strings = {
////            "Chirag",
////            "Sayan",
////            "Rohan"
////    })
//    @ArgumentsSource(UserArgumentProvider.class)
//    public void testSaveNewUser(User user){
////       assertNotNull(userRepository.findByUserName(name));
//        assertTrue(userService.saveNewUser(user));
//    }
//    @Disabled
//    @ParameterizedTest
//    @CsvSource({
//            "1,1,2",
//            "2,10,12",
//            "3,3,6"
//    })
//    public void test(int a, int b, int expected){
//        assertEquals(expected, a+b);
//    }
//}
