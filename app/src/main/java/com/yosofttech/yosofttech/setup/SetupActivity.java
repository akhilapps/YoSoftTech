package com.yosofttech.yosofttech.setup;

/**
 * Created by AKHILESHAkhil on 08-12-2017.
 */

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.common.Confirm;
import com.yosofttech.yosofttech.dao.SetupDao;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.model.State;

import java.util.ArrayList;
import java.util.List;


public class SetupActivity extends BaseActivity {

    private ProgressBar progressBar;
    private FirebaseAuth auth;
    private static final String TAG = SetupActivity.class.getSimpleName();
    private Button setupButton,setButton;
    Switch simpleSwitch1;
    Spinner spinner,spinner1;
    List<String> stateNameList = new ArrayList<>();
    List<State> states = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setup);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("App Setting");
        auth = FirebaseAuth.getInstance();

        SharedPreferences sharedpreferences = getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        // editor.
        String fingurePrintAuth = sharedpreferences.getString("fingurePrintAuth",null);
        String statePreference1 = sharedpreferences.getString("statePreference1",null);

        String statePreference2 = sharedpreferences.getString("statePreference2",null);







        simpleSwitch1 = (Switch) findViewById(R.id.simpleSwitch1);

        if ("N".equalsIgnoreCase(fingurePrintAuth)) {
            simpleSwitch1.setChecked(false);
        } else {
            simpleSwitch1.setChecked(true);
        }


        setupButton = (Button) findViewById(R.id.add_button);
        progressBar = (ProgressBar) findViewById(R.id.progressBar);

        TextView  first = (TextView) findViewById(R.id.firstPref);
        TextView  second = (TextView) findViewById(R.id.secondPref);
        first.setText("First News preference Selected : " + statePreference1);
        second.setText("Second News preference Selected : " + statePreference2);

        spinner = (Spinner) findViewById(R.id.first);
        getAllState();
        stateNameList.add("Select State");
        // Creating ArrayAdapter using the string array and default spinner layout
        ArrayAdapter<String> adapter1 = new ArrayAdapter<String>(this,
                R.layout.spinner_item, stateNameList);

        // Specify layout to be used when list of choices appears
        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // Applying the adapter to our spinner
        spinner.setAdapter(adapter1);
        //int spinnerPosition = adapter1.getPosition("Mizoram");
        //System.out.println("opppppppppppppppppp"+ spinnerPosition);
        //spinner.setSelection(spinnerPosition);
        //spinner.setOnItemSelectedListener(this);




        spinner1 = (Spinner) findViewById(R.id.second);
        //stateNameList.add("Select State");
        // Creating ArrayAdapter using the string array and default spinner layout
        ArrayAdapter<String> adapter2 = new ArrayAdapter<String>(this,
                R.layout.spinner_item, stateNameList);

        // Specify layout to be used when list of choices appears
        adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // Applying the adapter to our spinner
        spinner1.setAdapter(adapter2);
        /*int spinnerPosition = adapter1.getPosition("Select State");
        spinner.setSelection(spinnerPosition);
        spinner.setOnItemSelectedListener(this);*/


        setupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String statusSwitch1;
                if (simpleSwitch1.isChecked())
                    statusSwitch1 = "Y";
                else
                    statusSwitch1 = "N";

                String state1=null;
                String state2 = null;
                //Toast.makeText(getApplicationContext(), "Switch1 :" + statusSwitch1 + "\n" + "Switch2 :" , Toast.LENGTH_LONG).show(); // display the current state for switch's
                if (!"Select State".equalsIgnoreCase(spinner.getSelectedItem().toString())) {
                    state1=spinner.getSelectedItem().toString();
                }
                if (!"Select State".equalsIgnoreCase(spinner1.getSelectedItem().toString())) {
                    state2=spinner1.getSelectedItem().toString();
                }

                System.out.println("state1"+ state1);
                System.out.println("state2"+ state2);
                //Toast.makeText(getApplicationContext(), "Switch1 :" + statusSwitch1 + "\n" + "Switch2 :" , Toast.LENGTH_LONG).show(); // display the current state for switch's

                boolean success = updateProfile(statusSwitch1,getStateCode(state1),  getStateCode(state2));
                if (success) {
                    Intent intent = new Intent(SetupActivity.this, Confirm.class);
                    intent.putExtra("Message", "New Setting Successfully Applied");
                    startActivity(intent);
                    finish();
                }
            }
        });



    }

    @Override
    protected void onResume() {
        super.onResume();
        progressBar.setVisibility(View.GONE);
    }

    private boolean updateProfile(String statusSwitch1,String state1, String state2) {
        SetupDao setupDao = new SetupDao();
        setupDao.updateProfile( auth.getCurrentUser().getEmail(), statusSwitch1, state1,  state2);
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    private List<State> getAllState() {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference(Constants.STORAGE_PATH_INDIA_STATE);
        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                Log.i("dataSnapshot", dataSnapshot.toString());
                for (DataSnapshot dataSnapshot1 : dataSnapshot.getChildren()) {
                    Log.i("dataSnapshot1", dataSnapshot1.toString());
                    State value = dataSnapshot1.getValue(State.class);
                    //notes.add(value.getName());
                    states.add(value);
                    stateNameList.add(value.getName());
                }
                //productList.add(notes.get(0).getName());
                stateNameList.add("All India");
            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());
            }
        });
        return states;
    }

    private String getStateCode(String fullCode) {

        if ("Uttar Pradesh".equalsIgnoreCase(fullCode)) {
            return "UP";
        }
        if ("Maharashtra".equalsIgnoreCase(fullCode)) {
            return "MH";
        }
        if ("Bihar".equalsIgnoreCase(fullCode)) {
            return "BH";
        }
        if ("West Bengal".equalsIgnoreCase(fullCode)) {
            return "WB";
        }
        if ("Madhya Pradesh".equalsIgnoreCase(fullCode)) {
            return "MP";
        }
        if ("Tamil Nadu".equalsIgnoreCase(fullCode)) {
            return "TN";
        }
        if ("Rajasthan".equalsIgnoreCase(fullCode)) {
            return "RJ";
        }
        if ("Karnataka".equalsIgnoreCase(fullCode)) {
            return "KA";
        }
        if ("Gujarat".equalsIgnoreCase(fullCode)) {
            return "GJ";
        }
        if ("Andhra Pradesh".equalsIgnoreCase(fullCode)) {
            return "AP";
        }
        if ("Odisha".equalsIgnoreCase(fullCode)) {
            return "OR";
        }
        if ("Telangana".equalsIgnoreCase(fullCode)) {
            return "TG";
        }
        if ("Kerala".equalsIgnoreCase(fullCode)) {
            return "KR";
        }
        if ("Jharkhand".equalsIgnoreCase(fullCode)) {
            return "JR";
        }
        if ("Assam".equalsIgnoreCase(fullCode)) {
            return "AS";
        }
        if ("Punjab".equalsIgnoreCase(fullCode)) {
            return "PB";
        }

        if ("Chhattisgarh".equalsIgnoreCase(fullCode)) {
            return "CG";
        }
        if ("Haryana".equalsIgnoreCase(fullCode)) {
            return "HR";
        }
        if ("Uttarakhand".equalsIgnoreCase(fullCode)) {
            return "UK";
        }
        if ("Himachal Pradesh".equalsIgnoreCase(fullCode)) {
            return "HP";
        }
        if ("Tripura".equalsIgnoreCase(fullCode)) {
            return "TR";
        }
        if ("Meghalaya".equalsIgnoreCase(fullCode)) {
            return "ML";
        }
        if ("Manipur".equalsIgnoreCase(fullCode)) {
            return "MN";
        }
        if ("Nagaland".equalsIgnoreCase(fullCode)) {
            return "NL";
        }
        if ("Goa".equalsIgnoreCase(fullCode)) {
            return "GA";
        }
        if ("Arunachal Pradesh".equalsIgnoreCase(fullCode)) {
            return "AR";
        }
        if ("Mizoram".equalsIgnoreCase(fullCode)) {
            return "MZ";
        }
        if ("Sikkim".equalsIgnoreCase(fullCode)) {
            return "SK";
        }
        if ("Delhi".equalsIgnoreCase(fullCode)) {
            return "DL";
        }
        if ("Jammu and Kashmir".equalsIgnoreCase(fullCode)) {
            return "JK";
        }
        if ("Puducherry".equalsIgnoreCase(fullCode)) {
            return "PY";
        }
        if ("Chandigarh".equalsIgnoreCase(fullCode)) {
            return "CH";
        }

        if ("Dadra and Nagar Haveli and Daman and Diu".equalsIgnoreCase(fullCode)) {
            return "DH";
        }
        if ("Andaman and Nicobar Islands".equalsIgnoreCase(fullCode)) {
            return "AN";
        }
        if ("Ladakh".equalsIgnoreCase(fullCode)) {
            return "LK";
        }
        if ("Lakshadweep".equalsIgnoreCase(fullCode)) {
            return "LD";
        }

        return null;
    }


}