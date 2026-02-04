public class Main {
    public static void main(String[] args) {
        MyList list = new MyList(10);
        list.add(1);
        list.add(2);
        list.add(3);
        list.set(1,5);
        list.display();
        MyList list1 = new MyList(10);
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list.addAll(list1);
        list.addAllIndex(2,list1);
        list.display();
        StringList slist=new StringList(10);
        slist.add("A");
        slist.add("B");
        slist.add("C");
        slist.add("D");
        StringList slist1=new StringList(10);
        slist1.add("E");
        slist1.add("F");
        slist1.add("G");
        slist1.add("H");
       // slist.addAll(slist1);
        //slist.display();
        slist.addAllIndex(2,slist1);
        slist.display();
        slist.removeAll(slist1);
        slist.display();
    }
}
