import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ShopRepositoryTest {

    @Test
    public void shouldCheckSuccessfulDeletionOfId() {
        ShopRepository repo = new ShopRepository();

        Product product1 = new Product(5, "milk", 98);
        Product product2 = new Product(3, "bread", 45);
        repo.add(product1);
        repo.add(product2);
        repo.removeById(3);

        Product[] expected = {product1};
        Product[] actual = repo.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldThrowWhenDeleteNonexistentId() {
        ShopRepository repo = new ShopRepository();

        Product product1 = new Product(5, "milk", 98);
        Product product2 = new Product(3, "bread", 45);
        repo.add(product1);
        repo.add(product2);

        Assertions.assertThrows(NotFoundException.class, () -> {
            repo.removeById(1);
        });
    }
}
