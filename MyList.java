public class MyList {
    private int[] array;       //declaration
    private int size;



    public MyList()
    {
        array=new int[size];
    }
    //User Defined Empty Constructor (initial capacity always  0)

    public MyList(int initialCapacity)         //User Defined Constructor with parameter(initialCapacity depend on user)
    {
        this.array=new int[initialCapacity];
    }


   public int getSize(){
        return size;
   }
   public int[] getArray()
   {
       return this.array;
   }
    public void add(int value) {
        if (this.array.length > size) {
            this.array[size]=value;
            size++;
        }
        else {

            int[] tempArray = new int[this.size + 1];
            tempArray[this.size] = value;
            for (int i = 0; i < this.size; i++) {
                tempArray[i] = array[i];
            }
            this.size++;
            this.array = tempArray;
        }
    }
    boolean isEmpty()
    {

            if(size==0)
            {
                return true;
            }
        return false;
    }
    int get(int index)
    {
        if(index<=size) {
            return this.array[index];
        }
        return -1;
    }
    void set(int index,int element) {
        if (index > this.array.length) {
            System.out.println("Invalid Index");
        } else {

            if (this.array.length > size) {
                int[] tempArray = new int[array.length];
                for (int i = 0; i <= size; i++) {
                    if (i < index) {
                        tempArray[i] = array[i];
                    } else if (i > index) {
                        tempArray[i] = array[i - 1];
                    } else {
                        tempArray[index] = element;
                    }
                }
                array = tempArray;
                size++;
            }
            else {
                int[] tempArray = new int[size + 1];
                for (int i = 0; i <= size; i++) {
                    if (i < index) {
                        tempArray[i] = array[i];
                    } else if (i > index) {
                        tempArray[i] = array[i - 1];
                    } else {
                        tempArray[index] = element;
                    }
                }
                array = tempArray;
                size++;
            }
        }
    }
    public void removeIndex(int index) {
        if (index > size) {
            System.out.println("Invalid index");
        } else {
            int[] tempArray = new int[size - 1];
            for (int i = 0; i < size; i++) {

                if (i < index) {
                    tempArray[i] = array[i];
                } else if (i > index) {
                    tempArray[i - 1] = array[i];
                }

            }
            size--;
            array = tempArray;
        }
    }
    public boolean removeElement(int element) {

      for(int i=0;i<size;i++)
      {
          if(array[i]==element)
          {
              this.removeIndex(i);
              return true;
          }
      }
      return false;
    }
 boolean contains(int element)
 {
     for(int i=0;i<size;i++)
     {
         if(array[i]==element)
         {
             return true;
         }
     }
     return false;
 }
int indexOf(int element)
{
    for(int i=0;i<size;i++)
    {
        if(array[i]==element)
        {
            return i;
        }
    }
    return -1;
}
    int lastIndexOf(int element)
    {
        for(int i=size-1;i<=0;i++)
        {
            if(array[i]==element)
            {
                return i;
            }
        }
        return -1;
    }
    void clear()
    {
        size=0;
        int[] tempArray=new int[size];
        array=tempArray;

    }
  boolean addAll(MyList list) {
      if (list == null) {
          return false;
      }

      if (this.array.length >=(this.size) + list.getSize()) {
          for (int i = 0; i < list.getSize(); i++) {
              this.array[this.size] = list.getArray()[i];
              this.size++;
          }
          return true;
      } else {

              int[] tempArray = new int[this.size + list.getSize()];
              for (int i = 0; i < tempArray.length; i++) {
                  if (i < this.size) {
                      tempArray[i] = this.array[i];
                  } else {
                      tempArray[i] = list.getArray()[i - this.size];
                  }
              }
              this.array = tempArray;
              size = tempArray.length - 1;
              return true;

      }
  }
    boolean addAllIndex(int index,MyList list) {
        if (list == null || index>this.array.length) {
            return false;
        }

        if(this.array.length>this.size+list.getSize()) {
            int[] tempArray = new int[this.array.length];
            for (int i = 0; i < tempArray.length; i++) {
                if (i < index) {
                    tempArray[i] = this.array[i];
                } else if (i < index + list.getSize()) {
                    tempArray[i] = list.getArray()[i - index];
                } else {
                    tempArray[i] = this.array[i - list.getSize()];
                }

            }
            return true;
        }
        else {
            int[] tempArray = new int[this.size + list.getSize()+1];
            for (int i = 0; i < tempArray.length; i++) {
                if (i < index) {
                    tempArray[i] = this.array[i];
                } else if (i < index + list.getSize()) {
                    tempArray[i] = list.getArray()[i - index];
                } else {
                    tempArray[i] = this.array[i -list.getSize()];
                }
            }
            this.array=tempArray;
            this.size=tempArray.length-1;
            return true;
        }

    }
    void display() {
        System.out.print("\n[");
        for (int i = 0; i < this.array.length; i++) {
            System.out.print(this.array[i]);
            if (i != this.array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }

}
