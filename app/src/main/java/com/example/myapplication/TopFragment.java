package com.example.myapplication;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class TopFragment extends Fragment {

    private static final int MENU_APPLE = 1;
    private static final int MENU_BANANA = 2;
    private static final int MENU_GRAPE = 3;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_top, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btnAnimal = view.findViewById(R.id.btn_animal);
        Button btnFruit = view.findViewById(R.id.btn_fruit);
        Button btnEnd = view.findViewById(R.id.btn_end);

        btnAnimal.setOnClickListener(v -> showAnimalDialog());

        registerForContextMenu(btnFruit);
        btnFruit.setOnClickListener(v -> v.showContextMenu());

        btnEnd.setOnClickListener(v -> {
            MainActivity act = (MainActivity) getActivity();
            if (act != null) act.clearImageInBottom();
        });
    }

    private void showAnimalDialog() {
        final String[] animals = getResources().getStringArray(R.array.animals);
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.dialog_animal_title)
                .setItems(animals, (dialog, which) -> {
                    int drawable;
                    switch (which) {
                        case 0: drawable = R.drawable.dog; break;
                        case 1: drawable = R.drawable.cat; break;
                        case 2: drawable = R.drawable.rabbit; break;
                        default: return;
                    }
                    MainActivity act = (MainActivity) getActivity();
                    if (act != null) act.showImageInBottom(drawable);
                })
                .show();
    }

    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v,
                                    @Nullable ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle(R.string.menu_fruit_title);
        String[] fruits = getResources().getStringArray(R.array.fruits);
        menu.add(0, MENU_APPLE, 0, fruits[0]);
        menu.add(0, MENU_BANANA, 1, fruits[1]);
        menu.add(0, MENU_GRAPE, 2, fruits[2]);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int drawable;
        switch (item.getItemId()) {
            case MENU_APPLE:  drawable = R.drawable.apple; break;
            case MENU_BANANA: drawable = R.drawable.banana; break;
            case MENU_GRAPE:  drawable = R.drawable.grape; break;
            default: return super.onContextItemSelected(item);
        }
        MainActivity act = (MainActivity) getActivity();
        if (act != null) act.showImageInBottom(drawable);
        return true;
    }
}