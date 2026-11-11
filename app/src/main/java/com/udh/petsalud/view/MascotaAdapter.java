package com.udh.petsalud.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.petsalud.R;
import com.udh.petsalud.model.Mascota;

import java.util.List;

public class MascotaAdapter extends RecyclerView.Adapter<MascotaAdapter.MascotaViewHolder> {

    public interface OnMascotaClickListener {
        void onMascotaClick(Mascota mascota);
    }

    public interface OnMascotaLongClickListener {
        void onMascotaLongClick(Mascota mascota);
    }

    private final List<Mascota> mascotas;
    private final OnMascotaClickListener listener;
    private final OnMascotaLongClickListener longListener;

    public MascotaAdapter(List<Mascota> mascotas, OnMascotaClickListener listener,
                          OnMascotaLongClickListener longListener) {
        this.mascotas = mascotas;
        this.listener = listener;
        this.longListener = longListener;
    }

    @NonNull
    @Override
    public MascotaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mascota, parent, false);
        return new MascotaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull MascotaViewHolder holder, int position) {
        final Mascota m = mascotas.get(position);
        holder.tvNombre.setText(m.getNombre());
        holder.tvEspecieRaza.setText(holder.itemView.getContext()
                .getString(R.string.fila_especie_raza, m.getEspecie(), m.getRaza()));
        holder.tvEdadPeso.setText(holder.itemView.getContext()
                .getString(R.string.fila_edad_peso, m.getEdad(), m.getPesoKg()));

        holder.itemView.setOnClickListener(v -> listener.onMascotaClick(m));
        holder.itemView.setOnLongClickListener(v -> {
            longListener.onMascotaLongClick(m);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return mascotas.size();
    }

    static class MascotaViewHolder extends RecyclerView.ViewHolder {
        final TextView tvNombre;
        final TextView tvEspecieRaza;
        final TextView tvEdadPeso;

        MascotaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreMascota);
            tvEspecieRaza = itemView.findViewById(R.id.tvEspecieRaza);
            tvEdadPeso = itemView.findViewById(R.id.tvEdadPeso);
        }
    }
}