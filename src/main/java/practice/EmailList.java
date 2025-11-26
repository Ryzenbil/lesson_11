package practice;

import java.util.*;


public class EmailList {

    private ArrayList<String> emailList =  new ArrayList<>();
    private TreeSet<String> sortedEmailList  = new TreeSet<>();

    String alphabet = "[A-Za-z]+@[A-Za-z]+\\.[a-z]+";

    public void add(String email) {
        // TODO: валидный формат email добавляется, email это строка, она быть может любой
        // принять решение добавлять аргумент email или нет должен этот метод
        email = email.toLowerCase();

        if (email.matches(alphabet)) {
            sortedEmailList.add(email);
        } else {
            System.out.println("Неверный формат email");
        }
    }

    public List<String> getSortedEmails() {
        // TODO: возвращается сортированный список электронных адресов в алфавитном порядке

        emailList.clear();
        emailList.addAll(sortedEmailList);
        return emailList;
    }
}