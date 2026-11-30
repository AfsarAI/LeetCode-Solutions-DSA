class Cashier {
    private int n;
    private int d;
    private HashMap<Integer, Integer> pp = new HashMap<>();
    private int c = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.d = discount;
        for (int i = 0; i < products.length; i++) {
            this.pp.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        long bill = 0;
        for (int j = 0; j < product.length; j++) {
            bill += (long) amount[j] * pp.get(product[j]);
        }

        c++;
        if (c % n == 0) {
            return bill * ((100.0 - d) / 100.0);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */