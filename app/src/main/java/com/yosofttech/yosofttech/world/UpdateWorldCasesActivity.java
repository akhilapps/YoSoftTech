package com.yosofttech.yosofttech.world;

/**
 * Created by AKHILESHAkhil on 08-12-2017.
 */

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.common.Confirm;
import com.yosofttech.yosofttech.model.State;
import com.yosofttech.yosofttech.model.TeamPlayer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class UpdateWorldCasesActivity extends BaseActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener {

    private ProgressBar progressBar;
    private FirebaseAuth auth;
    private static final String TAG = UpdateWorldCasesActivity.class.getSimpleName();

    private Button buttonChoose,add_button;
    private ImageView imageView;
    private static final int PICK_IMAGE_REQUEST = 234;
    //uri to store file
    private Uri filePath;
    boolean flag;
    Spinner spinner;
    private final int requestCode = 20;
    EditText totalCase, newCase,newDeathCases ,totalDeathCase ,recoveredCases;

    List<String> stateNameList = new ArrayList<>();
    List<TeamPlayer> teamPlayers = new ArrayList<>();
    List<State> states = new ArrayList<>();
    //firebase objects
    private StorageReference storageReference;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_update_world_count);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);




         totalCase = (EditText) findViewById(R.id.total_cases);
         newCase = (EditText) findViewById(R.id.new_cases);
         newDeathCases = (EditText) findViewById(R.id.new_death_cases);
        totalDeathCase = (EditText) findViewById(R.id.total_death_cases);
        recoveredCases = (EditText) findViewById(R.id.cured_cases);

        spinner = (Spinner) findViewById(R.id.spinner_search_team1);
        getAllState();
        stateNameList.add("Select Country");
    // Creating ArrayAdapter using the string array and default spinner layout
        ArrayAdapter<String> adapter1 = new ArrayAdapter<String>(this,
                R.layout.spinner_item, stateNameList);

        // Specify layout to be used when list of choices appears
        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // Applying the adapter to our spinner
        spinner.setAdapter(adapter1);
        int spinnerPosition = adapter1.getPosition("Select State");
        Log.d("spinnerPosition",String.valueOf(spinnerPosition));
        spinner.setSelection(spinnerPosition);
        spinner.setOnItemSelectedListener(this);




        Button update = (Button) findViewById(R.id.updateCount);


        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Update Count");

       // getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_action_back);
        //getSupportActionBar().setIcon(R.drawable.ic_action_offer);

        auth = FirebaseAuth.getInstance();







        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 100);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 1);
        }


        storageReference = FirebaseStorage.getInstance().getReference();

        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_WORLD_CASES);

        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                final String totalNumber = totalCase.getText().toString().trim();
                final String newCaseNumber = newCase.getText().toString().trim();
                final String newDeathNumber = newDeathCases.getText().toString().trim();
                final String totalDeath = totalDeathCase.getText().toString().trim();
                final String curedCases = recoveredCases.getText().toString().trim();

                if (spinner.getSelectedItem().toString().equalsIgnoreCase("Select State")) {
                    Toast.makeText(getApplicationContext(), "Please select State.!", Toast.LENGTH_SHORT).show();
                    return;
                }
                String stateId=null;
                int total=0;
                int newCase=0;
                int newDeath=0;
                int totDeath=0;
                int recovery=0;
                for (int i=0;i<states.size();i++) {
                    if (spinner.getSelectedItem().toString().equalsIgnoreCase(states.get(i).getName())){
                        stateId = states.get(i).getStateId();
                       /* newCase = states.get(i).getNewCases();
                        death = states.get(i).getNoOfDeath();
                        recovery = states.get(i).getNoOfRecovered();*/

                        total = Integer.parseInt(totalNumber);
                        newCase =   Integer.parseInt(newCaseNumber);
                        newDeath = Integer.parseInt(newDeathNumber);
                        totDeath =   Integer.parseInt(totalDeath);
                        recovery = Integer.parseInt(curedCases);

                        System.out.println("newDeathnewDeath" + newDeath);

                    }
                }
                boolean success = updateWorldCount(stateId,total, newCase,newDeath,totDeath,recovery);
                if (success) {
                    Intent intent = new Intent(UpdateWorldCasesActivity.this, Confirm.class);
                    intent.putExtra("Message", "State Count updated Successfully.");
                    startActivity(intent);
                    finish();
                }

            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
       // progressBar.setVisibility(View.GONE);
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        String selectedItem = parent.getItemAtPosition(position).toString();
        switch (selectedItem) {
            case "Select one State":
                break;
            case "Samsung":
                //Toast.makeText(getApplicationContext(), selectedItem + " in Korean means 3 Stars!", Toast.LENGTH_SHORT).show();
                break;
        }
    }


    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }


    private void showFileChooser() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            filePath = data.getData();
            Log.i("filePath", filePath.toString());
            try {
                if (filePath != null) {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), filePath);
                    imageView.setImageBitmap(bitmap);
                } else {
                    Bitmap bitmap = (Bitmap) data.getExtras().get("data");
                    imageView.setImageBitmap(bitmap);
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            Bitmap bitmap = (Bitmap) data.getExtras().get("data");
            imageView.setImageBitmap(bitmap);
        }
    }

    /*public String getFileExtension(Uri uri) {
        ContentResolver cR = getContentResolver();
        MimeTypeMap mime = MimeTypeMap.getSingleton();
        return mime.getExtensionFromMimeType(cR.getType(uri));
    }*/

    public String getFileExtension(Uri uri) {
        return uri.toString().substring(uri.toString().lastIndexOf("."));
    }
    private boolean updateStateCount(String stateId,int noOfCases, int noOfDeath, int noOfRecovered) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_INDIA_STATE);
        mDatabase.keepSynced(true);
        mDatabase.child(stateId).child("newCases").setValue(noOfCases);
        mDatabase.child(stateId).child("noOfDeath").setValue(noOfDeath);
        mDatabase.child(stateId).child("noOfRecovered").setValue(noOfRecovered);
        return true;
    }

    private boolean updateWorldCount(String stateId,int total, int newCase,int newDeath,int totDeath,int recovery) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_WORLD_CASES);
        mDatabase.keepSynced(true);
        if(total>0) {
            mDatabase.child(stateId).child("noOfCases").setValue(total);
        }
        if(newCase>0) {
            mDatabase.child(stateId).child("newCases").setValue(newCase);
        }
        if(newDeath>0) {
            mDatabase.child(stateId).child("newDeathCases").setValue(newDeath);
        }
        if(totDeath>0) {
            mDatabase.child(stateId).child("noOfDeath").setValue(totDeath);
        }
        if(recovery>0) {
            mDatabase.child(stateId).child("noOfRecovered").setValue(recovery);
        }
        return true;
    }

    @Override
    public void onClick(View view) {
        if (view == buttonChoose) {
            showFileChooser();
        } /*else if (view == buttonUpload) {
            uploadFile();
        } else if (view == textViewShow) {

        }*/
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    private List<State> getAllState() {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_WORLD_CASES);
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

            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());
            }
        });
        return states;
    }
}