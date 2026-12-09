/**
 * Main Room database of the application.
 * Contains all local database tables, provides DAO instances,
 * and maintains a single shared database instance for the app.
 */
package sd.alena.alenapos.data.local.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import sd.alena.alenapos.data.local.deo.AccountDao;
import sd.alena.alenapos.data.local.deo.BankDao;
import sd.alena.alenapos.data.local.deo.FeesDao;
import sd.alena.alenapos.data.local.deo.InvoicesDao;
import sd.alena.alenapos.data.local.deo.OrgDao;
import sd.alena.alenapos.data.local.deo.OrgTypeDao;
import sd.alena.alenapos.data.local.deo.ServiceDao;
import sd.alena.alenapos.data.local.deo.UsersDao;
import sd.alena.alenapos.data.local.entity.AccountEntity;
import sd.alena.alenapos.data.local.entity.BankEntity;
import sd.alena.alenapos.data.local.entity.FeesEntity;
import sd.alena.alenapos.data.local.entity.InvoicesEntity;
import sd.alena.alenapos.data.local.entity.OrgEntity;
import sd.alena.alenapos.data.local.entity.OrgTypeEntity;
import sd.alena.alenapos.data.local.entity.ServiceEntity;
import sd.alena.alenapos.data.local.entity.UsersEntity;

@Database(
        entities = {AccountEntity.class,
                    UsersEntity.class,
                    InvoicesEntity.class,
                    OrgTypeEntity.class,
                    OrgEntity.class,
                    ServiceEntity.class,
                    BankEntity.class,
                    FeesEntity.class},
        version = 1,
        exportSchema = true // ✅ IMPORTANT
)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase INSTANCE;

    public abstract AccountDao accountDao();

    public abstract UsersDao UsersDao();

    public abstract InvoicesDao InvoicesDao();

    public abstract ServiceDao  ServiceDao();

    public abstract FeesDao FeesDao();

    public abstract OrgTypeDao OrgTypeDao();

    public abstract OrgDao OrgDao();

    public abstract BankDao BankDao();

    // Executor for background database operations
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(4);
    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "alena_pos.db"
            ).build();
        }
        return INSTANCE;
    }
}

