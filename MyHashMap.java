import java.io.Serializable;
import java.util.Iterator; 
import java.util.NoSuchElementException;

public class MyHashMap<K, V> implements Serializable {
    private Object[] hashArray;
    private int size;
    private MyHashSet<K> keySet;

    public MyHashMap() {
        hashArray = new Object[1000];
        size = 0;
        keySet = new MyHashSet<>();
    }

    private int hash(Object key) {
        return Math.abs(key.hashCode() % hashArray.length);
    }

    public V put(K k, V v) {
        int index = hash(k);
        if (hashArray[index] == null) {
            size++;
        }
        @SuppressWarnings("unchecked")
        V oldValue = (V) hashArray[index];
        hashArray[index] = v;
        keySet.add(k);
        return oldValue;
    }

    public V get(Object key) {
        int index = hash(key);
        @SuppressWarnings("unchecked")
        V value = (V) hashArray[index];
        return value;
    }

    public V remove(Object key) {
        int index = hash(key);
        @SuppressWarnings("unchecked")
        V value = (V) hashArray[index];
        if (value != null) {
            size--;
            hashArray[index] = null;
            keySet.remove((K) key);
        }
        return value;
    }

    public int size() {
        return size;
    }

    public MyHashSet<K> keySet() {
        return keySet;
    }
}


class MyHashSet<E> implements Iterable<E>, Serializable {
    private Object[] hashArray;
    private DLList<E> tempDLList;

    public MyHashSet() {
        hashArray = new Object[675];
        tempDLList = new DLList<>();
    }

    private int hash(Object key) {
        return Math.abs(key.hashCode() % hashArray.length);
    }

    public boolean add(E e) {
        int index = hash(e);
        if (hashArray[index] == null) {
            hashArray[index] = e;
            tempDLList.add(e);
            return true;
        }
        return false;
    }

    public boolean remove(E e) {
        int index = hash(e);
        if (hashArray[index] != null) {
            hashArray[index] = null;
            tempDLList.remove(e);
            return true;
        }
        return false;
    }

    public boolean contains(Object o) {
        return hashArray[hash(o)] != null;
    }

    public void clear() {
        for (int i = 0; i < hashArray.length; i++) {
            hashArray[i] = null;
        }
        tempDLList.clear();
    }

    public int size() {
        return tempDLList.size();
    }

    public DLList<E> toDLList() {
        return tempDLList;
    }

    public String toString() {
        return tempDLList.toString();
    }

    @Override
    public Iterator<E> iterator() {
        return new MyIterator();
    }

    private class MyIterator implements Iterator<E>, Serializable {
        private int currentIndex = 0;

        private void advanceToNext() {
            while (currentIndex < hashArray.length && hashArray[currentIndex] == null) {
                currentIndex++;
            }
        }

        @Override
        public boolean hasNext() {
            advanceToNext();
            return currentIndex < hashArray.length;
        }

        @Override
        public E next() {
            advanceToNext();
            if (currentIndex >= hashArray.length) {
                throw new NoSuchElementException();
            }
            return (E) hashArray[currentIndex++];
        }
    }
}


class DLList<E> implements Serializable {
    private Node<E> head;
    private Node<E> tail;
    private int size;

    public DLList() {
        head = new Node<>(null);
        tail = new Node<>(null);
        head.setNext(tail);
        tail.setPrev(head);
        size = 0;
    }

    public void clear() {
        head.setNext(tail);
        tail.setPrev(head);
        size = 0;
    }

    public boolean add(E data) {
        Node<E> newNode = new Node<>(data);
        Node<E> prev = tail.getPrev();

        prev.setNext(newNode);
        newNode.setPrev(prev);
        newNode.setNext(tail);
        tail.setPrev(newNode);

        size++;
        return true;
    }

    public boolean remove(E e) {
        Node<E> current = head.getNext();
        while (current != tail) {
            if (current.get().equals(e)) {
                Node<E> before = current.getPrev();
                Node<E> after = current.getNext();

                before.setNext(after);
                after.setPrev(before);

                current.setNext(null);
                current.setPrev(null);
                size--;
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    public E remove(int index) {
        Node<E> toRemove = getNode(index);
        Node<E> before = toRemove.getPrev();
        Node<E> after = toRemove.getNext();

        before.setNext(after);
        after.setPrev(before);

        E value = toRemove.get();
        toRemove.setNext(null);
        toRemove.setPrev(null);
        size--;
        return value;
    }

    public E get(int index) {
        return getNode(index).get();
    }

    private Node<E> getNode(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        Node<E> current = head.getNext();
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current;
    }

    public int size() {
        return size;
    }

    public E set(int index, E element) {
        Node<E> node = getNode(index);
        node.set(element);
        return element;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<E> current = head.getNext();
        while (current != tail) {
            sb.append(current.get()).append("\n");
            current = current.getNext();
        }
        return sb.toString();
    }
}


class Node<E> implements Serializable{
    private E data;
    private Node<E> next;
    private Node<E> prev;

    public Node(E data) {
        this.data = data;
    }

    public E get() {
        return data;
    }

    public void set(E data) {
        this.data = data;
    }

    public Node<E> getNext() {
        return next;
    }

    public void setNext(Node<E> next) {
        this.next = next;
    }

    public Node<E> getPrev() {
        return prev;
    }

    public void setPrev(Node<E> prev) {
        this.prev = prev;
    }

    public String toString() {
        return data.toString();
    }
}
