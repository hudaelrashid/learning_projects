package sd.alena.alenapos.ui.reports;


import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import java.util.List;
import java.util.Locale;

import sd.alena.alenapos.R;
import sd.alena.alenapos.data.model.report.InvoiceDetailsModel;;


public class DetailedReportAdapter
        extends RecyclerView.Adapter<DetailedReportAdapter.ViewHolder>{


    private List<InvoiceDetailsModel> list;


    public DetailedReportAdapter(List<InvoiceDetailsModel> list){
        this.list=list;
    }



    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {


        View view =
                LayoutInflater.from(parent.getContext())
                        .inflate(
                                R.layout.item_invoice_detail,
                                parent,
                                false);


        return new ViewHolder(view);
    }



    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {


        InvoiceDetailsModel model =
                list.get(position);


        holder.txtNo.setText(String.valueOf(position + 1));
        holder.txtNo.setSingleLine(true);

        holder.txtDate.setText(model.getInvoiceDate());
        holder.txtDate.setSingleLine(true);
        holder.txtType.setText(getPaymentTypeName(model.getPaymentType()));
        Log.d("Amount", String.valueOf(model.getAmount()));
        holder.txtAmount.setText(
                String.format(Locale.getDefault(), "%,.2f", model.getAmount())
        );


    }



    @Override
    public int getItemCount() {
        return list.size();
    }


    private String getPaymentTypeName(String type) {

        switch (type) {
            case "1":
                return "QR";

            case "2":
                return "Card";

            case "3":
                return "Cash";

            case "4":
                return "Manual";

            default:
                return "Unknown";
        }
    }

    static class ViewHolder extends RecyclerView.ViewHolder{


        TextView txtNo;
        TextView txtDate;
        TextView txtType;
        TextView txtAmount;



        public ViewHolder(@NonNull View itemView) {
            super(itemView);


            txtNo =
                    itemView.findViewById(R.id.txtInvoiceNo);

            txtDate =
                    itemView.findViewById(R.id.txtDate);

            txtType =
                    itemView.findViewById(R.id.txtPaymentType);

            txtAmount =
                    itemView.findViewById(R.id.txtAmount);

        }
    }

}
