
/**
 * Represents a bank item used in the reporting module.
 *
 * <p>This model is populated directly from a Room database query and is
 * primarily used to display banks in UI components such as
 * AutoCompleteTextView or Spinner. It contains only the fields required
 * by the user interface.</p>
 */
package sd.alena.alenapos.data.model.report;

import androidx.room.ColumnInfo;

public class BankModel {

    @ColumnInfo(name = "BankID")
    private int bankId;


    @ColumnInfo(name = "BankNameEn")
    private String bankName;



    public BankModel(int bankId, String bankName) {
        this.bankId = bankId;
        this.bankName = bankName;
    }


    public int getBankId() {
        return bankId;
    }


    public String getBankName() {
        return bankName;
    }


    @Override
    public String toString() {
        return bankName;
    }
}
