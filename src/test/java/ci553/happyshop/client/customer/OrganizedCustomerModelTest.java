package ci553.happyshop.client.customer;

import ci553.happyshop.catalogue.OrganizedTrolley;
import ci553.happyshop.storageAccess.DatabaseRW;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.mock;

class OrganizedCustomerModelTest {

    @Test
    void usesAnOrganizedTrolley() {
        CustomerModel model = new OrganizedCustomerModel(mock(DatabaseRW.class));

        assertInstanceOf(OrganizedTrolley.class, model.getTrolley());
    }
}


