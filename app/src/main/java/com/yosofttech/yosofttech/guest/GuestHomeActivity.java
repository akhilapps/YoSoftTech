package com.yosofttech.yosofttech.guest;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.business.MyCatalogueListActivity;
import com.yosofttech.yosofttech.business.Service;
import com.yosofttech.yosofttech.estimation.EstimationActivity;
import com.yosofttech.yosofttech.estimation.EstimationModel;
import com.yosofttech.yosofttech.home1.MainActivity;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;

import java.util.ArrayList;
import java.util.List;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import butterknife.ButterKnife;

public class GuestHomeActivity extends AppCompatActivity {

    public final static String TAG = "BusinessHomeActivity";

    private Activity activity;
    List<Service> services = new ArrayList<>();
    private FirebaseAuth firebaseAuth;
    CardView rootViewOne,cardViewShop,rootViewServices,rootViewProduct;
    TextView txtFoodServiceName,txtShopServiceName,txtServiceForName,txtCatalogueServiceName;
    ImageView imgFoodService,imgShopService,imgServiceFor,imgCatalogueService;
    Service foodService=null,shopService=null,serviceFor=null,serviceCatalogue=null;
    Button login;
    TextView confirm;
    ArrayList<EstimationModel> estimationActivities = new ArrayList<>();
    ArrayList<String> salesList = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.guest_list_activity);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("Guest Dashboard");
        activity = this;
        ButterKnife.bind(this);
        firebaseAuth = FirebaseAuth.getInstance();

        rootViewOne = (CardView) findViewById(R.id.rootView_one);
        cardViewShop = (CardView) findViewById(R.id.rootView_shop);
        rootViewServices = (CardView) findViewById(R.id.rootView_services);
        rootViewProduct = (CardView) findViewById(R.id.rootView_product);


        imgFoodService = (ImageView) findViewById(R.id.img_food_service);
        imgShopService = (ImageView) findViewById(R.id.img_shop_service);
        imgServiceFor = (ImageView) findViewById(R.id.img_service_for);
        imgCatalogueService = (ImageView) findViewById(R.id.img_catalogue_service);

        txtFoodServiceName = (TextView) findViewById(R.id.txt_food_service_name);
        txtShopServiceName = (TextView) findViewById(R.id.txt_shop_service_name);
        txtServiceForName = (TextView) findViewById(R.id.txt_service_for);
        txtCatalogueServiceName = (TextView) findViewById(R.id.txt_catalogue);
        login = (Button) findViewById(R.id.btn_login);


        confirm = (TextView) findViewById(R.id.confirm);
        if("Y".equalsIgnoreCase(getIntent().getStringExtra("action"))) {
            confirm.setText("Congratulation!!\n\n Your account successfully created");
        } else {
            confirm.setVisibility(View.GONE);
            login.setVisibility(View.GONE);
        }
        if(firebaseAuth.getCurrentUser()==null) {
            confirm.setVisibility(View.VISIBLE);
            confirm.setText("Please login to view services");
            login.setVisibility(View.VISIBLE);
        }


        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(firebaseAuth.getCurrentUser()==null) {
                    Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                    intent.putExtra("action", "BA");
                    startActivity(intent);
                }
            }
        });


        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef;


        rootViewOne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(firebaseAuth.getCurrentUser()==null) {
                    Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                    intent.putExtra("action", "BA");
                    startActivity(intent);
                } else {
                    getMyAppEstimationList();
                }
            }
        });

        cardViewShop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(firebaseAuth.getCurrentUser()==null) {
                    Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                    intent.putExtra("action", "BA");
                    startActivity(intent);
                } else if(shopService==null){
                    //getShopMaster("Shop");
                } else {
                  /*  Intent intent = new Intent(getApplicationContext(), LookupListActivity.class);
                    intent.putExtra("service", shopService);
                    startActivity(intent);*/
                }
            }
        });

        rootViewServices.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(firebaseAuth.getCurrentUser()==null) {
                    Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                    intent.putExtra("action", "BA");
                    startActivity(intent);
                } else if(serviceFor==null){
                    //getShopMaster("Service");
                } else {
                   /* Intent intent = new Intent(getApplicationContext(), LookupListActivity.class);
                    intent.putExtra("service", serviceFor);
                    startActivity(intent);*/
                }
            }
        });

        rootViewProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(firebaseAuth.getCurrentUser()==null) {
                    Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                    intent.putExtra("action", "BA");
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(getApplicationContext(), MyCatalogueListActivity.class);
                    startActivity(intent);
                }
                }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    private void getMyAppEstimationList() {
        services = new ArrayList<>();
        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference();
        Query query = myRef.child(Constants.DATABASE_PATH_PROJECT_ESTIMATION).orderByChild("createdBy").equalTo(firebaseAuth.getCurrentUser().getEmail());
        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                estimationActivities.clear();
                for(DataSnapshot dataSnapshot1 :dataSnapshot.getChildren()) {
                    EstimationModel estimationModel = dataSnapshot1.getValue(EstimationModel.class);
                    estimationActivities.add(estimationModel);
                }
                if(estimationActivities.size()>0) {
                    Intent intent = new Intent(getApplicationContext(), ProjectListActivity.class);
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(getApplicationContext(), EstimationActivity.class);
                    startActivity(intent);
                }
            }
            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());

            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            case R.id.home:
                Intent intent = new Intent(this, MainActivity.class);
                startActivity(intent);
                return (true);
        }
        return super.onOptionsItemSelected(item);
    }

    /*private void getShopMaster(String serviceCategory) {
        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference();
        Query query = myRef.child(Constants.DATABASE_PATH_SALES_TYPE_MASTER).orderByChild("type").equalTo(serviceCategory);
        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                salesList.clear();
                salesList.add("Select Category");
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                for (DataSnapshot dataSnapshot1 : dataSnapshot.getChildren()) {
                    Occupation value = dataSnapshot1.getValue(Occupation.class);
                    salesList.add(value.getName());
                }
                salesList.add("Others");
                Intent intent = new Intent(getApplicationContext(), AddServiceActivity_Map.class);
                intent.putExtra("serviceType", serviceCategory);
                intent.putStringArrayListExtra("salesList", salesList);
                startActivity(intent);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());
            }
        });
    }*/
}
