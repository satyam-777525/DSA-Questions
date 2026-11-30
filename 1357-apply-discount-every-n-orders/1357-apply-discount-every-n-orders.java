class Cashier {
    HashMap<Integer,Integer> map;
    int count=1;
    int term;
    int dis;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        term=n;
        dis=discount;
        map=new HashMap<>();
        int len=products.length;
        for(int i=0;i<len;i++){
            map.put(products[i],prices[i]);
        }

    }
    
    public double getBill(int[] product, int[] amount) {
        double ans=0;
        for(int i=0;i<product.length;i++){
            int x=amount[i]*(map.get(product[i]));
            ans+=x;
        }
        if(count%term==0){
            ans=ans*(100.0-dis)/100;
        }
        count++;
        return ans;

    }
}

