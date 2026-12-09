/**
 * Data Access Object (DAO) for the Invoice table.
 *
 * This interface provides database operations for invoice records,
 * including creating, updating, deleting, retrieving invoices,
 * calculating payment totals, and generating detailed reports.
 * It is used by the application to manage payment transactions
 * and reporting functionality.
 */
package sd.alena.alenapos.data.local.deo;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import sd.alena.alenapos.data.local.entity.InvoicesEntity;
import sd.alena.alenapos.data.model.report.InvoiceDetailsModel;

@Dao
public interface InvoicesDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(InvoicesEntity entity);

    @Query("SELECT * FROM tbl_invoices WHERE InvoiceNo = :InvoiceNo")
    LiveData<InvoicesEntity> getByInvoiceNo(String InvoiceNo);

    @Query("SELECT * FROM tbl_invoices")
    List<InvoicesEntity> getInvoices();

    @Query("DELETE FROM tbl_invoices")
    void deleteAll();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<InvoicesEntity> list);

    @Query("UPDATE tbl_invoices SET VoucherNo = :voucherNo, Paid = 1, PublicInvoiceID =:PublicInvoiceID,BankID =:bankID  WHERE InvoiceNo = :invoiceNo")
    void updateInvoice(
            String invoiceNo,
            String voucherNo,
            int PublicInvoiceID,
            String bankID
    );

    @Query(
            "SELECT IFNULL(SUM(Amount),0) " +
                    "FROM tbl_invoices " +
                    "WHERE PayType = :payType " +
                    "AND Paid = 1 " +
                    "AND Canceled = 0"
    )
    double getTotalByPayType(int payType);

    @Query(
            "SELECT IFNULL(SUM(Amount),0) " +
                    "FROM tbl_invoices " +
                    "WHERE PayType = :payType " +
                    "AND Paid = 1 " +
                    "AND Canceled = 0 " +
                    "AND InvoiceDate BETWEEN :fromDate AND :toDate"
    )
    double getTotalAmountByPayType(
            int payType,
            String fromDate,
            String toDate
    );

    @Query(
            "SELECT IFNULL(SUM(Amount),0) " +
                    "FROM tbl_invoices " +
                    "WHERE PayType = :payType " +
                    "AND Paid = 1 " +
                    "AND Canceled = 0 " +
                    "AND InvoiceDate BETWEEN :fromDate AND :toDate " +
                    "AND (:bank = 'All' OR BankID = :bank) " +
                    "AND (:user = 'All' OR UserID = :user) "
    )
    double getTotalAmount(
            String fromDate,
            String toDate,
            String bank,
            String user,
            String payType
    );

    @Query(
            "SELECT " +
                    "InvoiceNo AS invoiceNo, " +
                    "InvoiceDate AS invoiceDate, " +
                    "PayType AS paymentType, " +
                    "Amount AS amount " +
                    "FROM tbl_invoices " +
                    "WHERE InvoiceDate BETWEEN :fromDate AND :toDate " +
                    "AND (:paymentType='All' OR PayType=:paymentType) " +
                    "AND (:bank=0 OR BankID=:bank) " +
                    "AND (:user=0 OR UserID=:user) " +
                    "AND Paid = 1 " +
                    "AND Canceled = 0 " +
                    "ORDER BY InvoiceDate"
    )
    List<InvoiceDetailsModel> getDetailedReport(
            String fromDate,
            String toDate,
            String paymentType,
            int bank,
            int user
    );
}
