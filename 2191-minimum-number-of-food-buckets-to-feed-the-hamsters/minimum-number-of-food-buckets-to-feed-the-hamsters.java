class Solution {
    public int minimumBuckets(String hamsters) {
        char []arr=hamsters.toCharArray();
        int bucket=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='H'){
                if(i>0 && arr[i-1]=='B') continue;
                //right side first so that if a hamster is adjacent to empty then both can eat
                if(i+1<arr.length && arr[i+1]=='.'){
                    arr[i+1]='B';
                    bucket++;
                }
                //left side check 
                else if(i>0 && arr[i-1]=='.'){
                    arr[i-1]='B';
                    bucket++;
                }
                else{
                    return -1;
                }

                }
            }
            return bucket;
        }
    }