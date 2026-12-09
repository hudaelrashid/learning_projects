/**
 * System Users Fragment
 *
 * This fragment manages the system users administration screen.
 *
 * Responsibilities:
 * - Display the list of registered system users.
 * - Load users data from the local database using UsersDBViewModel.
 * - Observe user changes through LiveData.
 * - Convert database entities (UsersEntity) into UI models (User).
 * - Display users using RecyclerView.
 * - Allow administrators to add new users.
 * - Allow administrators to edit existing users.
 * - Handle navigation drawer opening.
 *
 * Data Flow:
 * 1. Fragment initializes UsersDBViewModel.
 * 2. ViewModel retrieves users from the local database.
 * 3. LiveData notifies the fragment when data changes.
 * 4. UsersEntity objects are mapped into User models.
 * 5. RecyclerView adapter updates the displayed user list.
 *
 * Navigation:
 * - Add User:
 *      Opens AddUserActivity.
 *
 * - Edit User:
 *      Opens EditUserActivity and passes selected user data.
 *
 * Architecture:
 * - MVVM Pattern
 * - View: SystemUsersFragment
 * - ViewModel: UsersDBViewModel
 * - Model: UsersEntity / User
 *
 * Components:
 * - RecyclerView: Displays users list.
 * - UsersAdapter: Handles user item rendering and interaction.
 * - Activity Result API: Receives results from add/edit user screens.
 */
package sd.alena.alenapos.ui.users;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.List;

import sd.alena.alenapos.data.local.entity.UsersEntity;
import sd.alena.alenapos.data.model.users.User;
import sd.alena.alenapos.databinding.ActivitySystemUsersBinding;
import sd.alena.alenapos.utils.General;

public class SystemUsersFragment extends Fragment {

    private ActivitySystemUsersBinding binding;
    private UsersAdapter adapter;
    private UsersDBViewModel dbViewModel;

    private final ActivityResultLauncher<Intent> addEditLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == Activity.RESULT_OK) {
                            // No need to manually refresh; LiveData observer handles it
                        }
                    }
            );

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {
        binding = ActivitySystemUsersBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupViewModels();
        setupRecyclerView();
        setupListeners();
        observeUsers();
    }

    private void setupViewModels() {
        dbViewModel = new ViewModelProvider(this).get(UsersDBViewModel.class);
    }

    private void setupRecyclerView() {
        adapter = new UsersAdapter(this::openEditUser);
        binding.rvUsers.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvUsers.setAdapter(adapter);
    }

    private void setupListeners() {
        binding.btnNavigator.setOnClickListener(v -> General.openDrawer(requireActivity()));
        binding.btnAddUser.setOnClickListener(v -> openAddUser());
    }

    private void observeUsers() {
        dbViewModel.getUsers().observe(getViewLifecycleOwner(), entities -> {
            Log.d("USERS", "count = " + entities.size());
            List<User> users = mapEntitiesToUsers(entities);
            adapter.submitList(users);
        });
    }

    private void openAddUser() {
        Intent intent = new Intent(requireContext(), AddUserActivity.class);
        addEditLauncher.launch(intent);
    }

    private void openEditUser(User user) {
        Intent intent = new Intent(requireContext(), EditUserActivity.class);
        intent.putExtra("USER", user);
        addEditLauncher.launch(intent);
    }

    // Mapping UsersEntity -> User
    private List<User> mapEntitiesToUsers(List<UsersEntity> entities) {
        return UserMapper.mapEntities(entities); // Assuming you have this mapper
    }
}
