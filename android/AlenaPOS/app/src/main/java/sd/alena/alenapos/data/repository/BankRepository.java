/**
 * Repository responsible for providing bank data from the local database.
 *
 * <p>This repository acts as an intermediary between the application's
 * ViewModels and the Room database. It exposes bank information required
 * by the presentation layer without exposing direct access to the DAO.</p>
 */

package sd.alena.alenapos.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;

import java.util.List;

import sd.alena.alenapos.data.local.db.AppDatabase;
import sd.alena.alenapos.data.local.deo.BankDao;
import sd.alena.alenapos.data.model.report.BankModel;

public class BankRepository {
    private BankDao bankDao;
    public BankRepository(Context context){
        bankDao = AppDatabase.getInstance(context).BankDao();
    }
    public LiveData<List<BankModel>> getBanksNameAndId(){
        return bankDao.getBanksNameAndId();
    }

}
