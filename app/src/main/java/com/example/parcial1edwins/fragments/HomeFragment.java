package com.example.parcial1edwins.fragments;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.parcial1edwins.R;
import com.example.parcial1edwins.database.DBHelper;
import com.example.parcial1edwins.helpers.JsonHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Calendar;

public class HomeFragment extends Fragment {

    EditText txtNombre;
    EditText txtApellido;
    EditText txtCip;
    EditText txtCargo;
    EditText txtDia;
    EditText txtHora;
    EditText txtDescripcion;

    Spinner spinnerEdificio;

    Button btnGuardar;
    Button btnFoto;

    DBHelper db;

    int pasoActual = 1;

    ArrayList<String> fotos = new ArrayList<>();

    ActivityResultLauncher<Intent> cameraLauncher;

    public HomeFragment() {

    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_home,
                container,
                false
        );

        txtNombre = vista.findViewById(R.id.txtNombre);

        txtApellido = vista.findViewById(R.id.txtApellido);

        txtCip = vista.findViewById(R.id.txtCip);

        txtCargo = vista.findViewById(R.id.txtCargo);

        txtDia = vista.findViewById(R.id.txtDia);

        txtHora = vista.findViewById(R.id.txtHora);

        txtDescripcion = vista.findViewById(R.id.txtDescripcion);

        spinnerEdificio =
                vista.findViewById(R.id.spinnerEdificio);

        btnGuardar =
                vista.findViewById(R.id.btnGuardar);

        btnFoto =
                vista.findViewById(R.id.btnFoto);

        db = new DBHelper(getContext());

        // =========================
        // CAMERA LAUNCHER
        // =========================

        cameraLauncher =
                registerForActivityResult(

                        new ActivityResultContracts.StartActivityForResult(),

                        result -> {

                            if(result.getResultCode() ==
                                    getActivity().RESULT_OK){

                                Intent data = result.getData();

                                if(data != null &&
                                        data.getExtras() != null){

                                    Bitmap imageBitmap =
                                            (Bitmap) data
                                                    .getExtras()
                                                    .get("data");

                                    try {

                                        String nombreArchivo =
                                                "captura_" +
                                                        System.currentTimeMillis() +
                                                        ".jpg";

                                        File archivoFoto =
                                                new File(
                                                        getContext().getCacheDir(),
                                                        nombreArchivo
                                                );

                                        FileOutputStream fos =
                                                new FileOutputStream(
                                                        archivoFoto
                                                );

                                        imageBitmap.compress(
                                                Bitmap.CompressFormat.JPEG,
                                                100,
                                                fos
                                        );

                                        fos.flush();

                                        fos.close();

                                        fotos.add(
                                                archivoFoto.getAbsolutePath()
                                        );

                                        Toast.makeText(
                                                getContext(),
                                                "Foto guardada (" +
                                                        fotos.size() +
                                                        "/4)",
                                                Toast.LENGTH_LONG
                                        ).show();

                                    } catch (Exception e){

                                        Toast.makeText(
                                                getContext(),
                                                "Error foto: " +
                                                        e.getMessage(),
                                                Toast.LENGTH_LONG
                                        ).show();
                                    }
                                }
                            }
                        }
                );

        // =========================
        // FECHA
        // =========================

        txtDia.setFocusable(false);

        txtDia.setClickable(true);

        txtDia.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            int year =
                    calendar.get(Calendar.YEAR);

            int month =
                    calendar.get(Calendar.MONTH);

            int day =
                    calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker =
                    new DatePickerDialog(

                            getContext(),

                            (view, year1, month1, dayOfMonth) -> {

                                String fecha = String.format(

                                        "%02d/%02d/%04d",

                                        dayOfMonth,

                                        (month1 + 1),

                                        year1
                                );

                                txtDia.setText(fecha);
                            },

                            year,

                            month,

                            day
                    );

