class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        int count=0;


        HashMap<String,Integer>map=new HashMap<>();

        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        for(int j=0;j<arr.length;j++){
            if(map.get(arr[j])==1){
                count++;
            }
            if(count==k){
                return arr[j];
            }
        }
        return "";
    }
}