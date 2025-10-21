import java.util.Arrays;

public class ArrayStack <T> implements MyStack<T>{
//un arreglo tipo object
    private Object[] data;
    private int top;//saber cual es el puntero para saber donde estan los datos y su tamaño
//constructor chaning   
    public ArrayStack(){//constructor 1,es invoca al constructor 2 pasandole un 10
        this(10);//ejecuta un constructor
        //cuando pones this () se invoca un constructor
        //se crea esta instancia a
    }//este invoca al siguiente constructor para decir que minimo tengo capacidad de 10


    public ArrayStack(int initialCapacity){//constructor 2,inicicaliza el arreglo

        this.data=new Object[initialCapacity];
        //inicializa nuestro arreglo
    }

    @Override
    public void push(T value) {//recorre el valor adentro
        //top vale cero 
        //vive en la posivion 0
        this.data[top++]=value;//primero esta en la posicion cero y luego cambia a uno
        //top = su valor +1
    }

    @SuppressWarnings("unchecked")
    @Override
    public T pop() {//si top esta en 0
        if (isEmpty()) {
            System.out.println("No  hay elementos en la stack");
            
        }
//es la posicio 0
        T value=(T) data[--top];//obteniendo el ultimo elemento de la stack
        data[top]=null;
        return value;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            System.out.println("La pila esta vacia no puedes obtener ningun elemento");
        return null;
        }
        return (T) data[top];
    }//nuestro arreglo es de tipo objeto

    @Override
    public boolean isEmpty() {
        if (top==0) {
            return true;
        }
        return false;

    }

    @Override
    public int size() {
        return top;//regresa el tamaño
    }

    @Override
    public void clear() {
    
        for (int i = 0; i < top; i++) {
            data[i] = null;
        }
        
    }
//saber cuando esta lleno, agregar capacidad y no devuelve nada
    public void addaCapacity(){
        if (top==data.length) {//si el arreglo esta lleno aumentar la capacidad
            int newCap=data.length*2;
            //vamos a crear un nuevo arreglo y pasarle  los datos  que estan actualmente al nuevo
            data=Arrays.copyOf(data, newCap);
        }
    }


    @Override
    public void printStack() {
       
         if(isEmpty()){
            System.out.println("La lista esta vacia");
            return;
        }

        for(int i=top-1;i>=0;i--){
            System.out.println(data[i]);
        }
        
    }
    
    

   
    
}
