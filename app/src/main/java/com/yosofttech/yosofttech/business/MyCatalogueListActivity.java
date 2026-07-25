package com.yosofttech.yosofttech.business;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.home1.MainActivity;
import com.yosofttech.yosofttech.login.RecyclerItemClickListener;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;

public class MyCatalogueListActivity extends AppCompatActivity {

    public final static String TAG = "BAMListActivity";

    private Activity activity;

    @BindView(R.id.note_recycler_view)
    RecyclerView recyclerView;
    private FirebaseAuth firebaseAuth;
    ImageView serviceImage;
    TextView txtServiceName,txtServiceFor;
    final List<CatalogueModel> catalogueModels = new ArrayList<>();
    final List<Service> services = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.catalogue_list_activity);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        final TextView msg = (TextView) findViewById(R.id.message123);
        LinearLayout linearLayoutService = (LinearLayout) findViewById(R.id.linearLayout_service);

        serviceImage = (ImageView) findViewById(R.id.service_image);
        txtServiceName = (TextView) findViewById(R.id.txt_service_name);
        txtServiceFor = (TextView) findViewById(R.id.txt_service_for);



        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("My Catalogue List");
        activity = this;
        ButterKnife.bind(this);
        firebaseAuth = FirebaseAuth.getInstance();
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));

        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), AddCatalogueActivity.class);
                startActivity(intent);
                finish();
            }
        });

        getCatalogue();

        recyclerView.addOnItemTouchListener(
                new RecyclerItemClickListener(getApplicationContext(), new RecyclerItemClickListener.OnItemClickListener() {
                    @Override
                    public void onItemClick(View view, int position) {
                        //Toast.makeText(getApplicationContext(), "ServiceProduct Clicked" + position, Toast.LENGTH_LONG).show();
                        CatalogueModel catalogueModel = catalogueModels.get(position);
                        Intent intent=null;
                        intent = new Intent(getApplicationContext(), DetailsCatalogueActivity.class);
                        intent.putExtra("catalogueModel", catalogueModel);
                        overridePendingTransition(R.animator.lefttorigthin,R.animator.lefttorightout);
                        startActivity(intent);
                        //finish();
                        // TODO Handle item click
                    }
                })
        );

        linearLayoutService.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=null;
              /*  intent = new Intent(getApplicationContext(), EditCatalogueServiceActivity.class);
                intent.putExtra("service", services.get(0));
                //overridePendingTransition(R.animator.lefttorigthin,R.animator.lefttorightout);
                startActivity(intent);*/
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.add_home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            case R.id.home:
                Intent intent = new Intent(this, MainActivity.class);
                startActivity(intent);
                finish();
                break;
            case R.id.add:
                 intent = new Intent(this, AddCatalogueActivity.class);
                startActivity(intent);
                break;
        }
        return super.onOptionsItemSelected(item);
    }

    private void getCatalogue() {

        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference();

        Query query = myRef.child(Constants.DATABASE_PATH_PRODUCT).orderByChild("createdBy").equalTo(firebaseAuth.getCurrentUser().getEmail());
        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                catalogueModels.clear();
                for(DataSnapshot dataSnapshot1 :dataSnapshot.getChildren()){
                    CatalogueModel value = dataSnapshot1.getValue(CatalogueModel.class);
                    catalogueModels.add(value);
                }
                Collections.reverse(catalogueModels);
                CatalogueListAdapter catalogueListAdapter = new CatalogueListAdapter(catalogueModels, activity);
                recyclerView.setAdapter(catalogueListAdapter);
            }
            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());
            }
        });


    }
}
