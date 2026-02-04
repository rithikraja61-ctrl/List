public class StringList {
   private String[] array;
   private int size;
   public StringList()
       {
           this.array=new String[size];
       }
   public StringList(int initialCapacity)
   {
       this.array=new String[initialCapacity];
   }
   public String[] getArray()
   {
       return this.array;
   }
   public int getSize()
   {
       return size;
   }
   public void add(String s)
   {
       if(array.length>size)
       {
           this.array[size]=s;
           size++;
       }
       else
       {
           String[] tempArray=new String[size+1];
           tempArray[size]=s;
           for(int i=0;i<size;i++)
           {
            tempArray[i]=this.array[i];
           }
           this.array=tempArray;
           this.size++;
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
   String get(int index)
   {
       if(this.size>=index)
       {
           return this.array[index];
       }
       return null;
   }
   void set(int index,String element)
   {
       if(this.array.length>this.size+1)
       {
           String temp;
           for(int i=0;i<this.size-index;i++)
           {
               for(int j=index;j<this.size;j++)
               {
                   temp=this.array[j];
                   this.array[j]=this.array[j+1];
                   this.array[j+1]=temp;
               }
           }
           this.size++;
       }
       else
       {
           String[] tempArray=new String[size+1];
           tempArray[index]=element;
           for(int i=0;i<=this.size;i++)
           {
               if(i<index)
               {
                   tempArray[i]=this.array[i];
               }
               else if(i>index)
               {
                   tempArray[i]=this.array[i-1];
               }
           }
       }
   }
    public void removeIndex(int index) {
        String[] tempArray = new String[size-1];
        for (int i = 0; i < size; i++) {

            if(i<index)
            {
                tempArray[i]=array[i];
            }
            else if(i>index)
            {
                tempArray[i-1]=array[i];
            }

        }
        size--;
        array=tempArray;
    }
    public boolean removeElement(String element) {

        for(int i=0;i<size;i++)
        {
            if(array[i].equals(element))
            {
                this.removeIndex(i);
                return true;
            }
        }
        return false;
    }
    boolean contains(String element)
    {
        for(int i=0;i<size;i++)
        {
            if(array[i].equals(element))
            {
                return true;
            }
        }
        return false;
    }
    int indexOf(String element)
    {
        for(int i=0;i<size;i++)
        {
            if(array[i].equals(element))
            {
                return i;
            }
        }
        return -1;
    }
    int lastIndexOf(String element)
    {
        for(int i=size-1;i<=0;i++)
        {
            if(array[i].equals(element))
            {
                return i;
            }
        }
        return -1;
    }
    void clear()
    {
        size=0;
        String[] tempArray=new String[size];
        array=tempArray;

    }
    boolean addAll(StringList list) {
        if (this.array.length > this.size + list.getSize()) {
            for (int i = 0; i < list.getSize(); i++) {
                this.array[this.size] = list.getArray()[i];
                this.size++;
            }
            return true;
        } else {
            if (list == null) {
                return false;
            } else {
                String[] tempArray = new String[this.size + list.getSize()];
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
    }
    boolean addAllIndex(int index,StringList list) {
        if (list == null) {
            return false;
        }

        if(this.array.length>this.size+list.getSize()) {
            for (int count = 0; count < list.getSize(); count++) {
                String temp;
                for (int i = 0; i < this.size - index; i++) {
                    for (int j = index; j < this.size; j++) {
                        temp = this.array[j];
                        this.array[j] = this.array[j + 1];
                        this.array[j + 1] = temp;
                    }
                }
                this.array[index]=list.getArray()[count];
                index++;
                this.size++;
            }
            return true;

        }
        else {
            String[] tempArray = new String[this.size + list.getSize()+1];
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
    void removeAll(StringList list)
    {
        int index=0;
         for(int i=0;i<list.getSize();i++)
         {
             for(int j=0;j<size;j++) {
                 if(this.array[j]==null)
                 {
                     continue;
                 }
                 else if(this.array[j].equals(list.getArray()[index])) {
                      this.array[j]=null;
                      break;
                 }
             }
             index++;
         }
         for(int i=0;i<this.size;i++)
         {
             if(this.array[i]!=null)
             {
                 continue;
             }
             for(int j=i;j<this.size;j++)
             {
              if(this.array[j]!=null)
              {
                  this.array[i]=this.array[j];
                  this.array[j]=null;
                  break;
              }
             }
         }
    }

}
