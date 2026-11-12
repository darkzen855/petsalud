package com.udh.petsalud.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.petsalud.R;
import com.udh.petsalud.model.Tratamiento;

import java.util.List;

public class TratamientoAdapter extends RecyclerView.Adapter<TratamientoAdapter.TratamientoViewHolder> {

    public interface OnTratamientoLongClickListener {
        void onTratamientoLongClick(Tratamiento tratamiento);
    }

    private final List<Tratamiento> tratamientos;
    private final OnTratamientoLongClickListener listener;

    public TratamientoAdapter(List<Tratamiento> tratamientos, OnTratamientoLongClickListener listener) {
        this.tratamientos = tratamientos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TratamientoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tratamiento, parent, false);
        return new TratamientoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull TratamientoViewHolder holder, int position) {
        final Tratamiento t = tratamientos.get(position);
        holder.tvMedicamento.setText(t.getMedicamento());
        holder.tvMascota.setText(holder.itemView.getContext()
                .getString(R.string.fila_tratamiento_mascota, t.getMascota()));
        holder.tvDetalle.setText(holder.itemView.getContext()
                .getString(R.string.fila_tratamiento_detalle, t.getDosis(), t.getFrecuencia()));
        holder.tvRecordatorio.setText(t.isRecordatorio()
                ? R.string.recordatorio_activo : R.string.recordatorio_inactivo);
        holder.itemView.setOnLongClickListener(v -> {
            listener.onTratamientoLongClick(t);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return tratamientos.size();
    }

    static class TratamientoViewHolder extends RecyclerView.ViewHolder {
        final TextView tvMedicamento;
        final TextView tvMascota;
        final TextView tvDetalle;
        final TextView tvRecordatorio;

        TratamientoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMedicamento = itemView.findViewById(R.id.tvMedicamento);
            tvMascota = itemView.findViewById(R.id.tvTratamientoMascota);
            tvDetalle = itemView.findViewById(R.id.tvTratamientoDetalle);
            tvRecordatorio = itemView.findViewById(R.id.tvTratamientoRecordatorio);
        }
    }
}