            datePicker.show();
        });

        // =========================
        // HORA
        // =========================

        txtHora.setFocusable(false);

        txtHora.setClickable(true);

        txtHora.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            int hour =
                    calendar.get(Calendar.HOUR_OF_DAY);

            int minute =
                    calendar.get(Calendar.MINUTE);

            TimePickerDialog timePicker =
                    new TimePickerDialog(

                            getContext(),

                            (view, hourOfDay, minute1) -> {

                                String hora =
                                        String.format(

                                                "%02d:%02d",

                                                hourOfDay,

                                                minute1
                                        );

                                txtHora.setText(hora);
                            },

                            hour,

                            minute,

                            true
                    );

            timePicker.show();
        });

        // =========================
        // FOTO
        // =========================

        btnFoto.setOnClickListener(v -> {

            if(fotos.size() >= 4){

                Toast.makeText(
                        getContext(),
                        "Máximo 4 fotos",
                        Toast.LENGTH_LONG
                ).show();

                return;
            }

            Intent takePictureIntent =
                    new Intent(
                            MediaStore.ACTION_IMAGE_CAPTURE
                    );

            cameraLauncher.launch(
                    takePictureIntent
            );
        });

        // =========================
        // SPINNER
        // =========================

        String[] edificios = {

                "Edificio A",

                "Edificio B",

                "Edificio C",

                "Otros"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(

                        getContext(),

                        android.R.layout.simple_spinner_item,

                        edificios
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerEdificio.setAdapter(adapter);

        // =========================
        // OCULTAR
        // =========================

        txtApellido.setVisibility(View.GONE);

        txtCip.setVisibility(View.GONE);

        txtCargo.setVisibility(View.GONE);

        spinnerEdificio.setVisibility(View.GONE);

        txtDia.setVisibility(View.GONE);

        txtHora.setVisibility(View.GONE);

        txtDescripcion.setVisibility(View.GONE);

        btnFoto.setVisibility(View.GONE);

        btnGuardar.setText("SIGUIENTE");

        btnGuardar.setOnClickListener(v -> {

            // PASO 1

            if(pasoActual == 1){

                if(txtNombre.getText()
                        .toString()
                        .trim()
                        .isEmpty()){

                    Toast.makeText(
                            getContext(),
                            "Ingrese el nombre",
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                txtApellido.setVisibility(View.VISIBLE);

                txtNombre.setEnabled(false);

                pasoActual++;

                return;
            }

            // PASO 2

            if(pasoActual == 2){

                if(txtApellido.getText()
                        .toString()
                        .trim()
                        .isEmpty()){

                    Toast.makeText(
                            getContext(),
                            "Ingrese el apellido",
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                txtCip.setVisibility(View.VISIBLE);

                txtApellido.setEnabled(false);

                pasoActual++;

                return;
            }

            // PASO 3

            if(pasoActual == 3){

                if(txtCip.getText()
                        .toString()
                        .trim()
                        .isEmpty()){

                    Toast.makeText(
                            getContext(),
                            "Ingrese el CIP",
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                txtCargo.setVisibility(View.VISIBLE);

                txtCip.setEnabled(false);

                pasoActual++;

                return;
            }

            // PASO 4

            if(pasoActual == 4){

                if(txtCargo.getText()
                        .toString()
                        .trim()
                        .isEmpty()){

                    Toast.makeText(
                            getContext(),
                            "Ingrese el cargo",
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                spinnerEdificio.setVisibility(View.VISIBLE);

                txtCargo.setEnabled(false);

                pasoActual++;

                return;
            }

            // PASO 5

            if(pasoActual == 5){

                txtDia.setVisibility(View.VISIBLE);

                pasoActual++;

                return;
            }

            // PASO 6

            if(pasoActual == 6){

                if(txtDia.getText()
                        .toString()
                        .trim()
                        .isEmpty()){

                    Toast.makeText(
                            getContext(),
                            "Seleccione el día",
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                txtHora.setVisibility(View.VISIBLE);

                txtDia.setEnabled(false);

                pasoActual++;

                return;
            }

            // PASO 7

            if(pasoActual == 7){

                if(txtHora.getText()
                        .toString()
                        .trim()
                        .isEmpty()){

                    Toast.makeText(
                            getContext(),
                            "Seleccione la hora",
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                txtDescripcion.setVisibility(View.VISIBLE);

                txtHora.setEnabled(false);

                pasoActual++;

                return;
            }

            // PASO 8

            if(pasoActual == 8){

                if(txtDescripcion.getText()
                        .toString()
                        .trim()
                        .isEmpty()){

                    Toast.makeText(
                            getContext(),
                            "Ingrese la descripción",
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                btnFoto.setVisibility(View.VISIBLE);

                btnGuardar.setText("GUARDAR");

                pasoActual++;

                return;
            }

            // PASO 9

            if(pasoActual == 9){

                if(fotos.size() < 2){

                    Toast.makeText(
                            getContext(),
                            "Debe tomar mínimo 2 fotos",
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                mostrarConfirmacion();
            }
        });

        return vista;
    }

    private void mostrarConfirmacion(){

        new AlertDialog.Builder(getContext())
                .setTitle("Confirmación")
                .setMessage(
                        "¿Desea guardar y enviar el registro?"
                )
                .setPositiveButton(
                        "Sí",
                        (dialog, which) -> guardarItem()
                )
                .setNegativeButton(
                        "No",
                        null
                )
                .show();
    }

    private void guardarItem(){

        try {

            String nombre =
                    txtNombre.getText().toString().trim();

            String apellido =
                    txtApellido.getText().toString().trim();

            String cip =
                    txtCip.getText().toString().trim();

            String cargo =
                    txtCargo.getText().toString().trim();

            String edificio =
                    spinnerEdificio
                            .getSelectedItem()
                            .toString();

            String dia =
                    txtDia.getText().toString().trim();

            String hora =
                    txtHora.getText().toString().trim();

            String descripcion =
                    txtDescripcion.getText().toString().trim();

            String foto1 =
                    fotos.size() > 0 ?
                            fotos.get(0) : "";

            String foto2 =
                    fotos.size() > 1 ?
                            fotos.get(1) : "";

            String foto3 =
                    fotos.size() > 2 ?
                            fotos.get(2) : "";

            String foto4 =
                    fotos.size() > 3 ?
                            fotos.get(3) : "";

            db.insertarItems(

                    nombre,

                    apellido,

                    cip,

                    cargo,

                    edificio,

                    dia,

                    hora,

                    descripcion,

                    foto1,

                    foto2,

                    foto3,

                    foto4
            );

            String json = JsonHelper.crearJSON(

                    nombre,

                    apellido,

                    cip,

                    cargo,

                    edificio,

                    dia,

                    hora,

                    descripcion,

                    foto1
            );

            File archivo = new File(
                    getContext().getCacheDir(),
                    "registro.json"
            );

            FileWriter writer =
                    new FileWriter(archivo);

            writer.write(json);

            writer.close();

            ArrayList<Uri> archivos =
                    new ArrayList<>();

            Uri jsonUri =
                    FileProvider.getUriForFile(

                            getContext(),

                            "com.example.parcial1edwins.provider",

                            archivo
                    );

            archivos.add(jsonUri);

            for(String ruta : fotos){

                File fotoFile = new File(ruta);

                Uri fotoUri =
                        FileProvider.getUriForFile(

                                getContext(),

                                "com.example.parcial1edwins.provider",

                                fotoFile
                        );

                archivos.add(fotoUri);
            }

            Intent intent =
                    new Intent(Intent.ACTION_SEND_MULTIPLE);

            intent.setType("*/*");

            intent.putExtra(
                    Intent.EXTRA_EMAIL,
                    new String[]{
                            "napoleon.ibarra@utp.ac.pa"
                    }
            );

            intent.putExtra(
                    Intent.EXTRA_SUBJECT,
                    "Nuevo Registro de Aseo"
            );

            intent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Se adjuntan JSON y fotos."
            );

            intent.putParcelableArrayListExtra(
                    Intent.EXTRA_STREAM,
                    archivos
            );

            intent.addFlags(
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
            );

            startActivity(
                    Intent.createChooser(
                            intent,
                            "Enviar correo"
                    )
            );

            Toast.makeText(
                    getContext(),
                    "Registro guardado",
                    Toast.LENGTH_LONG
            ).show();

            reiniciarFormulario();

        } catch (Exception e){

            Toast.makeText(
                    getContext(),
                    "Error: " + e.getMessage(),
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    private void reiniciarFormulario(){

        txtNombre.setText("");

        txtApellido.setText("");

        txtCip.setText("");

        txtCargo.setText("");

        txtDia.setText("");

        txtHora.setText("");

        txtDescripcion.setText("");

        txtNombre.setEnabled(true);

        txtApellido.setEnabled(true);

        txtCip.setEnabled(true);

        txtCargo.setEnabled(true);

        txtDia.setEnabled(true);

        txtHora.setEnabled(true);

        txtApellido.setVisibility(View.GONE);

        txtCip.setVisibility(View.GONE);

        txtCargo.setVisibility(View.GONE);

        spinnerEdificio.setVisibility(View.GONE);

        txtDia.setVisibility(View.GONE);

        txtHora.setVisibility(View.GONE);

        txtDescripcion.setVisibility(View.GONE);

        btnFoto.setVisibility(View.GONE);

        spinnerEdificio.setSelection(0);

        btnGuardar.setText("SIGUIENTE");

        fotos.clear();

        pasoActual = 1;
    }
}