/**
 * Room entity representing the merchant account information.
 *
 * This entity stores the registration and account details of the POS device,
 * including merchant information, terminal information, banking details,
 * service information, and activation data. The information is retrieved
 * from the registration service and persisted locally for use throughout
 * the application.
 */

package sd.alena.alenapos.data.local.entity;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tbl_account")
public class AccountEntity {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public String merchantId;

    public String merchantName;
    public String merchantNameAR;

    public String terminalId;
    public String terminalName;
    public String terminalNameAR;
    public String merchantCity;
    public String serviceId;

    // Flatten AccountInfo (Room does NOT support objects)
    public String accNo;
    public String bankCode;
    public String branchCode;
    public String bban;

    public String bankId;
    public String categoryCode;
    public String activationId;
    public String activationDate;
    public long lastSync;

    // Sync metadata (VERY IMPORTANT)
   // public boolean isSynced;
   // public long lastModified;

}

