package commons;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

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

    @Override
    public boolean equals(Object obj) {
        return EqualsBuilder.reflectionEquals(this, obj);
    }

    @Override
    public int hashCode() {
        return HashCodeBuilder.reflectionHashCode(this);
    }

    @Override
    public String toString() {
        return "accountHolder: " + accountHolder + ", IBAN: " + iban + ", BIC: " + bic;
    }
}
