package ds;

public class CustomHashTable {

    HashNode[] table;
    int capacity;

    public CustomHashTable(int capacity){

        this.capacity = capacity;
        table = new HashNode[capacity];
    }

    private int hash(String key){

        return Math.abs(key.hashCode()) % capacity;
    }

    public void put(String key,Object value){

        int index = hash(key);

        HashNode node = table[index];

        while(node != null){

            if(node.key.equals(key)){

                node.value = value;
                return;
            }

            node = node.next;
        }

        HashNode newNode = new HashNode(key,value);

        newNode.next = table[index];

        table[index] = newNode;
    }

    public Object get(String key){

        int index = hash(key);

        HashNode node = table[index];

        while(node != null){

            if(node.key.equals(key))
                return node.value;

            node = node.next;
        }

        return null;
    }

    public void printTable(){

        for(int i=0;i<capacity;i++){

            HashNode node = table[i];

            while(node != null){

                System.out.println(node.key + " -> " + node.value);

                node = node.next;
            }
        }
    }
}