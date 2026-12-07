package library.management.system;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class LibraryService {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();
    private ArrayList<Loan> loans = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    void addBook(Book book) {
        
        books.add(book);
        
    }

    void listBooks() {
        for (Book book : books) {
            System.out.println("Title     : " + book.getTitle());
            System.out.println("Author    : " + book.getAuthor());
            System.out.println("ID        : " + book.getId());
            System.out.println("ISBN      : " + book.getISBN());
            System.out.println("Available : " + book.isAvailable());
            System.out.println("----------------------------------------");
        }
    }

    Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }

        }
        return null;
    }

    void deleteBook(int id) {
        Book foundBook = findBookById(id);
        if (foundBook != null) {
            books.remove(foundBook);
            System.out.println("Book deleted successfully.");

        } else {
            System.out.println("Book not found.");
        }

    }

    void addMember(Member member) {
        members.add(member);

    }

      void listMember() {
    for (Member member : members) {
        System.out.println("ID   : " + member.getId());
        System.out.println("Name : " + member.getName());
        System.out.println("----------------------------------------");
    }
}


    Member findMemberById(int id) {
        for (Member member : members) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;

    }

    void deleteMember(int id) {
        Member foundMember = findMemberById(id);
        if (foundMember != null) {
            members.remove(foundMember);
            System.out.println("Member got reomved successfully. ");

        } else {
            System.out.println("Member not found! ");

        }

    }

    void borrowBook(Member member, Book book) {
        Member foundMember = findMemberById(member.getId());
        if (foundMember == null) {
            System.out.println("Member not found");
            return;

        }
        for (Loan loan : loans) {
            if (loan.getBook().getId() == book.getId() && loan.getReturnDate() == null) {
                System.out.println("Book already borrowed");
                return;

            }

        }

        Loan newLoan = new Loan(1, foundMember, book, LocalDate.now(), null);
        loans.add(newLoan);
        System.out.println("Loan added successfully!");
        book.setAvailable(false);

    }

    void listLoans() {
        for (Loan loan : loans) {
            System.out.println("Loan ID: " + loan.getId());
            System.out.println("Member ID: " + loan.getMember().getId());
            System.out.println("Member Name: " + loan.getMember().getName());
            System.out.println("Book: " + loan.getBook().getTitle());
            System.out.println("Loan Date: " + loan.getLoanDate());
            System.out.println("Return Date: " + loan.getReturnDate());
        }

    }

    void returnBook(Book book) {
        for (Loan loan : loans) {
            if (loan.getBook().getId() == book.getId() && loan.getReturnDate() == null) {
                 
                    loan.setReturnDate(LocalDate.now());
                    book.setAvailable(true);
                    System.out.println("The book seccssfully retured");
                    return;

                } else {
                    System.out.println("book has already been returned.");

                }

            }
          System.out.println("No loan found for this book.");

        }
      
    }


