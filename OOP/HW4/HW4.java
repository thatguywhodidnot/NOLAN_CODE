import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;

//HW4 - Nolan Milligan - COP3330

public class HW4{

    //search function for the end of the program
    public static void search_book(ArrayList<Book> bookList){
        String userOption, userChoice;
        int lbooks_found = 0, bbooks_found = 0;
        //this int array will hold the indexes o objects that match search 
        ArrayList<Integer> found_indexes = new ArrayList<Integer>();
        System.out.println("Search by isbn, author or title? ");

        while(true){
            userOption = (new Scanner(System.in).nextLine()).toLowerCase(); 

            //if author is chosen, user input is compared against first thrre letters of getauthor return value

            if(userOption.equalsIgnoreCase("author")){
                System.out.println("Enter the first three letters of the author:");
                userChoice = (new Scanner(System.in).nextLine()).toLowerCase();
                
                for(int i = 0; i < bookList.size(); i++){
                    Book book = bookList.get(i);
                    String author = book.getAuthor();
                    //first three of author are compared made into a substring and compared to user input
                    if(author.substring(0, 3).equalsIgnoreCase(userChoice)){
                        //check which type of child the match is and increment proper counter
                        if(book instanceof LibraryBook){lbooks_found++;};
                        if(book instanceof BookstoreBook){bbooks_found++;};
                        found_indexes.add(i);
                    }
                }
                break;
            }   
            //other inputs are checked similarly
            else if(userOption.equalsIgnoreCase("isbn")){
                System.out.println("Enter the isbn of the book:");
                userChoice = (new Scanner(System.in).nextLine()).toLowerCase();

                for(int i = 0; i < bookList.size(); i++){
                    Book book = bookList.get(i);
                    if(book.getIsbn().equalsIgnoreCase(userChoice)){
                        if(book instanceof LibraryBook){lbooks_found++;};
                        if(book instanceof BookstoreBook){bbooks_found++;};
                        found_indexes.add(i);
                    }
                }
                break;
            }
            else if(userOption.equalsIgnoreCase("title")){
                System.out.println("Enter the title of the book:");
                userChoice = (new Scanner(System.in).nextLine()).toLowerCase();

                for(int i = 0; i < bookList.size(); i++){
                    Book book = bookList.get(i);
                    if(book.getTitle().equalsIgnoreCase(userChoice)){
                        if(book instanceof LibraryBook){lbooks_found++;};
                        if(book instanceof BookstoreBook){bbooks_found++;};
                        found_indexes.add(i);
                    }
                }
                break;
            }
            else{
                System.out.println("Oops! That’s not a valid entry. Please try again: ");
            }
        }   
        System.out.println("We found "+lbooks_found+" Library Book(s) "+"and "+bbooks_found+" Book Store Book(s):");

        for(int i=0; i<(found_indexes.size()); i++){
            System.out.println(bookList.get(found_indexes.get(i)));
        }
    }

    //function to print all currently mad books split by child type
    public static void print_Books(ArrayList<Book> bookList, int lbook_count, int bbook_count){
        System.out.println("\nSure!\n" + "Here are all the books you entered…\n");
        //for each book in booklist array check instance type and print 
        //lbooks and bbokks print in two seperate lists
        System.out.println("Library Books (" + lbook_count + ")");
        for (Book book : bookList) {
            if (book instanceof LibraryBook) {
                System.out.println(book);
            }
        }

        System.out.println("_ _ _ _");

        System.out.println("Bookstore Books (" + bbook_count + ")");
        for (Book book : bookList) {
            if (book instanceof BookstoreBook) {
                System.out.println(book);
            }
        }

        System.out.println("_ _ _ _");
    }

    public static void main(String[] args){
        
        String currentBookInfo, currentBookType, userOption;
        int bookCount = 0, BBcount = 0, LBcount = 0;
        ArrayList<Book> bookList = new ArrayList<>();

        //this string array will be passed to lbook instances
        //key will be assigned by index conversion to letter in array
        String[] Subjects = {"GENERAL",
        "PHILOSOPHY", "RELIGION",
        "WORLD HISTORY", "HISTORY OF THE AMERICAS",
        "GEOGRAPHY", "ANTHROPOLOGY",
        "SOCIAL SCIENCES", "INTERNET", 
        "POLITICAL SCIENCE", "LAW",
        "EDUCATION", "MUSIC",
        "FINE ARTS", "LANGUAGE",
        "SCIENCE", "MEDICINE",
        "AGRICULTURE", "TECHNOLOGY", "MILITARY"};

        while(true){
            //main loop for creating books
            System.out.println("Would you like to create a book object? (yes/no): ");
            userOption =  (new Scanner(System.in).nextLine()).toLowerCase();
            //if yes check book typ with parent object method and then create proper instance
            //upon creation of child book object its contructor will run  
            if(userOption.equals("yes")){
                System.out.println("Enter the author, title and the isbn of the book separated by /:");
                currentBookInfo = (new Scanner(System.in).nextLine()).toLowerCase();
                while(true){
                    currentBookType = Book.getBookType();
                    if(currentBookType.equals("bb")){
                        System.out.println("Got it!");
                        bookList.add(new BookstoreBook(currentBookInfo));
                        BBcount++; bookCount++;
                        break;
                    }
                    else if(currentBookType.equals("lb")){
                        System.out.println("Got it!");
                        bookList.add(new LibraryBook(currentBookInfo, Subjects));
                        LBcount++; bookCount++;
                        break;
                    }
                    else{
                        System.out.println("Oops! That’s not a valid entry. Please try again: ");
                    }
                }
            }
            //if no is input move on to giving the current books made and prompting for search
            else if(userOption.equals("no")){
                print_Books(bookList, LBcount, BBcount);
                break;
            }
            else{
                System.out.println("Oops! That’s not a valid entry. Please try again: ");
            }
        }
        //check if any books are actually made to search through
        //if there are books ask if want to leave program or search for books
        if(bookCount != 0){
            System.out.println("Would like to search for a book? (yes/no): ");
            while(true){
                userOption = (new Scanner(System.in).nextLine()).toLowerCase();
            
                if(userOption.equalsIgnoreCase("yes")){
                    search_book(bookList);
                    break;
                }
                else if(userOption.equalsIgnoreCase("no")){
                    System.out.println("Ok Bye");
                    break;
                }
                else{
                    System.out.println("Oops! That’s not a valid entry. Please try again: ");
                }
            }
        }
    }
}

