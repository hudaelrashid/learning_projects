package sd.alena.alenapos.ui.users;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import sd.alena.alenapos.R;
import sd.alena.alenapos.data.model.users.User;
import sd.alena.alenapos.ui.users.OnUserEditClickListener;

public class UsersAdapter
        extends ListAdapter<User, UsersAdapter.ViewHolder> {

    public interface OnEditClickListener {
        void onEdit(User user);
    }

    private final OnEditClickListener listener;

    public UsersAdapter(OnEditClickListener listener) {
        super(DIFF_CALLBACK);
        this.listener = listener;
    }

    private static final DiffUtil.ItemCallback<User> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<User>() {
                @Override
                public boolean areItemsTheSame(@NonNull User oldItem,
                                               @NonNull User newItem) {
                    return oldItem.getId() == newItem.getId();
                }

                @Override
                public boolean areContentsTheSame(User oldItem, User newItem) {
                    return oldItem.getUserName().equals(newItem.getUserName())
                            && oldItem.getSuspended() == newItem.getSuspended()
                            && String.valueOf(oldItem.getPermissions())
                            .equals(String.valueOf(newItem.getPermissions()));
                }
            };

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_user, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvName;
        TextView tvNo;
        ImageView ivEdit;

        ViewHolder(View itemView) {
            super(itemView);
            tvNo = itemView.findViewById(R.id.tvUserNo);
            tvName = itemView.findViewById(R.id.tvUserName);
            ivEdit = itemView.findViewById(R.id.ivEdit);
        }

        void bind(User user) {
            tvNo.setText(user.getNo());
            tvName.setText(user.getUserName());
            if (user.getUserName().equalsIgnoreCase("admin")) {
                ivEdit.setVisibility(View.GONE);
            } else {
                ivEdit.setVisibility(View.VISIBLE);
            }
            if (user.getSuspended() == 1) {
                itemView.setBackgroundColor(
                        itemView.getContext().getColor(R.color.user_logedin_red)
                );
            } else {
                itemView.setBackgroundColor(
                        itemView.getContext().getColor(android.R.color.transparent)
                );
            }
            ivEdit.setOnClickListener(v ->
                    listener.onEdit(user)
            );
        }
    }
}
