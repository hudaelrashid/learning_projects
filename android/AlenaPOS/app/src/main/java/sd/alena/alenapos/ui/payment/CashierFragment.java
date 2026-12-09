/**
 * Cashier Fragment
 *
 * This fragment represents the main cashier screen of the POS application.
 * It provides a calculator-style interface for entering transaction amounts
 * and initiating payment transactions.
 *
 * Responsibilities:
 * - Handle numeric input and arithmetic operations.
 * - Calculate and display transaction amounts.
 * - Validate payment amount before proceeding.
 * - Navigate to available payment methods.
 * - Open the application navigation drawer.
 * - Reset QR scan activity state when opened.
 * - Handle back navigation behavior.
 *
 * Payment Flow:
 * 1. Cashier enters transaction amount.
 * 2. System calculates and validates the amount.
 * 3. Cashier selects payment method.
 * 4. Payment process continues through the selected channel.
 *
 * Supported Operations:
 * - Addition
 * - Subtraction
 * - Multiplication
 * - Division
 * - Decimal values
 */
package sd.alena.alenapos.ui.payment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.snackbar.Snackbar;

import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityCashierBinding;

import sd.alena.alenapos.utils.Calculator;
import sd.alena.alenapos.utils.General;

public class CashierFragment extends Fragment {

    private ActivityCashierBinding binding;

    private final StringBuilder expression = new StringBuilder();
    private final StringBuilder currentNumber = new StringBuilder();
    private final Calculator calculator = new Calculator();

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        binding = ActivityCashierBinding.inflate(inflater, container, false);
        backPressedDispatcher();
        setupButtons();
        updateDisplay();
        setAmount();
        binding.btnNavigator.setOnClickListener(v -> {
            General.openDrawer(requireActivity());
        });
        return binding.getRoot();
    }
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
    }

    private void setupButtons() {
        binding.btn0.setOnClickListener(v -> onNumber("0"));
        binding.btn1.setOnClickListener(v -> onNumber("1"));
        binding.btn2.setOnClickListener(v -> onNumber("2"));
        binding.btn3.setOnClickListener(v -> onNumber("3"));
        binding.btn4.setOnClickListener(v -> onNumber("4"));
        binding.btn5.setOnClickListener(v -> onNumber("5"));
        binding.btn6.setOnClickListener(v -> onNumber("6"));
        binding.btn7.setOnClickListener(v -> onNumber("7"));
        binding.btn8.setOnClickListener(v -> onNumber("8"));
        binding.btn9.setOnClickListener(v -> onNumber("9"));
        binding.btn00.setOnClickListener(v -> onNumber("00"));
        binding.btnDot.setOnClickListener(v -> onDot());
        binding.btnPlus.setOnClickListener(v -> onOperator('+'));
        binding.btnMinus.setOnClickListener(v -> onOperator('-'));
        binding.btnMultiply.setOnClickListener(v -> onOperator('*'));
        binding.btnDivide.setOnClickListener(v -> onOperator('/'));

        binding.btnBack.setOnClickListener(v -> onBackspace());
        binding.btnPay.setOnClickListener(v -> onPay());
    }

    // --- Same logic as before (unchanged) ---
    private void setAmount(){
        if (getArguments() != null) {
            double amount = getArguments().getDouble("amount");
            if (amount <= 0){
                binding.txtAmount.setText("0");
            }else{
                if (amount == (long) amount) {
                    onNumber(String.valueOf((long) amount));
                } else {
                    onNumber(String.valueOf(amount)); // keep decimals
                }


            }
        }else{
            binding.txtAmount.setText("0");
        }
    }
    private void onNumber(String value) {
        currentNumber.append(value);
        updateDisplay();
    }

    private void onDot() {
        if (!currentNumber.toString().contains(".")) {
            if (currentNumber.length() == 0) currentNumber.append("0");
            currentNumber.append(".");
        }
        updateDisplay();
    }

    private void onOperator(char operator) {
        if (currentNumber.length() > 0) {
            expression.append(currentNumber);
            expression.append(operator);
            currentNumber.setLength(0); // clear only after appending
        } else if (expression.length() > 0) {
            // Replace last operator if pressed twice
            expression.setCharAt(expression.length() - 1, operator);
        }
        updateDisplay();
    }

    private void onBackspace() {
        if (currentNumber.length() > 0) {
            currentNumber.deleteCharAt(currentNumber.length() - 1);
        } else if (expression.length() > 0) {
            expression.deleteCharAt(expression.length() - 1);
        }
        updateDisplay();
    }

    private void onPay() {
        double amount = evaluate();
        if (amount <= 0) {
            Snackbar.make(requireView(), "Invalid amount", Snackbar.LENGTH_SHORT).show();
            return;
        }
        Intent intent = new Intent(
                requireActivity(),
                PayTypesActivity.class
        );
        intent.putExtra("amount", amount);
        startActivity(intent);
        requireActivity().finish();
    }

    private void updateDisplay() {

        double result = new Calculator().evaluate(expression.toString() + currentNumber);
        if(result == 0) {
            binding.txtCalculation.setText("0");
            expression.replace(0, expression.length(), "");
            currentNumber.replace(0, currentNumber.length(), "");
        }else{
            binding.txtCalculation.setText(expression.toString() + currentNumber);}
        if (result == (long) result) {
            binding.txtAmount.setText(String.valueOf((long) result));
        } else {
            binding.txtAmount.setText(String.valueOf(result));
        }
    }

    private double evaluate() {
        try {
            return calculator.evaluate(
                    (expression.toString() + currentNumber).replace("X", "*")
            );
        } catch (Exception e) {
            return 0;
        }
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == 'X' || c == '/';
    }
    private void backPressedDispatcher() {
        requireActivity().getOnBackPressedDispatcher().addCallback(
                getViewLifecycleOwner(),
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {
                        requireActivity().finish();
                    }
                }
        );
    }

}
