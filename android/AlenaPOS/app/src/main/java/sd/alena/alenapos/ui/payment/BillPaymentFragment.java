/**
 * Bill Payment Fragment
 *
 * This fragment displays available bill payment service categories
 * and allows users to select a service provider category.
 *
 * Responsibilities:
 * - Display bill payment services using RecyclerView.
 * - Organize services in a grid layout.
 * - Handle service item selection.
 * - Open the navigation drawer.
 * - Reset QR scan activity state when the fragment is created.
 * - Manage back button behavior.
 *
 * Supported service categories:
 * - Electricity
 * - Telecom and Internet
 * - Government Services
 * - Universities and Colleges
 * - Schools and Education
 * - Transport and Airlines
 * - Electronic Services
 * - Fuel Companies
 */
package sd.alena.alenapos.ui.payment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

import sd.alena.alenapos.R;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityBillPaymentBinding;
import sd.alena.alenapos.databinding.ActivityCashierBinding;
import sd.alena.alenapos.ui.payment.billpayment.ServiceItem;
import sd.alena.alenapos.ui.payment.billpayment.ServicesAdapter;
import sd.alena.alenapos.utils.General;

public class BillPaymentFragment extends Fragment {
    private ActivityBillPaymentBinding binding;
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        binding = ActivityBillPaymentBinding.inflate(inflater, container, false);
        backPressedDispatcher();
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
    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState
    ) {
        super.onViewCreated(view, savedInstanceState);
        // 2️⃣ SAFE to access RecyclerView here
        setupRecycler();
    }

    private void setupRecycler() {
        binding.recyclerServices.setLayoutManager(
                new GridLayoutManager(requireContext(), 2));

        ServicesAdapter adapter =
                new ServicesAdapter(createServices(), this::onServiceSelected);

        binding.recyclerServices.setAdapter(adapter);
    }
    private List<ServiceItem> createServices() {
        List<ServiceItem> list = new ArrayList<>();

        list.add(new ServiceItem("Electricity Companies", R.drawable.electricity,
                0xFFFF6F6F, ServiceItem.Type.ELECTRICITY));

        list.add(new ServiceItem("Telecom & Internet", R.drawable.telecom,
                0xFF7B5CFF, ServiceItem.Type.TELECOM));

        list.add(new ServiceItem("Government Services", R.drawable.government,
                0xFF00D4A4, ServiceItem.Type.GOVERNMENT));

        list.add(new ServiceItem("Universities & Colleges", R.drawable.university,
                0xFF2EC5FF, ServiceItem.Type.UNIVERSITY));

        list.add(new ServiceItem("Schools & Education", R.drawable.education,
                0xFF5C65FF, ServiceItem.Type.EDUCATION));

        list.add(new ServiceItem("Transport & Airlines", R.drawable.transport,
                0xFF96DA47, ServiceItem.Type.TRANSPORT));

        list.add(new ServiceItem("Electronic & Services", R.drawable.services,
                0xFFF7C948, ServiceItem.Type.SERVICES));

        list.add(new ServiceItem("Fuel Companies", R.drawable.fuel,
                0xFFFF5DC8, ServiceItem.Type.FUEL));

        return list;
    }

    private void onServiceSelected(ServiceItem item) {
        Snackbar.make(requireView(),
                        "Coming soon...",
                        Snackbar.LENGTH_SHORT).show();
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