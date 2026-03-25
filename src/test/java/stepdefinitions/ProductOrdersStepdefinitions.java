package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class ProductOrdersStepdefinitions {

    List<List<Object>> queryResults;

    @When("ProductOrders ve Gifts tablolarını birleştirerek siparişlere ait hediye bilgilerini getir")
    public void urun_siparisleri_ve_hediyeleri_getir() {

        String query = "SELECT po.order_id, po.product_id, po.quantity AS product_quantity, " +
                "g.gift_id, g.gift_name, g.gift_quantity " +
                "FROM ProductOrders po " +
                "LEFT JOIN Gifts g ON po.order_id = g.order_id " +
                "ORDER BY po.order_id";

        queryResults = DB_Utils.getQueryResultList(query);

        // Sonuçları konsola yazdır
        queryResults.forEach(System.out::println);
    }

    @Then("Sipariş ve hediye bilgileri boş olmamalıdır")
    public void siparis_ve_hediye_bilgileri_bos_olmamalidir() {
        Assert.assertNotNull("Query sonucu boş geldi!", queryResults);
        Assert.assertFalse("Query sonucu boş liste döndü!", queryResults.isEmpty());
    }
}
