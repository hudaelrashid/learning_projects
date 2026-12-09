/**
 * DetailedReportActivity
 *
 * This Activity is responsible for displaying detailed transaction reports.
 *
 * Responsibilities:
 * - Receive report filter parameters from the previous screen.
 * - Display selected filter information such as:
 *      - Date range
 *      - User
 *      - Bank
 *      - Invoice status
 *      - Payment type
 *
 * - Load invoice data from the database through DetailedReportViewModel.
 * - Display transactions in a RecyclerView list.
 * - Allow the user to:
 *      - Share the report as an image.
 *      - Save the report screenshot.
 */
package sd.alena.alenapos.ui.reports;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.ArrayList;

import sd.alena.alenapos.data.model.report.DetailedReportViewModel;
import sd.alena.alenapos.databinding.ActivityDetailedReportBinding;
import sd.alena.alenapos.utils.ScreenShot;

public class DetailedReportActivity extends AppCompatActivity {
    private ActivityDetailedReportBinding binding;
    private String fromDate;
    private String toDate;
    private String userName;
    private String bankName;
    private int bankId;
    private int userId;
    private String invoiceStatus;
    private DetailedReportViewModel viewModel;
    private DetailedReportAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailedReportBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        initData();
        setupRecycler();
        observeData();
        listeners();
    }
    private void initData(){
        bankId = getIntent().getIntExtra("bankId",0);
        userId = getIntent().getIntExtra("userId",0);
        bankName = getIntent().getStringExtra("bankName");
        userName = getIntent().getStringExtra("userName");

        invoiceStatus = getIntent().getStringExtra("invoiceStatus");
        fromDate = getIntent().getStringExtra("fromDate");
        toDate = getIntent().getStringExtra("toDate");
        binding.txtDate.setText("Date from " +fromDate +" to " +toDate);
        if(bankName == null)
            bankName = "All";
        if(userName == null)
            userName = "All";
        if(invoiceStatus == null)
            invoiceStatus = "All";

        if(!userName.equals("All") && !bankName.equals("All"))
         binding.txtFilterInfo.setText("User: " +userName +"\nBank: " +bankName);
        else if(!userName.equals("All"))
            binding.txtFilterInfo.setText("User: " +userName);
        else if(!bankName.equals("All"))
            binding.txtFilterInfo.setText("Bank: " +bankName);
        else
            binding.txtFilterInfo.setText("");


    }

    private void setupRecycler(){
        adapter = new DetailedReportAdapter(new ArrayList<>());
        binding.recyclerInvoices.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerInvoices.setAdapter(adapter);
    }

    private void observeData(){
        viewModel = new ViewModelProvider(this).get(DetailedReportViewModel.class);
        viewModel.reportLiveData.observe(this, data -> {
                    adapter = new DetailedReportAdapter(data);
                    binding.recyclerInvoices.setAdapter(adapter);
                });
        viewModel.loadReport(fromDate, toDate, getIntent().getStringExtra("paymentType"),
                bankId, userId, invoiceStatus);
    }

    private void listeners(){
        binding.btnBack.setOnClickListener(v -> finish());
        binding.btnShare.setOnClickListener(v -> {
            ScreenShot.share(this);
        });

        binding.btnSave.setOnClickListener(v -> {
            ScreenShot.captureAndSave(this, "DetailedReport");
        });
    }

}