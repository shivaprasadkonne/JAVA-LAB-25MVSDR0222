class book {
    String bname;
    String bauthor;
    int price;

    book() {
        bname = "unknown";
        bauthor = "unknown";
        price = 0;
    }

    book(String n1, String a1, int p1) {
        bname = n1;
        bauthor = a1;
        price = p1;
    }
    book(String n2, String a2) {
        bname = n2;
        bauthor = a2;
        price = 0;
    }

    void display() {
        System.out.println("Book name: " + bname);
        System.out.println("Book author: " + bauthor);
        System.out.println("Book price: " + price);
        System.out.println("--------------------");
    }
}

class driver {
    public static void main(String[] args) {
        book b1 = new book();
        book b2 = new book("Python", "Author1", 100);
        book b3 = new book("Java", "Author2");

        b1.display();
        b2.display();
        b3.display();
    }
}