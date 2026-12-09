/**
 * Summary Report Activity
 *
 * This activity displays a summarized overview of transaction reports
 * within a selected date range.
 *
 * Responsibilities:
 * - Receive report filter parameters from the previous screen.
 * - Load transaction summary data using SummaryReportViewModel.
 * - Display total transaction amount.
 * - Display payment method breakdown:
 *      - QR Payments
 *      - Card Payments
 *      - Cash Payments
 *      - Manual Receipts
 * - Render payment distribution using a Pie Chart.
 * - Dynamically position payment labels around the chart.
 * - Allow users to save the report screenshot.
 * - Allow users to share the generated report screenshot.
 *
 * Data Flow:
 * 1. User selects report criteria (date range, filters).
 * 2. Activity requests summary data from ViewModel.
 * 3. ViewModel retrieves report data from repository/database.
 * 4. Activity observes LiveData changes.
 * 5. UI is updated with totals and chart visualization.
 *
 * Architecture:
 * - MVVM Pattern
 * - View: SummaryReportActivity
 * - ViewModel: SummaryReportViewModel
 * - Model: SummaryReportModel
 *
 * Supported Payment Types:
 * - QR Code Payment
 * - Card Payment
 * - Cash Payment
 * - Manual Payment
 */
package sd.alena.alenapos.ui.reports;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.view.View;

import androidx.lifecycle.ViewModelProvider;

import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;

import java.util.ArrayList;
import java.util.Locale;

import sd.alena.alenapos.data.model.report.SummaryReportViewModel;
import sd.alena.alenapos.databinding.ActivitySummaryReportBinding;
import sd.alena.alenapos.data.model.report.SummaryReportModel;
import sd.alena.alenapos.utils.ScreenShot;

public class SummaryReportActivity extends AppCompatActivity {
    private ActivitySummaryReportBinding binding;
    private SummaryReportViewModel viewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySummaryReportBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        String fromDate = getIntent().getStringExtra("fromDate");
        String toDate = getIntent().getStringExtra("toDate");
        String bank = getIntent().getStringExtra("bank");
        String user = getIntent().getStringExtra("user");
        String invoiceStatus = getIntent().getStringExtra("invoiceStatus");
        binding.txtDate.setText("Date from " + fromDate + " to " + toDate);
        EdgeToEdge.enable(this);
        viewModel = new ViewModelProvider(this).get(SummaryReportViewModel.class);
        observeData();
        viewModel.loadReport(fromDate, toDate);
        listeners();
    }

    private void observeData() {
        viewModel.reportLiveData.observe(
                this,
                report -> {
                    if (report == null) return;
                    showData(report);
                    setupChart(report);
                });
    }

    private void showData(SummaryReportModel report) {

        if (report.cardTotal <= 0) {
            binding.layoutCardLabel.setVisibility(View.GONE);
        } else {
            binding.layoutCardLabel.setVisibility(View.VISIBLE);
        }
        if (report.cashTotal <= 0) {
            binding.layoutCashLabel.setVisibility(View.GONE);
        } else {
            binding.layoutCashLabel.setVisibility(View.VISIBLE);
        }
        if (report.qrTotal <= 0) {
            binding.layoutQrLabel.setVisibility(View.GONE);
        } else {
            binding.layoutQrLabel.setVisibility(View.VISIBLE);
        }
        binding.layoutManualLabel.setVisibility(
                report.manualTotal > 0 ?
                        View.VISIBLE :
                        View.GONE
        );
        binding.txtTotal.setText(formatAmount(report.totalAmount));
        binding.txtQrAmount.setText(formatAmount(report.qrTotal) + " SDG");
        binding.txtCardAmount.setText(formatAmount(report.cardTotal) + " SDG");
        binding.txtCashAmount.setText(formatAmount(report.cashTotal) + " SDG");
        binding.txtManualAmount.setText(formatAmount(report.manualTotal)+" SDG");
    }

    private void setupChart(SummaryReportModel report) {
        ArrayList<PieEntry> entries = new ArrayList<>();
        ArrayList<Integer> colors = new ArrayList<>();
        // QR
        if(report.qrTotal > 0){
            entries.add(new PieEntry((float)report.qrTotal, "QR"));
            colors.add(Color.parseColor("#9CCC65"));
        }
        // CARD
        if(report.cardTotal > 0){
            entries.add(new PieEntry((float)report.cardTotal, "Card"));
            colors.add(Color.parseColor("#5BC0DE"));
        }
        // CASH
        if(report.cashTotal > 0){
            entries.add(new PieEntry((float)report.cashTotal, "Cash"));
            colors.add(Color.parseColor("#F47C6C"));
        }
        // MANUAL
        if(report.manualTotal > 0){
            entries.add(new PieEntry((float)report.manualTotal, "Manual"));
            colors.add(Color.parseColor("#FFD54F"));
        }
        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setColors(colors);
        dataSet.setDrawValues(false);
        PieData data = new PieData(dataSet);
        binding.pieChart.setData(data);
        binding.pieChart.getDescription().setEnabled(false);
        binding.pieChart.getLegend().setEnabled(false);
        binding.pieChart.setDrawHoleEnabled(true);
        binding.pieChart.setHoleRadius(72f);
        binding.pieChart.setTransparentCircleRadius(0);
        binding.pieChart.setRotationEnabled(false);
        binding.pieChart.invalidate();
        binding.pieChart.post(() -> updateLabelPositions(report, entries));
    }

    private void updateLabelPositions(SummaryReportModel report, ArrayList<PieEntry> entries) {
        float total = (float)(report.qrTotal + report.cardTotal + report.cashTotal + report.manualTotal);
        float startAngle = -90f;
        float radius = binding.pieChart.getWidth() * 0.36f;
        float centerX = binding.pieChart.getWidth() / 2f;
        float centerY = binding.pieChart.getHeight() / 2f;
        for (PieEntry entry : entries) {
            float sweepAngle = (entry.getValue() / total) * 360f;
            float middleAngle = startAngle + (sweepAngle / 2f);
            double radians = Math.toRadians(middleAngle);
            float x = (float) (centerX + (radius * Math.cos(radians)));
            float y = (float) (centerY + (radius * Math.sin(radians)));
            // CENTER THE LABEL
            x = x - 70;
            y = y - 35;
            // QR
            if (entry.getLabel().equals("QR")) {
                binding.layoutQrLabel.setX(x);
                binding.layoutQrLabel.setY(y);
                binding.layoutQrLabel.setVisibility(View.VISIBLE);
            }
            // CARD
            else if (entry.getLabel().equals("Card")) {
                binding.layoutCardLabel.setX(x);
                binding.layoutCardLabel.setY(y);
                binding.layoutCardLabel.setVisibility(View.VISIBLE);
            }
            // Cash
            else if (entry.getLabel().equals("Cash")) {
                binding.layoutCashLabel.setX(x);
                binding.layoutCashLabel.setY(y);
                binding.layoutCashLabel.setVisibility(View.VISIBLE);
            }
            else if(entry.getLabel().equals("Manual")){
                binding.layoutManualLabel.setX(x);
                binding.layoutManualLabel.setY(y);
                binding.layoutManualLabel.setVisibility(View.VISIBLE);
            }
            startAngle += sweepAngle;
        }
        // HIDE EMPTY TYPES
        if (report.qrTotal <= 0) {
            binding.layoutQrLabel.setVisibility(View.GONE);
        }
        if (report.cardTotal <= 0) {
            binding.layoutCardLabel.setVisibility(View.GONE);
        }
        if (report.cashTotal <= 0) {
            binding.layoutCashLabel.setVisibility(View.GONE);
        }
        if(report.manualTotal <=0){
            binding.layoutManualLabel.setVisibility(View.GONE);
        }
    }
    private String formatAmount(double amount) {
        return String.format(Locale.getDefault(), "%,.2f", amount);
    }
    private void listeners(){
        binding.btnBack.setOnClickListener(v -> finish());
        binding.btnShare.setOnClickListener(v -> {
            ScreenShot.share(this);
        });
        binding.btnSave.setOnClickListener(v -> {
            ScreenShot.captureAndSave(this, "SummaryReport");
        });
    }

}