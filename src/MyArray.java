
public class MyArray {
    private double[]a ;
    private int nElmes;

    public MyArray(int max){
        a = new double[max];
        nElmes =0;
    }

    public void insert(double value){
        a[nElmes]= value;
        nElmes++;
    }

    public void display(){
        for(int j=0;j<nElmes;j++){
            System.out.println(a[j]+" ");
        }
    }

    public boolean find(double searchkey){
        int j;
        for( j=0; j<nElmes;j++){
            if(a[j]==searchkey){
                break;
            }
        }
        
        if(j==nElmes){
            System.out.println(searchkey+" Not found");
            return false;
        }
        else{
            System.out.println(searchkey+"   founded it .");
            return true;
        }
    }


    public boolean delete(double value){
        int j;
            for( j=0;j<nElmes;j++){
                if(value==a[j]){
                    break;
                }
            }

            if(j==nElmes){
                System.out.println(value+"Not found and Not deleted");
                return false;
            }
            else{
                for(int k=j;k<nElmes-1;k++){
                    a[k]=a[k+1];
                }
                System.out.println(value+" Deleted..");
                nElmes--;
                return true;
                
            }
        }
    }
    

