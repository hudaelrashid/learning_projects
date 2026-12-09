/**
 * Room entity representing the transaction fee configuration.
 *
 * This entity stores the fee ranges used to calculate transaction
 * charges. Each record defines a minimum amount, maximum amount,
 * and the corresponding fee value applied to transactions that
 * fall within that range.
 */
package sd.alena.alenapos.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tblFees")
public class FeesEntity {

    @PrimaryKey
    public int FeesID;

    public double FeesStartLimit;

    public double FeesEndLimit;

    public double FeesValue;
}
