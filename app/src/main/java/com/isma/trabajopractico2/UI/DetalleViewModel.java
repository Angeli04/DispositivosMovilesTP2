package com.isma.trabajopractico2.UI;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.isma.trabajopractico2.Model.Libro;

public class DetalleViewModel extends AndroidViewModel {

    private final MutableLiveData<Libro> mutableLibro = new MutableLiveData<>();

    public DetalleViewModel(@NonNull Application application) {
        super(application);
    }

    // Getter: expone solo LiveData
    public LiveData<Libro> getMutableLibro() {
        return mutableLibro;
    }

    // Setter: actualiza el valor
    public void setMutableLibro(Libro libro) {
        mutableLibro.setValue(libro);
    }
}