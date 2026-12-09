void main() {
Book b = new Book("Java Basic", 149.99,"Abdulaziz");

    System.out.println("The Book Title: "+b.getName());
    System.out.println("The Book Price: "+b.getPrice()+" SAR");
    System.out.println("The Book Author:"+b.getAuthor());
    System.out.println("The New Price: "+(b.getPrice()-b.getDiscount())+" SAR");

    System.out.println();

Movie m = new Movie();

m.setName("The Hunger Games");
m.setPrice(150.00);
m.setDirector("Gary Ross");

    System.out.println("The Movie Name: "+m.getName());
    System.out.println("The Movie Price: "+m.getPrice());
    System.out.println("The Director Name: "+m.getDirector());
    System.out.println("The Discount : -"+m.getDiscount()+" SAR ");
    System.out.println("The New Price: " +( m.getPrice() - m.getDiscount()) + " SAR ");
}
