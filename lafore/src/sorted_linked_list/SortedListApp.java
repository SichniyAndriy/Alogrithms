package sorted_linked_list;

public class SortedListApp {
    public static void main(String[] args) {
        SortedLinkedList<Long> mylist = new SortedLinkedList<Long>();
        mylist.insert( 154L );
        mylist.insert( 100L );
        mylist.insert( 120L );
        mylist.insert( 200L );
        mylist.insert( 170L );
        System.out.println( mylist.showList() );
        mylist.insert( 160L );
        mylist.insert( 80L );
        mylist.insert( 180L );
        mylist.insert( 175L );
        mylist.insert( 150L );
        System.out.println( mylist.showList() );
        mylist.delete(200L);
        System.out.println( mylist.showList() );
        mylist.delete(140L);
        System.out.println( mylist.showList() );
        mylist.delete(80L);
        System.out.println( mylist.showList() );
    }
}
