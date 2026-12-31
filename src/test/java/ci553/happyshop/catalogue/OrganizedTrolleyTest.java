package ci553.happyshop.catalogue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrganizedTrolleyTest {

    private OrganizedTrolley trolley;

    @BeforeEach // runs before every test, so each one starts with an empty trolley
    void setUp() {
        trolley = new OrganizedTrolley();
    }


    private Product product(String id) {
        return new Product(id, "Product " + id, id + ".jpg", 10.0, 50);
    }


    @Test
    void sameIdTwice_mergesIntoOneLine() {
        trolley.addProduct(product("0001"));
        trolley.addProduct(product("0001"));

        assertEquals(1, trolley.getProducts().size());
        assertEquals(2, trolley.getProducts().get(0).getOrderedQuantity());
    }

    @Test
    void sameObjectThreeTimes_countsThree() {
        Product tv = product("0001");
        trolley.addProduct(tv);
        trolley.addProduct(tv);
        trolley.addProduct(tv);

        assertEquals(3, trolley.getProducts().get(0).getOrderedQuantity());
        assertEquals(1, tv.getOrderedQuantity()); 
    }

    @Test
    void products_areSortedById() {
        trolley.addProduct(product("0003"));
        trolley.addProduct(product("0001"));
        trolley.addProduct(product("0002"));

        assertEquals("0001", trolley.getProducts().get(0).getProductId());
        assertEquals("0002", trolley.getProducts().get(1).getProductId());
        assertEquals("0003", trolley.getProducts().get(2).getProductId());
    }
    @Test
    void clear_emptiesTheTrolley() {
        trolley.addProduct(product("0001"));    // put something in

        trolley.clear();      // empty it

        assertTrue(trolley.getProducts().isEmpty()); // check nothing is left
    }
}