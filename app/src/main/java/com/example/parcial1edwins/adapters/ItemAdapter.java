package com.example.parcial1edwins.adapters;

import com.example.parcial1edwins.R;

import android.app.AlertDialog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import com.example.parcial1edwins.database.DBHelper;
import com.example.parcial1edwins.models.Item;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ViewHolder> {

    ArrayList<Item> lista;

    DBHelper db;

    public ItemAdapter(ArrayList<Item> lista) {

        this.lista = lista;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtNombre;
        TextView txtApellido;
        TextView txtEdificio;
        TextView txtHora;

        Button btnEditar;
        Button btnEliminar;

        public ViewHolder(View itemView) {

            super(itemView);

            txtNombre =
                    itemView.findViewById(R.id.txtNombre);

            txtApellido =
                    itemView.findViewById(R.id.txtApellido);

            txtEdificio =
                    itemView.findViewById(R.id.txtEdificio);

            txtHora =
                    itemView.findViewById(R.id.txtHora);

            btnEditar =
                    itemView.findViewById(R.id.btnEditar);

            btnEliminar =
                    itemView.findViewById(R.id.btnEliminar);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(
            ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(
                        R.layout.item_visual,
                        parent,
                        false
                );

        db = new DBHelper(parent.getContext());

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            ViewHolder holder,
            int position) {

        Item item = lista.get(position);

        holder.txtNombre.setText(
                item.getNombre()
        );

        holder.txtApellido.setText(
                item.getApellido()
        );

        holder.txtEdificio.setText(
                item.getEdificio()
        );

        holder.txtHora.setText(
                item.getHora()
        );

        // ELIMINAR

        holder.btnEliminar.setOnClickListener(v -> {

            new AlertDialog.Builder(v.getContext())

                    .setTitle("Eliminar")

                    .setMessage(
                            "¿Desea eliminar el registro?"
                    )

                    .setPositiveButton(
                            "Sí",
                            (dialog, which) -> {

                                db.eliminarItem(
                                        item.getId()
                                );

                                lista.remove(position);

                                notifyItemRemoved(position);

                                Toast.makeText(
                                        v.getContext(),
                                        "Registro eliminado",
                                        Toast.LENGTH_LONG
                                ).show();
                            })

                    .setNegativeButton(
                            "No",
                            null
                    )

                    .show();
        });

        // EDITAR

        holder.btnEditar.setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(
                            v.getContext()
                    );

            View dialogView =
                    LayoutInflater.from(
                            v.getContext()
                    ).inflate(
                            R.layout.dialog_editar,
                            null
                    );

            builder.setView(dialogView);

            EditText editNombre =
                    dialogView.findViewById(
                            R.id.editNombre
                    );

            EditText editApellido =
                    dialogView.findViewById(
                            R.id.editApellido
                    );

            EditText editHora =
                    dialogView.findViewById(
                            R.id.editHora
                    );

            Button btnActualizar =
                    dialogView.findViewById(
                            R.id.btnActualizar
                    );

            AlertDialog dialog =
                    builder.create();

            // DATOS ACTUALES

            editNombre.setText(
                    item.getNombre()
            );

            editApellido.setText(
                    item.getApellido()
            );

            editHora.setText(
                    item.getHora()
            );

            // ACTUALIZAR

            btnActualizar.setOnClickListener(btn -> {

                try {

                    String nuevoNombre =
                            editNombre.getText()
                                    .toString()
                                    .trim();

                    String nuevoApellido =
                            editApellido.getText()
                                    .toString()
                                    .trim();

                    String nuevaHora =
                            editHora.getText()
                                    .toString()
                                    .trim();

                    db.actualizarItem(

                            item.getId(),

                            nuevoNombre,

                            nuevoApellido,

                            item.getCip(),

                            item.getCargo(),

                            item.getEdificio(),

                            item.getDia(),

                            nuevaHora,

                            item.getDescripcion(),

                            item.getFoto1(),

                            item.getFoto2(),

                            item.getFoto3(),

                            item.getFoto4()
                    );

                    item.setNombre(nuevoNombre);

                    item.setApellido(nuevoApellido);

                    item.setHora(nuevaHora);

                    notifyItemChanged(position);

                    Toast.makeText(
                            v.getContext(),
                            "Registro actualizado",
                            Toast.LENGTH_LONG
                    ).show();

                    dialog.dismiss();

                } catch (Exception e){

                    Toast.makeText(
                            v.getContext(),
                            "Error: " + e.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();
                }
            });

            dialog.show();
        });
    }

    @Override
    public int getItemCount() {

        return lista.size();
    }
}