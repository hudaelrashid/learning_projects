/**
 * Entity representing a system user stored in the local Room database.
 *
 * <p>This table stores the users who are authorized to access the
 * POS application. It contains user credentials, permissions,
 * account status, last login information, and synchronization status.
 * The data is synchronized with the backend server and is used for
 * user authentication and authorization.</p>
 *
 * <p>Table Name: <b>tbl_users</b></p>
 */
package sd.alena.alenapos.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tbl_users")
public class UsersEntity {

    @PrimaryKey(autoGenerate = true)
    public int userId;

    public int publicUserId;

    public String userName;
    public String userPass;
    public String Permissions;
    public String LastLogin;
    public int Suspended;
    public int sync;

    // Sync metadata (VERY IMPORTANT)
    // public boolean isSynced;
    // public long lastModified;

}

