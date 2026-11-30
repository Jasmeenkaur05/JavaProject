package gstbilling.model;

public class BusinessCustomer {
	
    private int customerId;
    private String businessName;
    private String contactPerson;
    private String gstin;
    private String state;
    private String stateCode;

    public BusinessCustomer(int customerId, String businessName,
            String contactPerson, String gstin,
            String state, String stateCode) {

        this.customerId = customerId;
        this.businessName = businessName;
        this.contactPerson = contactPerson;
        this.gstin = gstin;
        this.state = state;
        this.stateCode = stateCode;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getBusinessName() {
        return businessName;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public String getGstin() {
        return gstin;
    }

    public String getState() {
        return state;
    }

    public String getStateCode() {
        return stateCode;
    }

    @Override
    public String toString() {
        return "Customer ID: " + customerId
                + "\nBusiness Name: " + businessName
                + "\nContact Person: " + contactPerson
                + "\nGSTIN: " + gstin
                + "\nState: " + state;
    }
}


