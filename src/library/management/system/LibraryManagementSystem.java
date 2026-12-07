package library.management.system;

import java.util.Scanner;

public class LibraryManagementSystem {

    public static void main(String[] args) {
        LibraryService service = new LibraryService();

        Scanner scanner = new Scanner(System.in);
        while (true) {

            System.out.print("===== Library Management System =====\n"
                    + "1. Add Book\n"
                    + "2. List Books\n"
                    + "3. Add Member\n"
                    + "4. List Members\n"
                    + "5. Borrow Book\n"
                    + "6. Return Book\n"
                    + "7. List Loans\n"
                    + "0. Exit\n"
                    + "Choose an option: "
            );
            int choice = scanner.nextInt();

            switch (choice) {
                case 1: {
                    System.out.print("Enter book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();

                    Book book = new Book(id, title, author, isbn, true);
                    service.addBook(book);
                    break;
                }
                case 2:
                    service.listBooks();
                    break;

                case 3: {
                    System.out.print("Enter member ID: ");
                    int memberId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter member Name: ");
                    String name = scanner.nextLine();
                    Member member = new Member(memberId, name);
                    service.addMember(member);
                    break;
                }
                case 4:
                    service.listMember();
                    break;

                case 5: {
                    System.out.print("Enter Member ID: ");
                    int memberId_ = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Book ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine();
                    Member member = service.findMemberById(memberId_);
                    if (member == null) {
                        System.out.println("Member not found");
                        break;
                    }
                    Book book = service.findBookById(bookId);
                    if (book == null) {
                        System.out.println("Book not found");
                        break;
                    }
                    if (member == null) {
                        System.out.println("Member not found");
                        break;
                    }
                    service.borrowBook(member, book);
                    break;

                }
                case 6:
                    System.out.println("Enter Book ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine();
                    Book book = service.findBookById(bookId);
                    if (book == null) {
                        System.out.println("Book not found! ");
                        break;
                    }
                    service.returnBook(book);
                    break;

                case 7:
                    service.listLoans();
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
                    break;

            }
        }
    }

}
