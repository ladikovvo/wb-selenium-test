package by.wildberries.tests;


import by.wildberries.data.TestData;
import by.wildberries.pages.ProductPage;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertTrue;


public class AddProductToCartTest extends BaseTest {

    @Test
    void shouldAddProductToCart() {
        ProductPage productPage = new ProductPage(driver)
                .open(TestData.PRODUCT_URL);

        String productName = productPage.getProductName().trim();

        String productNameInCart = productPage
                .addProductToCart()
                .goToCart()
                .getProductNameInCart()
                .trim();

        assertTrue(
                productNameInCart.contains(productName),
                "Добавленный товар должен отображаться в корзине"
        );
    }
}
