package sd.alena.alenapos.ui.reports;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import sd.alena.alenapos.data.model.report.BankModel;
import sd.alena.alenapos.data.model.report.ReportFilterDBModel;
import sd.alena.alenapos.data.model.report.ReportFilterModel;
import sd.alena.alenapos.data.model.report.UserModel;
import sd.alena.alenapos.databinding.ActivityReportsFilterBinding;
import sd.alena.alenapos.utils.DateUtils;
import sd.alena.alenapos.utils.General;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.snackbar.Snackbar;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ReportsFragment extends Fragment {

    private ActivityReportsFilterBinding binding;
    private ReportFilterModel filterModel;
    private ReportFilterDBModel viewModel;
    private static final String SUMMARY = "Summary";
    private static final String DETAILED = "Detailed";
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        binding = ActivityReportsFilterBinding.inflate(inflater, container, false);
        filterModel = new ReportFilterModel();
        viewModel = new ViewModelProvider(this).get(ReportFilterDBModel.class);
        initializeViews();
        initializeListeners();
        return binding.getRoot();
    }
    private void initializeViews() {
        setupReportTypeSpinner();
        setupPaymentTypeSpinner();
        setupBankSpinner();
        setupUserSpinner();
        setupInvoiceStatusSpinner();
        setupGroupingSpinner();
        setDefaultValues();
        configureSummaryMode();
    }
    private void initializeListeners() {
        binding.btnNavigator.setOnClickListener(v -> {
            General.openDrawer(requireActivity());
        });
        binding.btnShow.setOnClickListener(v -> {
            if (!validateDates()) {
                return;
            }
             buildFilterModel();
            if (SUMMARY.equals(filterModel.getReportType())) {
                openSummaryReport();
            } else {
                openDetailedReport();
            }
        });
        binding.spReportType.setOnItemClickListener((parent, view, position, id) -> {
                    String reportType = parent.getItemAtPosition(position).toString();
                    if ("Summary".equals(reportType)) {
                        configureSummaryMode();
                    } else {
                        configureDetailedMode();
                    }
                });
        binding.edtFromDate.setFocusable(false);
        binding.edtToDate.setFocusable(false);
        binding.edtFromDate.setClickable(true);
        binding.edtToDate.setClickable(true);
        binding.edtFromDate.setOnClickListener(v -> showDatePicker(true));
        binding.edtToDate.setOnClickListener(v -> showDatePicker(false));
    }

    private void configureSummaryMode() {
        disableDropdown(binding.spPaymentType);
        disableDropdown(binding.spBank);
        disableDropdown(binding.spUser);
        disableDropdown(binding.spInvoiceStatus);
        disableDropdown(binding.spGrouping);
        setPaymentTypeEnabled(false);
        setInvoiceStatusEnabled(false);
        setBankEnabled(false);
        setUserEnabled(false);
        setGroupingEnabled(false);
        binding.spPaymentType.setText("All", false);
        binding.spBank.setText("All", false);
        binding.spUser.setText("All", false);
        binding.spInvoiceStatus.setText("Paid", false);
        binding.spGrouping.setText("Payment Type", false);
    }

    private void configureDetailedMode() {

        disableDropdown(binding.spPaymentType);
        disableDropdown(binding.spInvoiceStatus);
        disableDropdown( binding.spGrouping);
        setPaymentTypeEnabled(false);
        setInvoiceStatusEnabled(false);
        setBankEnabled(true);
        setUserEnabled(true);
        setGroupingEnabled(false);
        binding.spBank.setEnabled(true);
        binding.spUser.setEnabled(true);
        binding.spGrouping.setSelection(0);
        binding.spBank.setSelection(0);
        binding.spUser.setSelection(0);
        binding.spPaymentType.setSelection(0);
        binding.spInvoiceStatus.setSelection(1);

    }
    private void setDefaultValues() {
        String today = DateUtils.getCurrentDate();
        binding.spReportType.setText("Summary", false);
        binding.spPaymentType.setText("All", false);
        binding.spBank.setText("All", false);
        binding.spUser.setText("All", false);
        binding.spInvoiceStatus.setText("Paid", false);
        binding.spGrouping.setText(   "Payment Type",    false );
        binding.edtFromDate.setText(today);
        binding.edtToDate.setText(today);
    }

    private void buildFilterModel() {

        // Get selected bank object
        BankModel selectedBank =
                (BankModel) binding.spBank.getTag();


        // Get selected user object
        UserModel selectedUser =
                (UserModel) binding.spUser.getTag();



        if (selectedBank != null) {

            filterModel.setBankId(
                    selectedBank.getBankId()
            );


            // for display
            filterModel.setBank(
                    selectedBank.getBankName()
            );
        }



        if (selectedUser != null) {

            filterModel.setUserId(
                    selectedUser.getUserId()
            );


            // for display
            filterModel.setUser(
                    selectedUser.getUserName()
            );
        }



        filterModel.setReportType(
                binding.spReportType.getText()
                        .toString()
                        .trim()
        );


        filterModel.setPaymentType(
                binding.spPaymentType.getText()
                        .toString()
                        .trim()
        );



        filterModel.setInvoiceStatus(
                binding.spInvoiceStatus.getText()
                        .toString()
                        .trim()
        );


        filterModel.setGrouping(
                binding.spGrouping.getText()
                        .toString()
                        .trim()
        );



        filterModel.setFromDate(
                binding.edtFromDate.getText()
                        .toString()
                        .trim()
        );


        filterModel.setToDate(
                binding.edtToDate.getText()
                        .toString()
                        .trim()
        );    }


    private void setupReportTypeSpinner() {
        String[] reportTypes = {"Summary", "Detailed"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        requireContext(),
                        android.R.layout.simple_list_item_1,
                        reportTypes);
        binding.spReportType.setAdapter(adapter);
    }
    private void setupPaymentTypeSpinner() {
        String[] paymentTypes = {"All", "QR", "Card", "Cash","Manual"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        requireContext(),
                        android.R.layout.simple_list_item_1,
                        paymentTypes);
        binding.spPaymentType.setAdapter(adapter);
    }
    private void setupBankSpinner(){
        viewModel.getBanksNameAndId().observe(getViewLifecycleOwner(), banks -> {
            List<BankModel> bankList = new ArrayList<>();
            BankModel BankModel = new BankModel(0, "All");
            bankList.add(BankModel);
            if(banks != null){
                bankList.addAll(banks);
            }
            ArrayAdapter<BankModel> adapter = new ArrayAdapter<>(
                    requireContext(),
                    android.R.layout.simple_list_item_1,
                    bankList
            );
            binding.spBank.setAdapter(adapter);

            binding.spBank.setOnItemClickListener(
                    (parent, view, position, id) -> {

                        BankModel bank =
                                bankList.get(position);


                        binding.spBank.setTag(bank);

                    });
        });
    }
    private void setupUserSpinner() {
        viewModel.getUsersNameAndId().observe(getViewLifecycleOwner(), usersName -> {
            List<UserModel> UsersNameList = new ArrayList<>();
            UsersNameList.add(new UserModel(0, "All"));
            if(usersName != null){
                UsersNameList.addAll(usersName);
            }
            ArrayAdapter<UserModel> adapter = new ArrayAdapter<>(
                    requireContext(),
                    android.R.layout.simple_list_item_1,
                    UsersNameList
            );
            binding.spUser.setAdapter(adapter);
            binding.spUser.setOnItemClickListener(
                    (parent, view, position, id) -> {


                        UserModel user =
                                UsersNameList.get(position);


                        binding.spUser.setTag(user);


                    });

        });
    }

    private void setupInvoiceStatusSpinner() {
        String[] statuses = {"All", "Paid", "Unpaid", "Canceled"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        requireContext(),
                        android.R.layout.simple_list_item_1,
                        statuses);
        binding.spInvoiceStatus.setAdapter(adapter);
    }
    private void setupGroupingSpinner() {

        String[] groupingOptions = {"Payment Type", "Bank", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        requireContext(),
                        android.R.layout.simple_list_item_1,
                        groupingOptions
                );

        binding.spGrouping.setAdapter(adapter);
    }


    private void openSummaryReport() {
        Intent intent = new Intent(requireActivity(), SummaryReportActivity.class);
        intent.putExtra("fromDate", filterModel.getFromDate());
        intent.putExtra("toDate", filterModel.getToDate());
        intent.putExtra("bankId", filterModel.getBankId());
        intent.putExtra("userId", filterModel.getUserId());
        // Names for display
        intent.putExtra("bankName", filterModel.getBank());
        intent.putExtra("userName", filterModel.getUser());
        intent.putExtra("invoiceStatus", filterModel.getInvoiceStatus());
        startActivity(intent);
    }

    private void openDetailedReport() {
        Intent intent = new Intent(requireActivity(), DetailedReportActivity.class);
        intent.putExtra("fromDate", filterModel.getFromDate());
        intent.putExtra("toDate", filterModel.getToDate());
        intent.putExtra("paymentType", filterModel.getPaymentType());
        intent.putExtra("bankId", filterModel.getBankId());
        intent.putExtra("userId", filterModel.getUserId());
        // Names for display
        intent.putExtra("bankName", filterModel.getBank());
        intent.putExtra("userName", filterModel.getUser());
        intent.putExtra("invoiceStatus", filterModel.getInvoiceStatus());
        startActivity(intent);
    }

    private void showDatePicker(boolean isFromDate) {
        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                        .setTitleText("Select Date")
                        .build();
        datePicker.addOnPositiveButtonClickListener(selection -> {
            String selectedDate = new SimpleDateFormat(
                            "dd/MM/yyyy",
                            Locale.getDefault()).format(new Date(selection));

            if (isFromDate) {
                binding.edtFromDate.setText(selectedDate);
            } else {
                binding.edtToDate.setText(selectedDate);
            }

        });
        datePicker.show(getParentFragmentManager(), "DATE_PICKER");
    }

    private boolean validateDates() {
        String fromDate = binding.edtFromDate.getText().toString().trim();
        String toDate = binding.edtToDate.getText().toString().trim();
        if (fromDate.isEmpty()) {
            Snackbar.make(
                    binding.getRoot(),
                    "Please select From Date",
                    Snackbar.LENGTH_LONG
            ).show();
            binding.edtFromDate.requestFocus();
            return false;
        }
        if (toDate.isEmpty()) {
            Snackbar.make(
                    binding.getRoot(),
                    "Please select To Date",
                    Snackbar.LENGTH_LONG
            ).show();
            binding.edtToDate.requestFocus();
            return false;
        }
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(
                            "dd/MM/yyyy",
                            java.util.Locale.getDefault());
            java.util.Date from = sdf.parse(fromDate);
            java.util.Date to = sdf.parse(toDate);
            if (from.after(to)) {
                Snackbar.make(
                        binding.getRoot(),
                        "From Date cannot be greater than To Date",
                        Snackbar.LENGTH_LONG
                ).show();
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    private void disableDropdown(AutoCompleteTextView view) {

        view.setKeyListener(null);       // prevent typing
        view.setClickable(false);        // prevent click
        view.setFocusable(false);        // prevent focus
        view.setCursorVisible(false);
        view.setLongClickable(false);
        view.setEnabled(false);
        view.setOnClickListener(null);
        view.setOnTouchListener((v, event) -> true); // consume touch

    }

    private void setInvoiceStatusEnabled(boolean enabled) {

        if (enabled) {

            binding.spInvoiceStatus.setOnTouchListener(null);

            binding.layoutInvoiceStatus.setEndIconOnClickListener(v ->
                    binding.spInvoiceStatus.showDropDown());

        } else {

            binding.spInvoiceStatus.setOnTouchListener((v, event) -> true);

            binding.layoutInvoiceStatus.setEndIconOnClickListener(v -> {});
        }
    }

    private void setBankEnabled(boolean enabled) {

        if (enabled) {

            binding.spBank.setOnTouchListener(null);

            binding.layoutBank.setEndIconOnClickListener(v ->
                    binding.spBank.showDropDown());

        } else {

            binding.spBank.setOnTouchListener((v, event) -> true);

            binding.layoutBank.setEndIconOnClickListener(v -> {});
        }
    }
    private void setUserEnabled(boolean enabled) {

        if (enabled) {

            binding.spUser.setOnTouchListener(null);

            binding.layoutUser.setEndIconOnClickListener(v ->
                    binding.spUser.showDropDown());

        } else {

            binding.spUser.setOnTouchListener((v, event) -> true);

            binding.layoutUser.setEndIconOnClickListener(v -> {});
        }
    }

    private void setPaymentTypeEnabled(boolean enabled) {

        if (enabled) {

            binding.spPaymentType.setOnTouchListener(null);

            binding.layoutPaymentType.setEndIconOnClickListener(v ->
                    binding.spPaymentType.showDropDown());

        } else {

            binding.spPaymentType.setOnTouchListener((v, event) -> true);

            binding.layoutPaymentType.setEndIconOnClickListener(v -> {});
        }
    }

    private void setGroupingEnabled(boolean enabled) {

        if (enabled) {

            binding.spGrouping.setOnTouchListener(null);

            binding.layoutGrouping.setEndIconOnClickListener(v ->
                    binding.spGrouping.showDropDown());

        } else {

            binding.spGrouping.setOnTouchListener((v, event) -> true);

            binding.layoutGrouping.setEndIconOnClickListener(v -> {});
        }
    }



}