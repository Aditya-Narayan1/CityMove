package ds;

public class HashNode {

    String key;
    Object value;
    HashNode next;

    public HashNode(String key,Object value){

        this.key = key;
        this.value = value;
        this.next = null;
    }
}