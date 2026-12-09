/**
 * Model representing a system user used by the reporting module.
 *
 * <p>This model is populated directly from a Room database query and is
 * used to display users in UI components such as AutoCompleteTextView
 * and Spinner controls. It contains only the information required by
 * the user interface rather than the complete user entity.</p>
 */
package sd.alena.alenapos.data.model.report;

import androidx.room.ColumnInfo;

public class UserModel {
    @ColumnInfo(name = "userId")
    private int userId;
    @ColumnInfo(name = "userName")
    private String userName;


    public UserModel(int userId, String userName) {
        this.userId = userId;
        this.userName = userName;
    }


    public int getUserId() {
        return userId;
    }


    public String getUserName() {
        return userName;
    }


    @Override
    public String toString() {
        return userName;
    }
}
