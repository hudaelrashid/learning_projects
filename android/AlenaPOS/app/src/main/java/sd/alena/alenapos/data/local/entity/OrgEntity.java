/**
 * Entity representing an organization/service provider stored in the local Room database.
 *
 * <p>This table contains all organizations available in the system.
 * Each organization belongs to a specific organization type (such as
 * Electricity, Water, Telecommunications, etc.) and is used when
 * displaying organizations to the user during bill payment.</p>
 *
 * <p>Table Name: <b>tblOrgs</b></p>
 */

package sd.alena.alenapos.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tblOrgs")
public class OrgEntity {

    @PrimaryKey
    public int OrgID;

    public int OrgTypeID;

    public String OrgName;

    public String OrgNameEn;
}
