package Session13.Ex06.Ex02;

interface Manage<T> {
    void add(T item);
    void update(int id, T item);
    void delete(int id);
    void display();
}
