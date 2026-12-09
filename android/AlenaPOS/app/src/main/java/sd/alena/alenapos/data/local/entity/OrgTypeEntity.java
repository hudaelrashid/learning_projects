/**
 * Entity representing an organization type stored in the local Room database.
 *
 * <p>This table contains the categories of organizations supported by
 * the system, such as Electricity, Water, Telecommunications, and
 * Government Services. Each organization type can have one or more
 * organizations associated with it.</p>
 *
 * <p>Table Name: <b>tblOrgTypes</b></p>
 */
package sd.alena.alenapos.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tblOrgTypes")
public class OrgTypeEntity {

    @PrimaryKey
    public int OrgTypeID;

    public String OrgTypeName;

    public String OrgTypeNameEn;
}
