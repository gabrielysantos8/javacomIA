package interfaceFuncional;

import java.util.List;
import java.util.function.Function;

public class Main {

    public static void main(String[] args){
        List<User> users = List.of(new User("Maria", 21), new User("Ana", 19),
                new User("João", 20), new User("Matheus", 17));
        // users.forEach(System.out::println);
        // printStringValue(User::name,users);
        // printStringValue(user -> String.valueOf(user.age()),users);
        printStringValue(Record::toString, users);

    }

    private static void printStringValue(Function<User, String> callback, List<User> users){
        users.forEach(u -> System.out.println(callback.apply(u)));
    }
}
