/**
 * Entity representing a service offered by an organization.
 *
 * <p>This table contains the list of services available for each
 * organization, such as Electricity Bill Payment, Water Bill Payment,
 * or Mobile Recharge. Each service belongs to a specific organization
 * and may have an associated transaction fee.</p>
 *
 * <p>Table Name: <b>tblServices</b></p>
 */
package sd.alena.alenapos.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tblServices")
public class ServiceEntity {

    @PrimaryKey
    public int ServiceID;

    public int OrgID;

    public String ServiceName;

    public String ServiceNameEn;

    public double Fees;
}
