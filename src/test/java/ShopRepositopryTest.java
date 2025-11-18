import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ShopRepositopryTest {
    @Test
    public void testRemoveExistingProduct() {
        ShopRepository repository = new ShopRepository();
        Product product1 = new Product(1, "Bread", 50);
        Product product2 = new Product(2, "Milk", 80);
        Product product3 = new Product(3, "Cheese", 200);

        repository.add(product1);
        repository.add(product2);
        repository.add(product3);


        repository.remove(2);


        Product[] result = repository.findAll();
        Assertions.assertArrayEquals(new Product[]{product1, product3}, result);
    }
    @Test
    public void testRemoveNonExistingProduct(){
        ShopRepository repository = new ShopRepository();
        Product product1 = new Product(1, "Bread", 50);
        repository.add(product1);
        Assertions.assertThrows(NotFoundException.class,() -> {
            repository.remove(9);
        });
    }
}