//parent class
abstract class Book{
    private String author, title, isbn;

    public static String getBookType(){
        
        System.out.println("Now, tell me if it is a bookstore book or a library book (enter BB for bookstore book or LB for library book): ");
        return (new Scanner(System.in).nextLine()).toLowerCase();
    }
    public String getAuthor(){return author;}
    public void setAuthor(String author){this.author = author;}

    public String getTitle(){return title;}
    public void setTitle(String title){this.title = title;}

    public String getIsbn(){return isbn;}
    public void setIsbn(String isbn){this.isbn = isbn;}

    @Override
    
    public String toString() {
        return (isbn + "-" + title + " by " + author);
    }
}

class BookstoreBook extends Book{
    private double price, saleRate;
    private boolean onSale;

    //constructor will assign variables based off of the given info string 
    //remaining variables are obtained through user input loops
    public BookstoreBook(String bookInfo){
        String[] splitInfo = bookInfo.split("/");
        setAuthor(splitInfo[0].toUpperCase());
        setTitle(splitInfo[1].toUpperCase());
        setIsbn(splitInfo[2].toUpperCase());

        System.out.println("Enter the list price of " + getTitle().toUpperCase() +" by " + getAuthor().toUpperCase() +": ");
        price = (new Scanner(System.in).nextDouble());

        String temp_ans, temp_percent;
        System.out.println("Is it on sale? (yes/no): ");
        while(true){
            temp_ans = (new Scanner(System.in).nextLine().toLowerCase());

            if(temp_ans.equals("yes")){
                onSale = true; 
                System.out.println("Deduction percentage: ");
                temp_percent = (new Scanner(System.in).nextLine()); 
                //parse double method is used to pull percentage from string input
                saleRate = (Double.parseDouble(temp_percent.replace("%", "")))/100;
                break;
            }
            if(temp_ans.equals("no")){
                onSale = false; break;
            }
            else{
                System.out.println("Oops! That’s not a valid entry. Please try again: ");
            }
        }
        System.out.println("Here is your bookstore book information\n");
        System.out.println(this.toString());
    }
    
    @Override
    public String toString() {
        if(onSale == true){
            return super.toString() + "-$" + price + " listed for $" + (price * (1-saleRate));
        }
        return super.toString() + ", $" + price;
    }
}

class LibraryBook extends Book{
    private String Subject, callNumber;
    //call number format = <subject code>.<floor number>.<first three author>.<last char of isbn>
    private String floor_num, author_name; 
    private char subject_code, isbn_char;

    //similar to bbook constructor
    public LibraryBook(String bookInfo, String[] Subjects){
        String[] splitInfo = bookInfo.split("/");
        setAuthor(splitInfo[0].toUpperCase());
        setTitle(splitInfo[1].toUpperCase());
        setIsbn(splitInfo[2].toUpperCase());

        System.out.println("What's the subject: ");

        int index = 0; boolean match = false;
        while(true){
            Subject = (new Scanner(System.in).nextLine().toLowerCase());
            //alternative would be a dictionary of some kind but I used a conversion method of integers(indexs) to letter characters
            for(index = 0; index < Subjects.length; index++){
                if(Subjects[index].equalsIgnoreCase(Subject)){
                    subject_code = (char)('A'+index);
                    match = true;
                    break;
                }
            }
            if(match){
                if (subject_code >= 'O') subject_code++;
                break;
            }
            System.out.println("Oops! That’s not a valid entry. Please try again: ");

        }

        Random random = new Random();
        floor_num = String.valueOf(random.nextInt(1, 16));
        //floor number needs to be two digits so if it is only one 0 is appended
        if(floor_num.length()< 2){
            floor_num = '0' + floor_num;
        }

        author_name = getAuthor().substring(0, 3);

        isbn_char = getIsbn().charAt(getIsbn().length() - 1);

        callNumber = subject_code + "." + floor_num + "." + author_name + "." + isbn_char;
        
        System.out.println("Here is your library book information\n");
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return (super.toString() + "-" + callNumber);
    }
}