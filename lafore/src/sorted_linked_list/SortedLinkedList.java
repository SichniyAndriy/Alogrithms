package sorted_linked_list;

import java.util.Objects;

class SortedLinkedList<T extends Comparable<T>> {
    private Node<T> first;

    public SortedLinkedList() {
    }

    public void insert(T t) {
        Node<T> newNode = new Node<>( t );
        Node<T> prev = null;
        Node<T> current = first;

        while ( current != null && current.compareTo( t ) < 0 ) {
            prev = current;
            current = current.next;
        }

        if ( prev == null ) {
            first = newNode;
        } else {
            prev.next = newNode;
        }
        newNode.next = current;
    }

    public void delete(T t) {
        Node<T> prev = null;
        Node<T> current = first;
        while ( current != null && current.compareTo( t ) != 0 ) {
            prev = current;
            current = current.next;
        }

        if ( current != null ) {
            if ( prev == null ) {
                first = current.next;
            } else {
                prev.next = current.next;
            }
        }
    }

    public T find(T t) {
        Node<T> current = first;
        while ( current != null ) {
            if ( current.t == t ) {
                return current.t;
            }
            current = current.next;
        }
        return null;
    }

    public String showList() {
        Node<T> current = first;
        StringBuilder stringBuilder = new StringBuilder( "[ " );
        while ( current != null ) {
            stringBuilder.append( current.t );
            if ( ( current = current.next ) != null ) {
                stringBuilder.append( ", " );
            }
        }
        stringBuilder.append( " ]" );
        return stringBuilder.toString();
    }

    private class Node<V extends Comparable<V>> implements Comparable<V> {
        private final V t;
        private Node<V> next;

        public Node(V t) {
            this.t = t;
        }

        public Node(V t, Node<V> next) {
            this.t = t;
            this.next = next;
        }

        @Override
        public boolean equals(Object o) {
            if ( this == o ) {
                return true;
            }
            if ( o == null || getClass().getName().equals( o.getClass().getName() ) ) {
                return false;
            }
            Node<V> node = ( Node<V> ) o;
            return Objects.equals( t, node.t ) && Objects.equals( next, node.next );
        }

        @Override
        public int hashCode() {
            return Objects.hash( t, next );
        }

        @Override
        public int compareTo(V o) {
            return t.compareTo( o );
        }
    }
}
