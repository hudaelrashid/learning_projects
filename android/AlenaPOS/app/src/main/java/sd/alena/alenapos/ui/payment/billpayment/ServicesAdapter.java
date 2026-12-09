/**
 * Services Adapter
 *
 * RecyclerView adapter responsible for displaying available bill payment
 * services in a grid/list format.
 *
 * Responsibilities:
 * - Bind ServiceItem data to service item views.
 * - Display service title, icon, and background color.
 * - Handle service item click events.
 * - Provide entry and click animations for better user experience.
 *
 * The adapter communicates item selection events through
 * OnItemClickListener interface.
 */

package sd.alena.alenapos.ui.payment.billpayment;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

import sd.alena.alenapos.R;

public class ServicesAdapter
        extends RecyclerView.Adapter<ServicesAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(ServiceItem item);
    }

    private final List<ServiceItem> items;
    private final OnItemClickListener listener;

    public ServicesAdapter(List<ServiceItem> items,
                           OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_service, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ServiceItem item = items.get(position);

        holder.title.setText(item.getTitle());
        holder.icon.setImageResource(item.getIconRes());
        holder.card.setCardBackgroundColor(item.getBackgroundColor());

        // Entry animation
        holder.itemView.setScaleX(0.9f);
        holder.itemView.setScaleY(0.9f);
        holder.itemView.setAlpha(0f);

        holder.itemView.animate()
                .scaleX(1f)
                .scaleY(1f)
                .alpha(1f)
                .setDuration(300)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        holder.itemView.setOnClickListener(v -> {
            v.animate()
                    .scaleX(0.95f)
                    .scaleY(0.95f)
                    .setDuration(80)
                    .withEndAction(() -> {
                        v.animate().scaleX(1f).scaleY(1f).start();
                        listener.onItemClick(item);
                    })
                    .start();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        MaterialCardView card;
        ImageView icon;
        TextView title;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            card = (MaterialCardView) itemView;
            icon = itemView.findViewById(R.id.imgIcon);
            title = itemView.findViewById(R.id.txtTitle);
        }
    }
}
