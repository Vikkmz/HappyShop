package ci553.happyshop.client.customer;

import ci553.happyshop.catalogue.OrganizedTrolley;
import ci553.happyshop.catalogue.Trolley;
import ci553.happyshop.storageAccess.DatabaseRW;

//
// A CustomerModel that uses an {@link OrganizedTrolley}, so duplicate
// products are merged and the trolley is kept sorted by product ID

public class OrganizedCustomerModel extends CustomerModel {

    //
    //@param databaseRW the database access object, passed up to CustomerModel
    //
    public OrganizedCustomerModel(DatabaseRW databaseRW) {
        super(databaseRW);
    }

    // Overrides the factory method to supply an organised trolley
    @Override
    protected Trolley createTrolley() {
        return new OrganizedTrolley();
    }
}