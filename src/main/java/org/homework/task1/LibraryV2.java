package org.homework.task1;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Реализовать систему учета книг в библиотеке. У каждой книги есть название, автор и год издания.<p>
 * Необходимо создать список книг и выполнить следующие действия:<p>
 * 1. Обычный способ:<p>
 * - Найти все книги, написанные определенным автором(например, "John Doe").<p>
 * - Найти все книги, изданные после определенного года (например, 2010).<p>
 * - Найти все уникальные названия книг в библиотеке.<p>
 * 2. Использование лямбда-выражений:<p>
 * - Те же задачи, но с использованием лямбда-выражений
 * и Stream API для более компактного и выразительного кода.
 */
public class LibraryV2 {
    public static void main(String[] args) {
        Book book1 = new Book("Руслан и Людмила", "Александр Пушкин", 1820);
        List<Book> books = new ArrayList<>();
        books.add(new Book("Преступление и наказание", "Фёдор Достоевский", 1866));
        books.add(new Book("Евгений Онегин", "Александр Пушкин", 1833));
        books.add(new Book("Война и мир", "Лев Толстой", 1869));
        books.add(new Book("Мастер и Маргарита", "Михаил Булгаков", 1967));
        books.add(book1);

        // Поиск книг, написанных автором
        /*List<Book> authorBooks = new ArrayList<>();
        for (Book book : books) {
            if ("Лев Толстой".equals(book.getAuthor())) {
                authorBooks.add(book);
            }
        }
        System.out.println("Лев Толстой: " + authorBooks);
        */
        List<Book> authorBooks = books.stream()
                .filter(book -> "Александр Пушкин".equals(book.getAuthor())).toList();
        System.out.println("Александр Пушкин: " + authorBooks);
        Book book2 = authorBooks.get(0);
        System.out.println(book1.equals(book2));

        // Поиск книг, изданных после 1866
        /*List<Book> booksAfterYear = new ArrayList<>();
        for (Book book : books) {
            if (book.getYear() > 1866) {
                booksAfterYear.add(book);
            }
        }
        System.out.println("Книги после 1866: " + booksAfterYear);
        */
        List<Book> booksAfterYear = books.stream()
                .filter(book -> book.getYear() > 1830).toList();
        System.out.println("Книги после 1830: " + booksAfterYear);

        // Поиск уникальных названий книг в библиотеке
        /*
        List<String> uniqueTitles = new ArrayList<>();
        for (Book book : books) {
            if (!uniqueTitles.contains(book.getTitle())) {
                uniqueTitles.add(book.getTitle());
            }
        }
        System.out.println("Наименования книг: " + uniqueTitles);

         */
        List<String> uniqueAuthors = books.stream()
                .map(Book::getAuthor).distinct().toList();

        System.out.println("Уникальные авторы: " + uniqueAuthors);
    }
}

