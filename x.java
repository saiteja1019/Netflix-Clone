public class x{
    public static void main(String[] args){
        int [] arr={3,4,4,5,5,5,6,7,9,9};
        Map<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(m.containsKey(arr[i])){
                 System.out.println(arr[i]);
            }
            m.add(arr[i],1);
        }
    }
}
