package driver;

public class ArrayList<T extends Comparable<T>>
{
	private T[] array;
	public int length;
	public int capacity; 
	
	@SuppressWarnings("unchecked")
	public ArrayList(int size)
	{
		this.length = 0;
		this.capacity = size;
		this.array = (T[]) new Comparable[this.capacity];
	}
	
	@SuppressWarnings("unchecked")
	public void resize()
	{
		if(length > (capacity * 0.75))
		{
			T[] newArray = (T[]) new Comparable[this.capacity * 2];
			for(int i = 0; i < this.length; i++)
			{
				newArray[i] = this.array[i]; 
			}
			this.capacity = capacity * 2; 
			array = newArray; 
		}
		else if(length < (capacity * 0.25))
		{
			T[] newArray = (T[]) new Comparable[this.capacity / 2];
			for(int i = 0; i < this.length; i++)
			{
				newArray[i] = this.array[i]; 
			}
			this.capacity = capacity/2; 
			array = newArray; 
		}
	}
	
	public void append(T value)
	{
		this.array[length] = value; 
		this.length++; 
		this.resize(); 
	}
	
	public void prepend(T value)
	{
		for(int i = length; i > 0; i--)
		{
			array[i] = array[i - 1];
		}
		array[0] = value; 
		this.length++; 
		this.resize(); 
	}
	
	public void insertAt(int target, T value)
	{
		if(target < 0 || target > length)
		{
			return;
		}
		for(int i = length - 1; i >= target; i--)
		{
			array[i + 1] = array[i];
		}
		array[target] = value;
		this.length++; 
		this.resize();
	}
	
	public void removeAt(int target)
	{
		for(int i = target; i < length; i++)
		{
			array[i] = array[i + 1];
		}
		this.length--; 
		this.resize(); 
	}
	
	public int search(T value)
	{
		for(int i = 0; i < this.length; i++)
		{
			if(array[i].compareTo(value) == 0)
			{
				return i; 
			}
		}
		return -1; 
	}
	
	@Override
	public String toString()
	{
		String s = "[";
		for(int i = 0; i < this.length - 1; i++)
		{
			s = s + array[i] + ", ";
		}
		s = s + array[length - 1] + "]";
		return s;
	}
	
	//implements a simple bubble sort, where two values are
	//compared and switched if the leftmost value is larger.
	public void sort()
	{
		for(int i = 0; i < this.length; i++)
		{
			for(int j = 1; j < this.length - i; j++)
			{
				if(array[j].compareTo(array[j - 1]) < 0)
				{
					T temp = array[j];
					array[j] = array[j - 1];
					array[j - 1] = temp; 
				}
			}
		}
	}
}
