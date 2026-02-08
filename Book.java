package O_EXERCISE1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Book {

    private String bookID;
    private String publisher;
    private Date enTryDate;
    private double unitPrice;
    private double quantity;

    public Book() {
    }

    public Book(String bookID, String publisher, Date enTryDate, double unitPrice, double quantity) {
        this.bookID = bookID;
        this.publisher = publisher;
        this.enTryDate = enTryDate;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getBookID() {
        return bookID;
    }

    public void setBookID(String bookID) {
        this.bookID = bookID;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public Date getEnTryDate() {
        return enTryDate;
    }

    public void setEnTryDate(Date enTryDate) {
        this.enTryDate = enTryDate;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public void addBook() {
        try {
            Scanner cn = new Scanner(System.in);
            System.out.println("Enter BookID: ");
            setBookID(cn.nextLine());
            System.out.println("Enter publisher: ");
            setPublisher(cn.nextLine());
            System.out.println("Enter price: ");
            setUnitPrice(cn.nextDouble());
            System.out.println("Enter quantity: ");
            setQuantity(cn.nextDouble());
            cn.nextLine();
            SimpleDateFormat spd = new SimpleDateFormat("dd/mm/yyyy");
            System.out.println("Enter EnTryDate: ");
            String enTryDate = cn.nextLine();
            setEnTryDate(spd.parse(enTryDate));
        } catch (ParseException x) {
            System.out.println(x);
        }
    }

    public void updateBook(String ud) {
        if (this.bookID.equals(ud)) {
            try {
                Scanner cn = new Scanner(System.in);
                System.out.print("Enter publisher: ");
                setPublisher(cn.nextLine());
                System.out.print("Enter price: ");
                setUnitPrice(cn.nextDouble());
                System.out.print("Enter quantity: ");
                setQuantity(cn.nextDouble());
                cn.nextLine();
                SimpleDateFormat spd = new SimpleDateFormat("dd/MM/yyyy");
                System.out.print("Enter entryDate: ");
                String entryDate = cn.nextLine();
                setEnTryDate(spd.parse(entryDate));
            } catch (ParseException z) {
                System.out.println(z);
            }
        }
    }

    public void displayBook() {
        SimpleDateFormat spd = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("ID: " + getBookID() + ", publisher: " + getPublisher() + ",entryDate: "
                + spd.format(enTryDate) + ", unitPrice: "
                + getUnitPrice() + ", quantity: " + getQuantity());
    }
}
