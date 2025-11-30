public class main {
    public static void main(String[] args) {
        Date d = new Date(13, 9, 2008);
        System.out.println(d.toString());
        System.out.println("_______________");

        Author legendainfo = new Author("Dima","Kushnir", d);
        System.out.println(legendainfo.toString());
        System.out.println("_______________");

        Date InterestingBookDate = new Date(13, 9, 2077);
        Publication InterestingBook = new Publication("Interesting book", "Science", InterestingBookDate);
        System.out.println(InterestingBook.toString());
        System.out.println("_______________");

        SelfPublishedAuthor selfPublishedAuthor = new SelfPublishedAuthor("Interesting book", "Science",InterestingBookDate, "Wattpad", "ChitayTYT.com" );
        selfPublishedAuthor.printWarning();
        System.out.println(selfPublishedAuthor.toString());
        System.out.println("_______________");

        InternationalAuthor internationalAuthor = new InternationalAuthor("Not Interesting book", "FICTION",InterestingBookDate, "Sweden", "English" );
        System.out.println(internationalAuthor.toString());
        System.out.println("_______________");



        Book    interestingbook = new Book(BookGenre.SCIENCE, legendainfo);
        System.out.println(interestingbook.toString());
    }
}
