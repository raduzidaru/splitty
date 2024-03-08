package commons;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable()
public class BankDetails {
    // This all needs to be nullable since the class itself will be too

    @Column(nullable = true)
    private String accountHolder;

    @Column(nullable = true)
    private String iban;

    @Column(nullable = true)
    private String bic;

    protected BankDetails() {}

    public BankDetails(String accountHolder, String iban, String bic) {
        if (accountHolder == null || iban == null || bic == null) {
            throw new IllegalArgumentException("Arguments may not be null");
        }
        this.accountHolder = accountHolder;
        this.iban = iban;
        this.bic = bic;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getIban() {
        return iban;
    }

    public String getBic() {
        return bic;
    }

    public void set(String accountHolder, String iban, String bic) {
        if (accountHolder == null || iban == null || bic == null) {
            throw new IllegalArgumentException("Arguments may not be null");
        }
        this.accountHolder = accountHolder;
        this.iban = iban;
        this.bic = bic;
    }
}
