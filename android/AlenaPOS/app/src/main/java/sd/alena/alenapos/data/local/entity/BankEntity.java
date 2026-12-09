/**
 * Room entity representing a bank.
 *
 * This entity stores the list of supported banks downloaded from the
 * backend server. The data is used throughout the application for
 * payment processing, bank selection, and report filtering.
 */

package sd.alena.alenapos.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tblBanks")
public class BankEntity {

    @PrimaryKey
    public int BankID;

    public String BankName;

    public String BankNameEn;
}
