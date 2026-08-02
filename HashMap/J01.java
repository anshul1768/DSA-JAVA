import java.util.HashMap;

public class J01 {
    public static void main(String[] args) {
        int arr[]={1,2,100,67,21,21,1,5,100,67,5,2,1,56};


        HashMap<Integer,Integer>map=new HashMap<>();


        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        }



        //frequency of each element 


        for(Integer key:map.keySet()){
            System.out.println("Key is: "+key+" value is: "+map.get(key));
        }

    }
}



