package com.example.themoviedb;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.themoviedb.databinding.FragmentFirstBinding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FirstFragment extends Fragment {

    private FragmentFirstBinding binding;
    private MoviesAdapter adapter;
    private List<Movie> items;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
    }

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, @NonNull ViewGroup container,
            Bundle savedInstanceState
    ) {
        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Configurar RecyclerView inicial con datos de ejemplo
        setupRecyclerViewWithSampleData();

        // 2. Cargar datos reales de internet automáticamente
        refresh();
    }

    private void setupRecyclerViewWithSampleData() {
        List<Movie> sampleMovies = Arrays.asList(
            new Movie("Cargando...", "...", "...")
        );
        items = new ArrayList<>(sampleMovies);
        
        adapter = new MoviesAdapter(requireContext(), items);
        binding.rvPelis.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvPelis.setAdapter(adapter);
        
        // Añadir separadores
        DividerItemDecoration divider = new DividerItemDecoration(requireContext(), DividerItemDecoration.VERTICAL);
        binding.rvPelis.addItemDecoration(divider);
        
        // Configurar clics
        adapter.setOnMovieClickListener((movie, position) -> {
            Log.d("FirstFragment", "Se ha tocado: " + movie.getTitle());
            Toast.makeText(requireContext(), "Has seleccionado: " + movie.getTitle(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(R.menu.menu_pelis_fragment, menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_refresh) {
            refresh();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void refresh() {
        // Usamos Retrofit para cargar los datos
        MovieDBAPI api = new MovieDBAPI();
        
        api.getPopularMovies("es", new MovieDBAPI.MovieCallback() {
            @Override
            public void onSuccess(ArrayList<Movie> movies) {
                // Actualizamos la UI en el hilo principal
                updateMoviesList(movies);
                Log.d("DEBUG", "Cargadas " + movies.size() + " películas");
                Toast.makeText(getContext(), "Datos actualizados!", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onError(String error) {
                handleError("Error cargando películas: " + error);
            }
        });
    }

    private void updateMoviesList(ArrayList<Movie> movies) {
        if (movies != null && !movies.isEmpty()) {
            if (adapter != null) {
                adapter.updateMovies(movies);
            } else {
                // Si por alguna razón el adapter es nulo, lo creamos
                items = movies;
                adapter = new MoviesAdapter(requireContext(), items);
                binding.rvPelis.setAdapter(adapter);
            }
        } else {
            handleError("No se han encontrado películas");
        }
    }

    private void handleError(String message) {
        Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show();
        Log.e("FirstFragment", message);
        
        // Si no tenemos datos válidos y la lista está vacía, mostramos una lista vacía
        if (adapter != null && items.size() == 1 && items.get(0).getTitle().equals("Cargando...")) {
             adapter.updateMovies(new ArrayList<>());
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
