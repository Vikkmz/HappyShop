package ci553.happyshop.catalogue;

//
//Feature 1- A trolley that's organised.
//
//<p>Compared with {@link Trolley}, which simply appends every product,
//an OrganizedTrolley merges products with the same ID (combining their
//quantitie amount) and keeps the products sorted by the product ID.
//
//<p>It extends Trolley and overrides {@link #addProduct(Product)}, so it can
//be used anywhere a Trolley is expected without changing the Trolley class.
//
public class OrganizedTrolley extends Trolley {

    //
   // Adds a product, merging it with an existing entry that has the same ID,
    // then keeps the trolley sorted by product ID.
   //
     // @param product the product you add
    //
    @Override
    public void addProduct(Product product) {
        Product existing = findById(product.getProductId());

        if (existing != null) {
            // Same product already in the trolley then combine the quantities
            existing.setOrderedQuantity(existing.getOrderedQuantity() + product.getOrderedQuantity());
        } else {
            // Store a copy, not the original object. CustomerModel keeps a reference to
            // it searches results and changing that shared object would double-count the quantities.
            super.addProduct(copyOf(product));
            getProducts().sort(null); // uses Product.compareTo(), which compares product IDs
        }
    }
    //
    // Finds a product in the trolley by its ID.
     //
     // @param productId the ID to look for
     // @return the matching product, or null if it is not in the trolley
     //
    private Product findById(String productId) {
        for (Product p : getProducts()) {
            if (p.getProductId().equals(productId)) {
                return p;
            }
        }
        return null;
    }

    // Creates an independent copy of the product so the trolley owns its own data
    private Product copyOf(Product p) {
        return new Product(p.getProductId(), p.getProductDescription(), p.getProductImageName(),
                p.getUnitPrice(), p.getOrderedQuantity(), p.getStockQuantity());
    }
}