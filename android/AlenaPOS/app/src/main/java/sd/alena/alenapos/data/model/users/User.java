/**
 * Model representing an application user.
 *
 * <p>This model is used throughout the application to transfer user
 * information between activities and fragments. It implements
 * {@link Parcelable} for efficient Android inter-process and
 * inter-component communication.</p>
 */
package sd.alena.alenapos.data.model.users;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public class User implements Parcelable {

    public int id;
    public String no;
    public String username;
    public String permissions;
    public String lastLogin;
    public int suspended;
    public String userPass;


    // ✅ Existing constructor (KEEP IT)
    public User(int id, String no, String name) {
        this.id = id;
        this.username = name;
        this.no = no;
    }

    // ✅ Parcelable constructor
    protected User(Parcel in) {
        id = in.readInt();
        no = in.readString();
        username = in.readString();
        permissions = in.readString();
        lastLogin = in.readString();
        suspended = in.readInt();
        userPass = in.readString();
    }

    // ✅ REQUIRED
    public static final Creator<User> CREATOR = new Creator<User>() {
        @Override
        public User createFromParcel(Parcel in) {
            return new User(in);
        }

        @Override
        public User[] newArray(int size) {
            return new User[size];
        }
    };

    // ✅ REQUIRED
    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(no);
        dest.writeString(username);
        dest.writeString(permissions);
        dest.writeString(lastLogin);
        dest.writeInt(suspended);
        dest.writeString(userPass);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    // ===== Getters =====
    public int getId() { return id; }
    public String getUserName() { return username; }
    public String getPermissions() { return permissions; }
    public String getLastLogin() { return lastLogin; }
    public int getSuspended() { return suspended; }
    public String getNo() { return no; }
    public String getUserPass() { return userPass; }


    // ✅ IMPORTANT for DiffUtil
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return id == user.id &&
                username != null &&
                username.equals(user.username);
    }

}
