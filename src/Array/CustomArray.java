package Array;




public class CustomArray {

    private int[] arr = new int[3];
    private int size =0;

    public void add(int value){
        if (size==arr.length){
            resize();
        }
        arr[size]=value;
        size++;
    }
    private void resize(){
        int [] newArr = new int[arr.length*2];
        for (int i =0;i<size;i++){
            newArr[i]=arr[i];
        }
        arr = newArr;
    }
    public void display(){
        for (int i=0;i<size;i++){
            System.out.println(arr[i]+ " ");
        }
    }
    public static void main(String[] args) {
        CustomArray array = new CustomArray();
        array.add(10);
        array.add(20);
        array.add(30);
        array.add(40);
        array.add(50);
        array.add(60);
        array.add(70);
        array.display();
    }
}
