package com.example.parcial1edwins.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.parcial1edwins.adapters.ItemAdapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.parcial1edwins.R;
import com.example.parcial1edwins.database.DBHelper;
import com.example.parcial1edwins.models.Item;

import java.util.ArrayList;

public class SearchFragment extends Fragment {

    TextView txtItems;

    RecyclerView recyclerItems;

    Spinner spinnerFiltro;

    DBHelper db;

    ArrayList<Item> listaCompleta;

    public SearchFragment() {

    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_search,
                container,
                false
        );

        recyclerItems =
                vista.findViewById(R.id.recyclerItems);

        spinnerFiltro =
                vista.findViewById(R.id.spinnerFiltro);

        db = new DBHelper(getContext());

        // OPCIONES FILTRO

        String[] opciones = {

                "Todos",

                "Edificio A",

                "Edificio B",

                "Edificio C",

                "Otros"
        };

        ArrayAdapter<String> adapterSpinner =
                new ArrayAdapter<>(

                        getContext(),

                        android.R.layout.simple_spinner_item,

                        opciones
                );

        adapterSpinner.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerFiltro.setAdapter(adapterSpinner);

        // DATOS

        listaCompleta = db.obtenerItems();

        ItemAdapter adapter =
                new ItemAdapter(listaCompleta);

        recyclerItems.setLayoutManager(
                new LinearLayoutManager(getContext())
        );

        recyclerItems.setAdapter(adapter);

        // FILTRO

        spinnerFiltro.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            android.widget.AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        String opcion =
                                spinnerFiltro
                                        .getSelectedItem()
                                        .toString();

                        ArrayList<Item> listaFiltrada =
                                new ArrayList<>();

                        if(opcion.equals("Todos")){

                            listaFiltrada = listaCompleta;

                        } else {

                            for(Item item : listaCompleta){

                                if(item.getEdificio()
                                        .equals(opcion)){

                                    listaFiltrada.add(item);
                                }
                            }
                        }

                        ItemAdapter nuevoAdapter =
                                new ItemAdapter(listaFiltrada);

                        recyclerItems.setAdapter(nuevoAdapter);
                    }

                    @Override
                    public void onNothingSelected(
                            android.widget.AdapterView<?> parent) {

                    }
                });

        return vista;
    }
}