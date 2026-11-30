1class Cashier {
2    HashMap<Integer, Integer> map = new HashMap<>();
3    int n, discount, count;
4
5    public Cashier(int n, int discount, int[] products, int[] prices) {
6        this.n = n;
7        this.discount = discount;
8        this.count = 0;
9
10        for (int i = 0; i < products.length; i++) {
11            map.put(products[i], prices[i]);
12        }
13    }
14
15    public double getBill(int[] product, int[] amount) {
16        count++;
17        double total = 0;
18
19        for (int i = 0; i < product.length; i++) {
20            total += map.get(product[i]) * amount[i];
21        }
22
23        if (count % n == 0) {
24            total -= (total * discount) / 100.0;
25        }
26
27        return total;
28    }
29}