
package com.soit.libraryinventory.controller;

import com.soit.libraryinventory.entity.Book;
import com.soit.libraryinventory.service.BookService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/Books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // READ: Display all books
    @GetMapping("/book")
    public String listBooks(Model model) {

        List<Book> books = bookService.findAll();

        model.addAttribute("books", books);

        return "list-books";
    }

    // CREATE: Open Add Book form
    @GetMapping("/viewAddForm")
    public String viewAddForm(Model model) {

        Book book = new Book();

        model.addAttribute("book", book);

        return "book-form";
    }

    // UPDATE: Open Edit Book form
    @GetMapping("/viewUpdateForm")
    public String viewUpdateForm(
            @RequestParam("bookId") int bookId,
            Model model) {

        Book book = bookService.findById(bookId);

        model.addAttribute("book", book);

        return "book-form";
    }

    // CREATE / UPDATE: Save book
    @PostMapping("/save")
    public String saveBook(
            @ModelAttribute("book") Book book,
            RedirectAttributes redirectAttributes) {

        bookService.save(book);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Book saved successfully!"
        );

        return "redirect:/Books/book";
    }

    // DELETE: Remove an existing book
    @PostMapping("/delete")
    public String deleteBook(
            @RequestParam("bookId") int bookId,
            RedirectAttributes redirectAttributes) {

        bookService.deleteById(bookId);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Book deleted successfully!"
        );

        return "redirect:/Books/book";
    }
}


