package edu.upc.dsa.elgolpe;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import edu.upc.dsa.elgolpe.api.ApiClient;
import edu.upc.dsa.elgolpe.models.ForumMessage;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/** Fòrum de la banda: missatges de GET /forum. */
public class ForumActivity extends AppCompatActivity {

    private ForumAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forum);
        setTitle(R.string.forum_titol);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        RecyclerView recycler = findViewById(R.id.recyclerForum);
        adapter = new ForumAdapter();
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        carregarMissatges();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    private void carregarMissatges() {
        ApiClient.getApi().getForum().enqueue(new Callback<List<ForumMessage>>() {
            @Override
            public void onResponse(@NonNull Call<List<ForumMessage>> call, @NonNull Response<List<ForumMessage>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setMissatges(response.body());
                } else {
                    Toast.makeText(ForumActivity.this, getString(R.string.error_servidor, response.code()), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<ForumMessage>> call, @NonNull Throwable t) {
                Toast.makeText(ForumActivity.this, R.string.error_connexio, Toast.LENGTH_LONG).show();
            }
        });
    }
}
