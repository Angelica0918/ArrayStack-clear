//contrato-->para implementar los metodos que estan en la interfaz
public interface MyStack<T> {
//es la declaracion del metoso no tiene cuerpo 

    void push(T value);//para vaciar todos los elementos
    T pop();
    T peek();
    boolean isEmpty();
    int size();//para conocer su tamaño
    void clear();//para limpiar
    void printStack();
    
}
