package com.yosofttech.yosofttech.country;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.login.RecyclerItemClickListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;

public class DisplayCountryListlActivity extends AppCompatActivity {

    private Activity activity;
    @BindView(R.id.note_recycler_view)
    RecyclerView recyclerView;
    private FirebaseAuth firebaseAuth;
    CountryListAdapter noteListAdapter = new CountryListAdapter();
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_country_list);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN);

      /*  Toolbar  toolbar = (Toolbar) findViewById(R.id.toolbar);  //to enable back tool bar
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);//updated icon
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.icon_white_backarrow);
        final TextView msg = (TextView) findViewById(R.id.message123); //done
        msg.setText("");*/
        setTitle(" ");


//find layout view (preferably inside oncreate)
      //  shimmer_view_container = findViewById(R.id.shimmer_view_container);

        activity = this;
        ButterKnife.bind(this);
        firebaseAuth = FirebaseAuth.getInstance();
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
        final List<CountyModel> countyModels = new ArrayList<>();
        FirebaseDatabase database = FirebaseDatabase.getInstance();


        TextView txtClose = (TextView) findViewById(R.id.close);
        txtClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        EditText txtSearchBox = (EditText) findViewById(R.id.search_country);


        txtSearchBox.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count,             int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                    noteListAdapter.getFilter().filter(s.toString());

            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });



/**
 * Bottom Navigation 3 tabs
 */
       /* BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);
        //navigation_four_tab.setItemIconTintList(null);


        Menu menu = navigation.getMenu();

        MenuItem shopping = menu.findItem(R.id.one);
        shopping.setTitle("Submitter");
        shopping.setIcon(R.drawable.icon_white_project_bag);

        MenuItem servicess = menu.findItem(R.id.two);
        servicess.setTitle("POLL");
        servicess.setIcon(R.drawable.icon_white_poll);

        MenuItem product = menu.findItem(R.id.three);
        product.setTitle("Organizer");
        product.setIcon(R.drawable.icon_white_organizer);*/

/**
 * Bottom Navigation End
 */


  //  CountyModel india = new CountyModel(); india.setName("Afghanistan"); india.setAbb("IN"); india.setCode("+93"); india.setLogo(R.mipmap.flag_af); countyModels.add(india);

        Map<String , CountyModel>  countyMap = new HashMap<String, CountyModel>();

        CountyModel afghanistan = new CountyModel(); afghanistan.setName("Afghanistan");   afghanistan.setAbb("AF");    afghanistan.setCode("+93"); afghanistan.setLogo(R.mipmap.flag_af);afghanistan.setCurrency("؋"); countyModels.add(afghanistan);  countyMap.put("+93",afghanistan);
        CountyModel albania = new CountyModel(); albania.setName("Albania");   albania.setAbb("AL");    albania.setCode("+355"); albania.setLogo(R.mipmap.flag_al);albania.setCurrency("L"); countyModels.add(albania);  countyMap.put("+355",albania);
        CountyModel algeria = new CountyModel(); algeria.setName("Algeria");   algeria.setAbb("DZ");    algeria.setCode("+213"); algeria.setLogo(R.mipmap.flag_dz);algeria.setCurrency("د.ج"); countyModels.add(algeria);  countyMap.put("+213",algeria);
        CountyModel americanSamoa = new CountyModel(); americanSamoa.setName("American Samoa");   americanSamoa.setAbb("AS");    americanSamoa.setCode("+1684"); americanSamoa.setLogo(R.mipmap.flag_as);americanSamoa.setCurrency("$"); countyModels.add(americanSamoa);  countyMap.put("+1684",americanSamoa);
        CountyModel andorra = new CountyModel(); andorra.setName("Andorra");   andorra.setAbb("AD");    andorra.setCode("+376"); andorra.setLogo(R.mipmap.flag_ad);andorra.setCurrency("€"); countyModels.add(andorra);  countyMap.put("+376",andorra);
        CountyModel angola = new CountyModel(); angola.setName("Angola");   angola.setAbb("AO");    angola.setCode("+244"); angola.setLogo(R.mipmap.flag_ao);angola.setCurrency("Kz"); countyModels.add(angola);  countyMap.put("+244",angola);
        CountyModel anguilla = new CountyModel(); anguilla.setName("Anguilla");   anguilla.setAbb("AI");    anguilla.setCode("+1264"); anguilla.setLogo(R.mipmap.flag_ai);anguilla.setCurrency("$"); countyModels.add(anguilla);  countyMap.put("+1264",anguilla);
        CountyModel antiguaBarbuda = new CountyModel(); antiguaBarbuda.setName("Antigua and Barbuda");   antiguaBarbuda.setAbb("AG");    antiguaBarbuda.setCode("+1268"); antiguaBarbuda.setLogo(R.mipmap.flag_ag);antiguaBarbuda.setCurrency("$"); countyModels.add(antiguaBarbuda);  countyMap.put("+1268",antiguaBarbuda);
        CountyModel argentina = new CountyModel(); argentina.setName("Argentina");   argentina.setAbb("AR");    argentina.setCode("+54"); argentina.setLogo(R.mipmap.flag_ar);argentina.setCurrency("$"); countyModels.add(argentina);  countyMap.put("+54",argentina);
        CountyModel armenia = new CountyModel(); armenia.setName("Armenia");   armenia.setAbb("AM");    armenia.setCode("+374"); armenia.setLogo(R.mipmap.flag_am);armenia.setCurrency("֏"); countyModels.add(armenia);  countyMap.put("+374",armenia);
        CountyModel aruba = new CountyModel(); aruba.setName("Aruba");   aruba.setAbb("AW");    aruba.setCode("+297"); aruba.setLogo(R.mipmap.flag_aw);aruba.setCurrency("ƒ"); countyModels.add(aruba);  countyMap.put("+297",aruba);
        CountyModel australia = new CountyModel(); australia.setName("Australia");   australia.setAbb("AU");    australia.setCode("+61"); australia.setLogo(R.mipmap.flag_au);australia.setCurrency("$"); countyModels.add(australia);  countyMap.put("+61",australia);
        CountyModel austria = new CountyModel(); austria.setName("Austria");   austria.setAbb("AT");    austria.setCode("+43"); austria.setLogo(R.mipmap.flag_at);austria.setCurrency("€"); countyModels.add(austria);  countyMap.put("+43",austria);
        CountyModel azerbaijan = new CountyModel(); azerbaijan.setName("Azerbaijan");   azerbaijan.setAbb("AZ");    azerbaijan.setCode("+994"); azerbaijan.setLogo(R.mipmap.flag_az);azerbaijan.setCurrency("₼"); countyModels.add(azerbaijan);  countyMap.put("+994",azerbaijan);
        CountyModel bahamas = new CountyModel(); bahamas.setName("Bahamas");   bahamas.setAbb("BS");    bahamas.setCode("+1242"); bahamas.setLogo(R.mipmap.flag_bs);bahamas.setCurrency("$"); countyModels.add(bahamas);  countyMap.put("+1242",bahamas);
        CountyModel bahrain = new CountyModel(); bahrain.setName("Bahrain");   bahrain.setAbb("BH");    bahrain.setCode("+973"); bahrain.setLogo(R.mipmap.flag_bh);bahrain.setCurrency(".د.ب"); countyModels.add(bahrain);  countyMap.put("+973",bahrain);
        CountyModel bangladesh = new CountyModel(); bangladesh.setName("Bangladesh");   bangladesh.setAbb("BD");    bangladesh.setCode("+880"); bangladesh.setLogo(R.mipmap.flag_bd);bangladesh.setCurrency("৳"); countyModels.add(bangladesh);  countyMap.put("+880",bangladesh);
        CountyModel barbados = new CountyModel(); barbados.setName("Barbados");   barbados.setAbb("BB");    barbados.setCode("+1246"); barbados.setLogo(R.mipmap.flag_bb);barbados.setCurrency("$"); countyModels.add(barbados);  countyMap.put("+1246",barbados);
        CountyModel belarus = new CountyModel(); belarus.setName("Belarus");   belarus.setAbb("BY");    belarus.setCode("+375"); belarus.setLogo(R.mipmap.flag_by);belarus.setCurrency("Br"); countyModels.add(belarus);  countyMap.put("+375",belarus);
        CountyModel belgium = new CountyModel(); belgium.setName("Belgium");   belgium.setAbb("BE");    belgium.setCode("+32"); belgium.setLogo(R.mipmap.flag_be);belgium.setCurrency("€"); countyModels.add(belgium);  countyMap.put("+32",belgium);
        CountyModel belize = new CountyModel(); belize.setName("Belize");   belize.setAbb("BZ");    belize.setCode("+501"); belize.setLogo(R.mipmap.flag_bz);belize.setCurrency("$"); countyModels.add(belize);  countyMap.put("+501",belize);
        CountyModel benin = new CountyModel(); benin.setName("Benin");   benin.setAbb("BJ");    benin.setCode("+229"); benin.setLogo(R.mipmap.flag_bj);benin.setCurrency("Fr"); countyModels.add(benin);  countyMap.put("+229",benin);
        CountyModel bermuda = new CountyModel(); bermuda.setName("Bermuda");   bermuda.setAbb("BM");    bermuda.setCode("+1441"); bermuda.setLogo(R.mipmap.flag_bm);bermuda.setCurrency("$"); countyModels.add(bermuda);  countyMap.put("+1441",bermuda);
        CountyModel bhutan = new CountyModel(); bhutan.setName("Bhutan");   bhutan.setAbb("BT");    bhutan.setCode("+975"); bhutan.setLogo(R.mipmap.flag_bt);bhutan.setCurrency("Nu."); countyModels.add(bhutan);  countyMap.put("+975",bhutan);
        CountyModel bolivia = new CountyModel(); bolivia.setName("Bolivia");   bolivia.setAbb("BO");    bolivia.setCode("+591"); bolivia.setLogo(R.mipmap.flag_bo);bolivia.setCurrency("Bs."); countyModels.add(bolivia);  countyMap.put("+591",bolivia);
        CountyModel bonaireSaba = new CountyModel(); bonaireSaba.setName("Bonaire, Sint Eustatius and Saba");   bonaireSaba.setAbb("BQ");    bonaireSaba.setCode("+599"); bonaireSaba.setLogo(R.mipmap.flag_bq);bonaireSaba.setCurrency("$"); countyModels.add(bonaireSaba);  countyMap.put("+599",bonaireSaba);
        CountyModel bosniaHerzegovina = new CountyModel(); bosniaHerzegovina.setName("Bosnia-Herzegovina");   bosniaHerzegovina.setAbb("BA");    bosniaHerzegovina.setCode("+387"); bosniaHerzegovina.setLogo(R.mipmap.flag_ba);bosniaHerzegovina.setCurrency("KM"); countyModels.add(bosniaHerzegovina);  countyMap.put("+387",bosniaHerzegovina);
        CountyModel botswana = new CountyModel(); botswana.setName("Botswana");   botswana.setAbb("BW");    botswana.setCode("+267"); botswana.setLogo(R.mipmap.flag_bw);botswana.setCurrency("P"); countyModels.add(botswana);  countyMap.put("+267",botswana);
        CountyModel bouvetIsland = new CountyModel(); bouvetIsland.setName("Bouvet Island");   bouvetIsland.setAbb("BV");    bouvetIsland.setCode("+55"); bouvetIsland.setLogo(R.mipmap.flag_bv);bouvetIsland.setCurrency("R$"); countyModels.add(bouvetIsland);  countyMap.put("+55",bouvetIsland);
        CountyModel brazil = new CountyModel(); brazil.setName("Brazil");   brazil.setAbb("BR");    brazil.setCode("+55"); brazil.setLogo(R.mipmap.flag_br);brazil.setCurrency("$"); countyModels.add(brazil);  countyMap.put("+55",brazil);
        CountyModel britishIndianOcean = new CountyModel(); britishIndianOcean.setName("British Indian Ocean Territory");   britishIndianOcean.setAbb("IO");    britishIndianOcean.setCode("+246"); britishIndianOcean.setLogo(R.mipmap.flag_io);britishIndianOcean.setCurrency("$"); countyModels.add(britishIndianOcean);  countyMap.put("+246",britishIndianOcean);
        CountyModel bruneiDarussalam = new CountyModel(); bruneiDarussalam.setName("Brunei Darussalam");   bruneiDarussalam.setAbb("BN");    bruneiDarussalam.setCode("+673"); bruneiDarussalam.setLogo(R.mipmap.flag_bn);bruneiDarussalam.setCurrency("$"); countyModels.add(bruneiDarussalam);  countyMap.put("+673",bruneiDarussalam);
        CountyModel bulgaria = new CountyModel(); bulgaria.setName("Bulgaria");   bulgaria.setAbb("BG");    bulgaria.setCode("+359"); bulgaria.setLogo(R.mipmap.flag_bg);bulgaria.setCurrency("лв."); countyModels.add(bulgaria);  countyMap.put("+359",bulgaria);
        CountyModel burkinaFaso = new CountyModel(); burkinaFaso.setName("Burkina Faso");   burkinaFaso.setAbb("BF");    burkinaFaso.setCode("+226"); burkinaFaso.setLogo(R.mipmap.flag_bf);burkinaFaso.setCurrency("Fr"); countyModels.add(burkinaFaso);  countyMap.put("+226",burkinaFaso);
        CountyModel burundi = new CountyModel(); burundi.setName("Burundi");   burundi.setAbb("BI");    burundi.setCode("+257"); burundi.setLogo(R.mipmap.flag_bi);burundi.setCurrency("Fr"); countyModels.add(burundi);  countyMap.put("+257",burundi);
        CountyModel cambodia = new CountyModel(); cambodia.setName("Cambodia");   cambodia.setAbb("KH");    cambodia.setCode("+855"); cambodia.setLogo(R.mipmap.flag_kh);cambodia.setCurrency("៛"); countyModels.add(cambodia);  countyMap.put("+855",cambodia);
        CountyModel cameroon = new CountyModel(); cameroon.setName("Cameroon");   cameroon.setAbb("CM");    cameroon.setCode("+237"); cameroon.setLogo(R.mipmap.flag_cm);cameroon.setCurrency("Fr"); countyModels.add(cameroon);  countyMap.put("+237",cameroon);
        CountyModel canada = new CountyModel(); canada.setName("Canada");   canada.setAbb("CA");    canada.setCode("+1"); canada.setLogo(R.mipmap.flag_ca);canada.setCurrency("$"); countyModels.add(canada);  countyMap.put("+1",canada);
        CountyModel capeVerde = new CountyModel(); capeVerde.setName("Cape Verde");   capeVerde.setAbb("CV");    capeVerde.setCode("+238"); capeVerde.setLogo(R.mipmap.flag_cv);capeVerde.setCurrency("$"); countyModels.add(capeVerde);  countyMap.put("+238",capeVerde);
        CountyModel caymanIslands = new CountyModel(); caymanIslands.setName("Cayman Islands");   caymanIslands.setAbb("KY");    caymanIslands.setCode("+1345"); caymanIslands.setLogo(R.mipmap.flag_ky);caymanIslands.setCurrency("$"); countyModels.add(caymanIslands);  countyMap.put("+1345",caymanIslands);
        CountyModel centralAfricanRepublic = new CountyModel(); centralAfricanRepublic.setName("Central African Republic");   centralAfricanRepublic.setAbb("CF");    centralAfricanRepublic.setCode("+236"); centralAfricanRepublic.setLogo(R.mipmap.flag_cf);centralAfricanRepublic.setCurrency("Fr"); countyModels.add(centralAfricanRepublic);  countyMap.put("+236",centralAfricanRepublic);
        CountyModel chad = new CountyModel(); chad.setName("Chad");   chad.setAbb("TD");    chad.setCode("+235"); chad.setLogo(R.mipmap.flag_td);chad.setCurrency("Fr"); countyModels.add(chad);  countyMap.put("+235",chad);
        CountyModel chile = new CountyModel(); chile.setName("Chile");   chile.setAbb("CL");    chile.setCode("+56"); chile.setLogo(R.mipmap.flag_cl);chile.setCurrency("$"); countyModels.add(chile);  countyMap.put("+56",chile);
        CountyModel china = new CountyModel(); china.setName("China");   china.setAbb("CN");    china.setCode("+86"); china.setLogo(R.mipmap.flag_cn);china.setCurrency("¥"); countyModels.add(china);  countyMap.put("+86",china);
        CountyModel christmasIsland = new CountyModel(); christmasIsland.setName("Christmas Island");   christmasIsland.setAbb("CX");    christmasIsland.setCode("+61"); christmasIsland.setLogo(R.mipmap.flag_cx);christmasIsland.setCurrency("$"); countyModels.add(christmasIsland);  countyMap.put("+61",christmasIsland);
        CountyModel cocosIslands = new CountyModel(); cocosIslands.setName("Cocos (Keeling) Islands");   cocosIslands.setAbb("CC");    cocosIslands.setCode("+61"); cocosIslands.setLogo(R.mipmap.flag_cc);cocosIslands.setCurrency("$"); countyModels.add(cocosIslands);  countyMap.put("+61",cocosIslands);
        CountyModel colombia = new CountyModel(); colombia.setName("Colombia");   colombia.setAbb("CO");    colombia.setCode("+57"); colombia.setLogo(R.mipmap.flag_co);colombia.setCurrency("$"); countyModels.add(colombia);  countyMap.put("+57",colombia);
        CountyModel comoros = new CountyModel(); comoros.setName("Comoros");   comoros.setAbb("KM");    comoros.setCode("+269"); comoros.setLogo(R.mipmap.flag_km);comoros.setCurrency("Fr"); countyModels.add(comoros);  countyMap.put("+269",comoros);
        CountyModel congo = new CountyModel(); congo.setName("Congo");   congo.setAbb("CG");    congo.setCode("+242"); congo.setLogo(R.mipmap.flag_cg);congo.setCurrency("Fr"); countyModels.add(congo);  countyMap.put("+242",congo);
        CountyModel congoDemRepublic = new CountyModel(); congoDemRepublic.setName("Congo, Dem. Republic");   congoDemRepublic.setAbb("CD");    congoDemRepublic.setCode("+243"); congoDemRepublic.setLogo(R.mipmap.flag_cd);congoDemRepublic.setCurrency("Fr"); countyModels.add(congoDemRepublic);  countyMap.put("+243",congoDemRepublic);
        CountyModel cookIslands = new CountyModel(); cookIslands.setName("Cook Islands");   cookIslands.setAbb("CK");    cookIslands.setCode("+682"); cookIslands.setLogo(R.mipmap.flag_ck);cookIslands.setCurrency("$"); countyModels.add(cookIslands);  countyMap.put("+682",cookIslands);
        CountyModel costaRica = new CountyModel(); costaRica.setName("Costa Rica");   costaRica.setAbb("CR");    costaRica.setCode("+506"); costaRica.setLogo(R.mipmap.flag_cr);costaRica.setCurrency("₡"); countyModels.add(costaRica);  countyMap.put("+506",costaRica);
        CountyModel coteDIvoire = new CountyModel(); coteDIvoire.setName("Côte DIvoire (Ivory Coast)");   coteDIvoire.setAbb("CI");    coteDIvoire.setCode("+225"); coteDIvoire.setLogo(R.mipmap.flag_ci);coteDIvoire.setCurrency("Fr"); countyModels.add(coteDIvoire);  countyMap.put("+225",coteDIvoire);
        CountyModel croatia = new CountyModel(); croatia.setName("Croatia");   croatia.setAbb("HR");    croatia.setCode("+385"); croatia.setLogo(R.mipmap.flag_hr);croatia.setCurrency("kn"); countyModels.add(croatia);  countyMap.put("+385",croatia);
        CountyModel cuba = new CountyModel(); cuba.setName("Cuba");   cuba.setAbb("CU");    cuba.setCode("+53"); cuba.setLogo(R.mipmap.flag_cu);cuba.setCurrency("$"); countyModels.add(cuba);  countyMap.put("+53",cuba);
        CountyModel curaçao = new CountyModel(); curaçao.setName("Curaçao");   curaçao.setAbb("CW");    curaçao.setCode("+599"); curaçao.setLogo(R.mipmap.flag_cw);curaçao.setCurrency("ƒ"); countyModels.add(curaçao);  countyMap.put("+599",curaçao);
        CountyModel cyprus = new CountyModel(); cyprus.setName("Cyprus");   cyprus.setAbb("CY");    cyprus.setCode("+357"); cyprus.setLogo(R.mipmap.flag_cy);cyprus.setCurrency("€"); countyModels.add(cyprus);  countyMap.put("+357",cyprus);
        CountyModel czechia = new CountyModel(); czechia.setName("Czechia");   czechia.setAbb("CZ");    czechia.setCode("+420"); czechia.setLogo(R.mipmap.flag_cz);czechia.setCurrency("Kč"); countyModels.add(czechia);  countyMap.put("+420",czechia);
        CountyModel denmark = new CountyModel(); denmark.setName("Denmark");   denmark.setAbb("DK");    denmark.setCode("+45"); denmark.setLogo(R.mipmap.flag_dk);denmark.setCurrency("kr"); countyModels.add(denmark);  countyMap.put("+45",denmark);
        CountyModel djibouti = new CountyModel(); djibouti.setName("Djibouti");   djibouti.setAbb("DJ");    djibouti.setCode("+253"); djibouti.setLogo(R.mipmap.flag_dj);djibouti.setCurrency("Fr"); countyModels.add(djibouti);  countyMap.put("+253",djibouti);
        CountyModel dominica = new CountyModel(); dominica.setName("Dominica");   dominica.setAbb("DM");    dominica.setCode("+1767"); dominica.setLogo(R.mipmap.flag_dm);dominica.setCurrency("$"); countyModels.add(dominica);  countyMap.put("+1767",dominica);
        CountyModel dominicanRepublic = new CountyModel(); dominicanRepublic.setName("Dominican Republic");   dominicanRepublic.setAbb("DO");    dominicanRepublic.setCode("+1849"); dominicanRepublic.setLogo(R.mipmap.flag_do);dominicanRepublic.setCurrency("RD$"); countyModels.add(dominicanRepublic);  countyMap.put("+1849",dominicanRepublic);
        CountyModel ecuador = new CountyModel(); ecuador.setName("Ecuador");   ecuador.setAbb("EC");    ecuador.setCode("+593"); ecuador.setLogo(R.mipmap.flag_ec);ecuador.setCurrency("$"); countyModels.add(ecuador);  countyMap.put("+593",ecuador);
        CountyModel egypt = new CountyModel(); egypt.setName("Egypt");   egypt.setAbb("EG");    egypt.setCode("+20"); egypt.setLogo(R.mipmap.flag_eg);egypt.setCurrency("£"); countyModels.add(egypt);  countyMap.put("+20",egypt);
        CountyModel elSalvador = new CountyModel(); elSalvador.setName("El Salvador");   elSalvador.setAbb("SV");    elSalvador.setCode("+503"); elSalvador.setLogo(R.mipmap.flag_sv);elSalvador.setCurrency("$"); countyModels.add(elSalvador);  countyMap.put("+503",elSalvador);
        CountyModel equatorialGuinea = new CountyModel(); equatorialGuinea.setName("Equatorial Guinea");   equatorialGuinea.setAbb("GQ");    equatorialGuinea.setCode("+240"); equatorialGuinea.setLogo(R.mipmap.flag_gq);equatorialGuinea.setCurrency("Fr"); countyModels.add(equatorialGuinea);  countyMap.put("+240",equatorialGuinea);
        CountyModel eritrea = new CountyModel(); eritrea.setName("Eritrea");   eritrea.setAbb("ER");    eritrea.setCode("+291"); eritrea.setLogo(R.mipmap.flag_er);eritrea.setCurrency("Nfk"); countyModels.add(eritrea);  countyMap.put("+291",eritrea);
        CountyModel estonia = new CountyModel(); estonia.setName("Estonia");   estonia.setAbb("EE");    estonia.setCode("+372"); estonia.setLogo(R.mipmap.flag_ee);estonia.setCurrency("€"); countyModels.add(estonia);  countyMap.put("+372",estonia);
        CountyModel eswatini = new CountyModel(); eswatini.setName("Eswatini");   eswatini.setAbb("SZ");    eswatini.setCode("+268"); eswatini.setLogo(R.mipmap.flag_sz);eswatini.setCurrency("L"); countyModels.add(eswatini);  countyMap.put("+268",eswatini);
        CountyModel ethiopia = new CountyModel(); ethiopia.setName("Ethiopia");   ethiopia.setAbb("ET");    ethiopia.setCode("+251"); ethiopia.setLogo(R.mipmap.flag_et);ethiopia.setCurrency("Br"); countyModels.add(ethiopia);  countyMap.put("+251",ethiopia);
        CountyModel ealklandIslandsMalvinas = new CountyModel(); ealklandIslandsMalvinas.setName("Falkland Islands (Malvinas)");   ealklandIslandsMalvinas.setAbb("FK");    ealklandIslandsMalvinas.setCode("+500"); ealklandIslandsMalvinas.setLogo(R.mipmap.flag_fk);ealklandIslandsMalvinas.setCurrency("£"); countyModels.add(ealklandIslandsMalvinas);  countyMap.put("+500",ealklandIslandsMalvinas);
        CountyModel faroeIslands = new CountyModel(); faroeIslands.setName("Faroe Islands");   faroeIslands.setAbb("FO");    faroeIslands.setCode("+298"); faroeIslands.setLogo(R.mipmap.flag_fo);faroeIslands.setCurrency("kr"); countyModels.add(faroeIslands);  countyMap.put("+298",faroeIslands);
        CountyModel fiji = new CountyModel(); fiji.setName("Fiji");   fiji.setAbb("FJ");    fiji.setCode("+679"); fiji.setLogo(R.mipmap.flag_fj);fiji.setCurrency("$"); countyModels.add(fiji);  countyMap.put("+679",fiji);
        CountyModel finland = new CountyModel(); finland.setName("Finland");   finland.setAbb("FI");    finland.setCode("+358"); finland.setLogo(R.mipmap.flag_fi);finland.setCurrency("€"); countyModels.add(finland);  countyMap.put("+358",finland);
        CountyModel france = new CountyModel(); france.setName("France");   france.setAbb("FR");    france.setCode("+33"); france.setLogo(R.mipmap.flag_fr);france.setCurrency("€"); countyModels.add(france);  countyMap.put("+33",france);
        CountyModel frenchGuiana = new CountyModel(); frenchGuiana.setName("French Guiana");   frenchGuiana.setAbb("GF");    frenchGuiana.setCode("+594"); frenchGuiana.setLogo(R.mipmap.flag_gf);frenchGuiana.setCurrency("€"); countyModels.add(frenchGuiana);  countyMap.put("+594",frenchGuiana);
        CountyModel frenchPolynesia = new CountyModel(); frenchPolynesia.setName("French Polynesia");   frenchPolynesia.setAbb("PF");    frenchPolynesia.setCode("+689"); frenchPolynesia.setLogo(R.mipmap.flag_pf);frenchPolynesia.setCurrency("₣"); countyModels.add(frenchPolynesia);  countyMap.put("+689",frenchPolynesia);
        CountyModel fabon = new CountyModel(); fabon.setName("Gabon");   fabon.setAbb("GA");    fabon.setCode("+241"); fabon.setLogo(R.mipmap.flag_ga);fabon.setCurrency("Fr"); countyModels.add(fabon);  countyMap.put("+241",fabon);
        CountyModel gambia = new CountyModel(); gambia.setName("Gambia");   gambia.setAbb("GM");    gambia.setCode("+220"); gambia.setLogo(R.mipmap.flag_gm);gambia.setCurrency("D"); countyModels.add(gambia);  countyMap.put("+220",gambia);
        CountyModel georgia = new CountyModel(); georgia.setName("Georgia");   georgia.setAbb("GE");    georgia.setCode("+995"); georgia.setLogo(R.mipmap.flag_ge);georgia.setCurrency("₾"); countyModels.add(georgia);  countyMap.put("+995",georgia);
        CountyModel germany = new CountyModel(); germany.setName("Germany");   germany.setAbb("DE");    germany.setCode("+49"); germany.setLogo(R.mipmap.flag_de);germany.setCurrency("€"); countyModels.add(germany);  countyMap.put("+49",germany);
        CountyModel ghana = new CountyModel(); ghana.setName("Ghana");   ghana.setAbb("GH");    ghana.setCode("+233"); ghana.setLogo(R.mipmap.flag_gh);ghana.setCurrency("₵"); countyModels.add(ghana);  countyMap.put("+233",ghana);
        CountyModel gibraltar = new CountyModel(); gibraltar.setName("Gibraltar");   gibraltar.setAbb("GI");    gibraltar.setCode("+350"); gibraltar.setLogo(R.mipmap.flag_gi);gibraltar.setCurrency("£"); countyModels.add(gibraltar);  countyMap.put("+350",gibraltar);
        CountyModel greece = new CountyModel(); greece.setName("Greece");   greece.setAbb("GR");    greece.setCode("+30"); greece.setLogo(R.mipmap.flag_gr);greece.setCurrency("€"); countyModels.add(greece);  countyMap.put("+30",greece);
        CountyModel greenland = new CountyModel(); greenland.setName("Greenland");   greenland.setAbb("GL");    greenland.setCode("+299"); greenland.setLogo(R.mipmap.flag_gl);greenland.setCurrency("kr"); countyModels.add(greenland);  countyMap.put("+299",greenland);
        CountyModel grenada = new CountyModel(); grenada.setName("Grenada");   grenada.setAbb("GD");    grenada.setCode("+1473"); grenada.setLogo(R.mipmap.flag_gd);grenada.setCurrency("$"); countyModels.add(grenada);  countyMap.put("+1473",grenada);
        CountyModel guadeloupeFrench = new CountyModel(); guadeloupeFrench.setName("Guadeloupe (French)");   guadeloupeFrench.setAbb("GP");    guadeloupeFrench.setCode("+590"); guadeloupeFrench.setLogo(R.mipmap.flag_gp);guadeloupeFrench.setCurrency("€"); countyModels.add(guadeloupeFrench);  countyMap.put("+590",guadeloupeFrench);
        CountyModel guamUSA = new CountyModel(); guamUSA.setName("Guam (USA)");   guamUSA.setAbb("GU");    guamUSA.setCode("+1671"); guamUSA.setLogo(R.mipmap.flag_gu);guamUSA.setCurrency("$"); countyModels.add(guamUSA);  countyMap.put("+1671",guamUSA);
        CountyModel guatemala = new CountyModel(); guatemala.setName("Guatemala");   guatemala.setAbb("GT");    guatemala.setCode("+502"); guatemala.setLogo(R.mipmap.flag_gt);guatemala.setCurrency("Q"); countyModels.add(guatemala);  countyMap.put("+502",guatemala);
        CountyModel guernsey = new CountyModel(); guernsey.setName("Guernsey");   guernsey.setAbb("GG");    guernsey.setCode("+44"); guernsey.setLogo(R.mipmap.flag_gg);guernsey.setCurrency("£"); countyModels.add(guernsey);  countyMap.put("+44",guernsey);
        CountyModel guinea = new CountyModel(); guinea.setName("Guinea");   guinea.setAbb("GN");    guinea.setCode("+224"); guinea.setLogo(R.mipmap.flag_gn);guinea.setCurrency("Fr"); countyModels.add(guinea);  countyMap.put("+224",guinea);
        CountyModel guineaBissau = new CountyModel(); guineaBissau.setName("Guinea Bissau");   guineaBissau.setAbb("GW");    guineaBissau.setCode("+245"); guineaBissau.setLogo(R.mipmap.flag_gw);guineaBissau.setCurrency("Fr"); countyModels.add(guineaBissau);  countyMap.put("+245",guineaBissau);
        CountyModel guyana = new CountyModel(); guyana.setName("Guyana");   guyana.setAbb("GY");    guyana.setCode("+592"); guyana.setLogo(R.mipmap.flag_gy);guyana.setCurrency("$"); countyModels.add(guyana);  countyMap.put("+592",guyana);
        CountyModel haiti = new CountyModel(); haiti.setName("Haiti");   haiti.setAbb("HT");    haiti.setCode("+509"); haiti.setLogo(R.mipmap.flag_ht);haiti.setCurrency("G"); countyModels.add(haiti);  countyMap.put("+509",haiti);
        CountyModel holySee = new CountyModel(); holySee.setName("Holy See, Vatican City");   holySee.setAbb("VA");    holySee.setCode("+379"); holySee.setLogo(R.mipmap.flag_va);holySee.setCurrency("€"); countyModels.add(holySee);  countyMap.put("+379",holySee);
        CountyModel honduras = new CountyModel(); honduras.setName("Honduras");   honduras.setAbb("HN");    honduras.setCode("+504"); honduras.setLogo(R.mipmap.flag_hn);honduras.setCurrency("L"); countyModels.add(honduras);  countyMap.put("+504",honduras);
        CountyModel hongKong = new CountyModel(); hongKong.setName("Hong Kong");   hongKong.setAbb("HK");    hongKong.setCode("+852"); hongKong.setLogo(R.mipmap.flag_hk);hongKong.setCurrency("$"); countyModels.add(hongKong);  countyMap.put("+852",hongKong);
        CountyModel hungary = new CountyModel(); hungary.setName("Hungary");   hungary.setAbb("HU");    hungary.setCode("+36"); hungary.setLogo(R.mipmap.flag_hu);hungary.setCurrency("Ft"); countyModels.add(hungary);  countyMap.put("+36",hungary);
        CountyModel iceland = new CountyModel(); iceland.setName("Iceland");   iceland.setAbb("IS");    iceland.setCode("+354"); iceland.setLogo(R.mipmap.flag_is);iceland.setCurrency("kr"); countyModels.add(iceland);  countyMap.put("+354",iceland);
        CountyModel india = new CountyModel(); india.setName("India");   india.setAbb("IN");    india.setCode("+91"); india.setLogo(R.mipmap.flag_in);india.setCurrency("₹"); countyModels.add(india);  countyMap.put("+91",india);
        CountyModel indonesia = new CountyModel(); indonesia.setName("Indonesia");   indonesia.setAbb("ID");    indonesia.setCode("+62"); indonesia.setLogo(R.mipmap.flag_id);indonesia.setCurrency("Rp"); countyModels.add(indonesia);  countyMap.put("+62",indonesia);
        CountyModel iran = new CountyModel(); iran.setName("Iran");   iran.setAbb("IR");    iran.setCode("+98"); iran.setLogo(R.mipmap.flag_ir);iran.setCurrency("﷼"); countyModels.add(iran);  countyMap.put("+98",iran);
        CountyModel iraq = new CountyModel(); iraq.setName("Iraq");   iraq.setAbb("IQ");    iraq.setCode("+964"); iraq.setLogo(R.mipmap.flag_iq);iraq.setCurrency("ع.د"); countyModels.add(iraq);  countyMap.put("+964",iraq);
        CountyModel ireland = new CountyModel(); ireland.setName("Ireland");   ireland.setAbb("IE");    ireland.setCode("+353"); ireland.setLogo(R.mipmap.flag_ie);ireland.setCurrency("€"); countyModels.add(ireland);  countyMap.put("+353",ireland);
        CountyModel isleofman = new CountyModel(); isleofman.setName("Isle of Man");   isleofman.setAbb("IM");    isleofman.setCode("+44"); isleofman.setLogo(R.mipmap.flag_im);isleofman.setCurrency("£"); countyModels.add(isleofman);  countyMap.put("+44",isleofman);
        CountyModel israel = new CountyModel(); israel.setName("Israel");   israel.setAbb("IL");    israel.setCode("+972"); israel.setLogo(R.mipmap.flag_il);israel.setCurrency("₪"); countyModels.add(israel);  countyMap.put("+972",israel);
        CountyModel italy = new CountyModel(); italy.setName("Italy");   italy.setAbb("IT");    italy.setCode("+39"); italy.setLogo(R.mipmap.flag_it);italy.setCurrency("€"); countyModels.add(italy);  countyMap.put("+39",italy);
        CountyModel jamaica = new CountyModel(); jamaica.setName("Jamaica");   jamaica.setAbb("JM");    jamaica.setCode("+1876"); jamaica.setLogo(R.mipmap.flag_jm);jamaica.setCurrency("$"); countyModels.add(jamaica);  countyMap.put("+1876",jamaica);
        CountyModel japan = new CountyModel(); japan.setName("Japan");   japan.setAbb("JP");    japan.setCode("+81"); japan.setLogo(R.mipmap.flag_jp);japan.setCurrency("¥"); countyModels.add(japan);  countyMap.put("+81",japan);
        CountyModel jersey = new CountyModel(); jersey.setName("Jersey");   jersey.setAbb("JE");    jersey.setCode("+44"); jersey.setLogo(R.mipmap.flag_je);jersey.setCurrency("£"); countyModels.add(jersey);  countyMap.put("+44",jersey);
        CountyModel jordan = new CountyModel(); jordan.setName("Jordan");   jordan.setAbb("JO");    jordan.setCode("+962"); jordan.setLogo(R.mipmap.flag_jo);jordan.setCurrency("د.ا"); countyModels.add(jordan);  countyMap.put("+962",jordan);
        CountyModel kazakhstan = new CountyModel(); kazakhstan.setName("Kazakhstan");   kazakhstan.setAbb("KZ");    kazakhstan.setCode("+7"); kazakhstan.setLogo(R.mipmap.flag_kz);kazakhstan.setCurrency("₸"); countyModels.add(kazakhstan);  countyMap.put("+7",kazakhstan);
        CountyModel kenya = new CountyModel(); kenya.setName("Kenya");   kenya.setAbb("KE");    kenya.setCode("+254"); kenya.setLogo(R.mipmap.flag_ke);kenya.setCurrency("Sh"); countyModels.add(kenya);  countyMap.put("+254",kenya);
        CountyModel kiribati = new CountyModel(); kiribati.setName("Kiribati");   kiribati.setAbb("KI");    kiribati.setCode("+686"); kiribati.setLogo(R.mipmap.flag_ki);kiribati.setCurrency("$"); countyModels.add(kiribati);  countyMap.put("+686",kiribati);
        CountyModel koreaNorth = new CountyModel(); koreaNorth.setName("Korea-North");   koreaNorth.setAbb("KP");    koreaNorth.setCode("+850"); koreaNorth.setLogo(R.mipmap.flag_kp);koreaNorth.setCurrency("₩"); countyModels.add(koreaNorth);  countyMap.put("+850",koreaNorth);
        CountyModel koreaSouth = new CountyModel(); koreaSouth.setName("Korea-South");   koreaSouth.setAbb("KR");    koreaSouth.setCode("+82"); koreaSouth.setLogo(R.mipmap.flag_kr);koreaSouth.setCurrency("₩"); countyModels.add(koreaSouth);  countyMap.put("+82",koreaSouth);
        CountyModel kosovo = new CountyModel(); kosovo.setName("Kosovo");   kosovo.setAbb("XK");    kosovo.setCode("+383"); kosovo.setLogo(R.mipmap.flag_xk);kosovo.setCurrency("€"); countyModels.add(kosovo);  countyMap.put("+383",kosovo);
        CountyModel kuwait = new CountyModel(); kuwait.setName("Kuwait");   kuwait.setAbb("KW");    kuwait.setCode("+965"); kuwait.setLogo(R.mipmap.flag_kw);kuwait.setCurrency("د.ك"); countyModels.add(kuwait);  countyMap.put("+965",kuwait);
        CountyModel kyrgyzstan = new CountyModel(); kyrgyzstan.setName("Kyrgyzstan");   kyrgyzstan.setAbb("KG");    kyrgyzstan.setCode("+996"); kyrgyzstan.setLogo(R.mipmap.flag_kg);kyrgyzstan.setCurrency("с"); countyModels.add(kyrgyzstan);  countyMap.put("+996",kyrgyzstan);
        CountyModel laos = new CountyModel(); laos.setName("Laos");   laos.setAbb("LA");    laos.setCode("+856"); laos.setLogo(R.mipmap.flag_la);laos.setCurrency("₭"); countyModels.add(laos);  countyMap.put("+856",laos);
        CountyModel latvia = new CountyModel(); latvia.setName("Latvia");   latvia.setAbb("LV");    latvia.setCode("+371"); latvia.setLogo(R.mipmap.flag_lv);latvia.setCurrency("€"); countyModels.add(latvia);  countyMap.put("+371",latvia);
        CountyModel lebanon = new CountyModel(); lebanon.setName("Lebanon");   lebanon.setAbb("LB");    lebanon.setCode("+961"); lebanon.setLogo(R.mipmap.flag_lb);lebanon.setCurrency("ل.ل"); countyModels.add(lebanon);  countyMap.put("+961",lebanon);
        CountyModel lesotho = new CountyModel(); lesotho.setName("Lesotho");   lesotho.setAbb("LS");    lesotho.setCode("+266"); lesotho.setLogo(R.mipmap.flag_ls);lesotho.setCurrency("L"); countyModels.add(lesotho);  countyMap.put("+266",lesotho);
        CountyModel liberia = new CountyModel(); liberia.setName("Liberia");   liberia.setAbb("LR");    liberia.setCode("+231"); liberia.setLogo(R.mipmap.flag_lr);liberia.setCurrency("$"); countyModels.add(liberia);  countyMap.put("+231",liberia);
        CountyModel libya = new CountyModel(); libya.setName("Libya");   libya.setAbb("LY");    libya.setCode("+218"); libya.setLogo(R.mipmap.flag_ly);libya.setCurrency("ل.د"); countyModels.add(libya);  countyMap.put("+218",libya);
        CountyModel liechtenstein = new CountyModel(); liechtenstein.setName("Liechtenstein");   liechtenstein.setAbb("LI");    liechtenstein.setCode("+423"); liechtenstein.setLogo(R.mipmap.flag_li);liechtenstein.setCurrency("Fr."); countyModels.add(liechtenstein);  countyMap.put("+423",liechtenstein);
        CountyModel lithuania = new CountyModel(); lithuania.setName("Lithuania");   lithuania.setAbb("LT");    lithuania.setCode("+370"); lithuania.setLogo(R.mipmap.flag_lt);lithuania.setCurrency("€"); countyModels.add(lithuania);  countyMap.put("+370",lithuania);
        CountyModel luxembourg = new CountyModel(); luxembourg.setName("Luxembourg");   luxembourg.setAbb("LU");    luxembourg.setCode("+352"); luxembourg.setLogo(R.mipmap.flag_lu);luxembourg.setCurrency("€"); countyModels.add(luxembourg);  countyMap.put("+352",luxembourg);
        CountyModel macao = new CountyModel(); macao.setName("Macao");   macao.setAbb("MO");    macao.setCode("+853"); macao.setLogo(R.mipmap.flag_mo);macao.setCurrency("$"); countyModels.add(macao);  countyMap.put("+853",macao);
        CountyModel madagascar = new CountyModel(); madagascar.setName("Madagascar");   madagascar.setAbb("MG");    madagascar.setCode("+261"); madagascar.setLogo(R.mipmap.flag_mg);madagascar.setCurrency("Ar"); countyModels.add(madagascar);  countyMap.put("+261",madagascar);
        CountyModel malawi = new CountyModel(); malawi.setName("Malawi");   malawi.setAbb("MW");    malawi.setCode("+265"); malawi.setLogo(R.mipmap.flag_mw);malawi.setCurrency("MK"); countyModels.add(malawi);  countyMap.put("+265",malawi);
        CountyModel malaysia = new CountyModel(); malaysia.setName("Malaysia");   malaysia.setAbb("MY");    malaysia.setCode("+60"); malaysia.setLogo(R.mipmap.flag_my);malaysia.setCurrency("RM"); countyModels.add(malaysia);  countyMap.put("+60",malaysia);
        CountyModel maldives = new CountyModel(); maldives.setName("Maldives");   maldives.setAbb("MV");    maldives.setCode("+960"); maldives.setLogo(R.mipmap.flag_mv);maldives.setCurrency(".ރ"); countyModels.add(maldives);  countyMap.put("+960",maldives);
        CountyModel mali = new CountyModel(); mali.setName("Mali");   mali.setAbb("ML");    mali.setCode("+223"); mali.setLogo(R.mipmap.flag_ml);mali.setCurrency("Fr"); countyModels.add(mali);  countyMap.put("+223",mali);
        CountyModel malta = new CountyModel(); malta.setName("Malta");   malta.setAbb("MT");    malta.setCode("+356"); malta.setLogo(R.mipmap.flag_mt);malta.setCurrency("€"); countyModels.add(malta);  countyMap.put("+356",malta);
        CountyModel marshallIslands = new CountyModel(); marshallIslands.setName("Marshall Islands");   marshallIslands.setAbb("MH");    marshallIslands.setCode("+692"); marshallIslands.setLogo(R.mipmap.flag_mh);marshallIslands.setCurrency("$"); countyModels.add(marshallIslands);  countyMap.put("+692",marshallIslands);
        CountyModel martiniqueFrench = new CountyModel(); martiniqueFrench.setName("Martinique (French)");   martiniqueFrench.setAbb("MQ");    martiniqueFrench.setCode("+596"); martiniqueFrench.setLogo(R.mipmap.flag_mq);martiniqueFrench.setCurrency("€"); countyModels.add(martiniqueFrench);  countyMap.put("+596",martiniqueFrench);
        CountyModel mauritania = new CountyModel(); mauritania.setName("Mauritania");   mauritania.setAbb("MR");    mauritania.setCode("+222"); mauritania.setLogo(R.mipmap.flag_mr);mauritania.setCurrency("UM"); countyModels.add(mauritania);  countyMap.put("+222",mauritania);
        CountyModel mauritius = new CountyModel(); mauritius.setName("Mauritius");   mauritius.setAbb("MU");    mauritius.setCode("+230"); mauritius.setLogo(R.mipmap.flag_mu);mauritius.setCurrency("₨"); countyModels.add(mauritius);  countyMap.put("+230",mauritius);
        CountyModel mayotte = new CountyModel(); mayotte.setName("Mayotte");   mayotte.setAbb("YT");    mayotte.setCode("+262"); mayotte.setLogo(R.mipmap.flag_yt);mayotte.setCurrency("€"); countyModels.add(mayotte);  countyMap.put("+262",mayotte);
        CountyModel mexico = new CountyModel(); mexico.setName("Mexico");   mexico.setAbb("MX");    mexico.setCode("+52"); mexico.setLogo(R.mipmap.flag_mx);mexico.setCurrency("$"); countyModels.add(mexico);  countyMap.put("+52",mexico);
        CountyModel micronesia = new CountyModel(); micronesia.setName("Micronesia");   micronesia.setAbb("FM");    micronesia.setCode("+691"); micronesia.setLogo(R.mipmap.flag_fm);micronesia.setCurrency("$"); countyModels.add(micronesia);  countyMap.put("+691",micronesia);
        CountyModel moldova = new CountyModel(); moldova.setName("Moldova");   moldova.setAbb("MD");    moldova.setCode("+373"); moldova.setLogo(R.mipmap.flag_md);moldova.setCurrency("L"); countyModels.add(moldova);  countyMap.put("+373",moldova);
        CountyModel monaco = new CountyModel(); monaco.setName("Monaco");   monaco.setAbb("MC");    monaco.setCode("+377"); monaco.setLogo(R.mipmap.flag_mc);monaco.setCurrency("€"); countyModels.add(monaco);  countyMap.put("+377",monaco);
        CountyModel mongolia = new CountyModel(); mongolia.setName("Mongolia");   mongolia.setAbb("MN");    mongolia.setCode("+976"); mongolia.setLogo(R.mipmap.flag_mn);mongolia.setCurrency("₮"); countyModels.add(mongolia);  countyMap.put("+976",mongolia);
        CountyModel montenegro = new CountyModel(); montenegro.setName("Montenegro");   montenegro.setAbb("ME");    montenegro.setCode("+382"); montenegro.setLogo(R.mipmap.flag_me);montenegro.setCurrency("€"); countyModels.add(montenegro);  countyMap.put("+382",montenegro);
        CountyModel montserrat = new CountyModel(); montserrat.setName("Montserrat");   montserrat.setAbb("MS");    montserrat.setCode("+1664"); montserrat.setLogo(R.mipmap.flag_ms);montserrat.setCurrency("$"); countyModels.add(montserrat);  countyMap.put("+1664",montserrat);
        CountyModel morocco = new CountyModel(); morocco.setName("Morocco");   morocco.setAbb("MA");    morocco.setCode("+212"); morocco.setLogo(R.mipmap.flag_ma);morocco.setCurrency("د.م."); countyModels.add(morocco);  countyMap.put("+212",morocco);
        CountyModel mozambique = new CountyModel(); mozambique.setName("Mozambique");   mozambique.setAbb("MZ");    mozambique.setCode("+258"); mozambique.setLogo(R.mipmap.flag_mz);mozambique.setCurrency("MT"); countyModels.add(mozambique);  countyMap.put("+258",mozambique);
        CountyModel myanmar = new CountyModel(); myanmar.setName("Myanmar");   myanmar.setAbb("MM");    myanmar.setCode("+95"); myanmar.setLogo(R.mipmap.flag_mm);myanmar.setCurrency("Ks"); countyModels.add(myanmar);  countyMap.put("+95",myanmar);
        CountyModel namibia = new CountyModel(); namibia.setName("Namibia");   namibia.setAbb("NA");    namibia.setCode("+264"); namibia.setLogo(R.mipmap.flag_na);namibia.setCurrency("$"); countyModels.add(namibia);  countyMap.put("+264",namibia);
        CountyModel nauru = new CountyModel(); nauru.setName("Nauru");   nauru.setAbb("NR");    nauru.setCode("+674"); nauru.setLogo(R.mipmap.flag_nr);nauru.setCurrency("$"); countyModels.add(nauru);  countyMap.put("+674",nauru);
        CountyModel nepal = new CountyModel(); nepal.setName("Nepal");   nepal.setAbb("NP");    nepal.setCode("+977"); nepal.setLogo(R.mipmap.flag_np);nepal.setCurrency("रू"); countyModels.add(nepal);  countyMap.put("+977",nepal);
        CountyModel netherlands = new CountyModel(); netherlands.setName("Netherlands");   netherlands.setAbb("NL");    netherlands.setCode("+31"); netherlands.setLogo(R.mipmap.flag_nl);netherlands.setCurrency("€"); countyModels.add(netherlands);  countyMap.put("+31",netherlands);
        CountyModel newCaledoniaFrench = new CountyModel(); newCaledoniaFrench.setName("New Caledonia (French)");   newCaledoniaFrench.setAbb("NC");    newCaledoniaFrench.setCode("+687"); newCaledoniaFrench.setLogo(R.mipmap.flag_nc);newCaledoniaFrench.setCurrency("₣"); countyModels.add(newCaledoniaFrench);  countyMap.put("+687",newCaledoniaFrench);
        CountyModel newZealand = new CountyModel(); newZealand.setName("New Zealand");   newZealand.setAbb("NZ");    newZealand.setCode("+64"); newZealand.setLogo(R.mipmap.flag_nz);newZealand.setCurrency("$"); countyModels.add(newZealand);  countyMap.put("+64",newZealand);
        CountyModel nicaragua = new CountyModel(); nicaragua.setName("Nicaragua");   nicaragua.setAbb("NI");    nicaragua.setCode("+505"); nicaragua.setLogo(R.mipmap.flag_ni);nicaragua.setCurrency("C$"); countyModels.add(nicaragua);  countyMap.put("+505",nicaragua);
        CountyModel niger = new CountyModel(); niger.setName("Niger");   niger.setAbb("NE");    niger.setCode("+227"); niger.setLogo(R.mipmap.flag_ne);niger.setCurrency("Fr"); countyModels.add(niger);  countyMap.put("+227",niger);
        CountyModel nigeria = new CountyModel(); nigeria.setName("Nigeria");   nigeria.setAbb("NG");    nigeria.setCode("+234"); nigeria.setLogo(R.mipmap.flag_ng);nigeria.setCurrency("₦"); countyModels.add(nigeria);  countyMap.put("+234",nigeria);
        CountyModel niue = new CountyModel(); niue.setName("Niue");   niue.setAbb("NU");    niue.setCode("+683"); niue.setLogo(R.mipmap.flag_nu);niue.setCurrency("$"); countyModels.add(niue);  countyMap.put("+683",niue);
        CountyModel norfolkIsland = new CountyModel(); norfolkIsland.setName("Norfolk Island");   norfolkIsland.setAbb("NF");    norfolkIsland.setCode("+672"); norfolkIsland.setLogo(R.mipmap.flag_nf);norfolkIsland.setCurrency("$"); countyModels.add(norfolkIsland);  countyMap.put("+672",norfolkIsland);
        CountyModel northmacedonia = new CountyModel(); northmacedonia.setName("North Macedonia");   northmacedonia.setAbb("MK");    northmacedonia.setCode("+389"); northmacedonia.setLogo(R.mipmap.flag_mk);northmacedonia.setCurrency("ден"); countyModels.add(northmacedonia);  countyMap.put("+389",northmacedonia);
        CountyModel northerncyprus = new CountyModel(); northerncyprus.setName("Northern Cyprus");   northerncyprus.setAbb("CY");    northerncyprus.setCode("+90"); northerncyprus.setLogo(R.mipmap.flag_cy);northerncyprus.setCurrency("₺"); countyModels.add(northerncyprus);  countyMap.put("+90",northerncyprus);
        CountyModel northernMarianaIslands = new CountyModel(); northernMarianaIslands.setName("Northern Mariana Islands");   northernMarianaIslands.setAbb("MP");    northernMarianaIslands.setCode("+1670"); northernMarianaIslands.setLogo(R.mipmap.flag_mp);northernMarianaIslands.setCurrency("$"); countyModels.add(northernMarianaIslands);  countyMap.put("+1670",northernMarianaIslands);
        CountyModel norway = new CountyModel(); norway.setName("Norway");   norway.setAbb("NO");    norway.setCode("+47"); norway.setLogo(R.mipmap.flag_no);norway.setCurrency("kr"); countyModels.add(norway);  countyMap.put("+47",norway);
        CountyModel oman = new CountyModel(); oman.setName("Oman");   oman.setAbb("OM");    oman.setCode("+968"); oman.setLogo(R.mipmap.flag_om);oman.setCurrency("ر.ع."); countyModels.add(oman);  countyMap.put("+968",oman);
        CountyModel pakistan = new CountyModel(); pakistan.setName("Pakistan");   pakistan.setAbb("PK");    pakistan.setCode("+92"); pakistan.setLogo(R.mipmap.flag_pk);pakistan.setCurrency("₨"); countyModels.add(pakistan);  countyMap.put("+92",pakistan);
        CountyModel palau = new CountyModel(); palau.setName("Palau");   palau.setAbb("PW");    palau.setCode("+680"); palau.setLogo(R.mipmap.flag_pw);palau.setCurrency("$"); countyModels.add(palau);  countyMap.put("+680",palau);
        CountyModel palestine = new CountyModel(); palestine.setName("Palestine");   palestine.setAbb("PS");    palestine.setCode("+970"); palestine.setLogo(R.mipmap.flag_ps);palestine.setCurrency("₪"); countyModels.add(palestine);  countyMap.put("+970",palestine);
        CountyModel panama = new CountyModel(); panama.setName("Panama");   panama.setAbb("PA");    panama.setCode("+507"); panama.setLogo(R.mipmap.flag_pa);panama.setCurrency("$"); countyModels.add(panama);  countyMap.put("+507",panama);
        CountyModel papuaNewGuinea = new CountyModel(); papuaNewGuinea.setName("Papua New Guinea");   papuaNewGuinea.setAbb("PG");    papuaNewGuinea.setCode("+675"); papuaNewGuinea.setLogo(R.mipmap.flag_pg);papuaNewGuinea.setCurrency("K"); countyModels.add(papuaNewGuinea);  countyMap.put("+675",papuaNewGuinea);
        CountyModel paraguay = new CountyModel(); paraguay.setName("Paraguay");   paraguay.setAbb("PY");    paraguay.setCode("+595"); paraguay.setLogo(R.mipmap.flag_py);paraguay.setCurrency("₲"); countyModels.add(paraguay);  countyMap.put("+595",paraguay);
        CountyModel peru = new CountyModel(); peru.setName("Peru");   peru.setAbb("PE");    peru.setCode("+51"); peru.setLogo(R.mipmap.flag_pe);peru.setCurrency("S/."); countyModels.add(peru);  countyMap.put("+51",peru);
        CountyModel philippines = new CountyModel(); philippines.setName("Philippines");   philippines.setAbb("PH");    philippines.setCode("+63"); philippines.setLogo(R.mipmap.flag_ph);philippines.setCurrency("₱"); countyModels.add(philippines);  countyMap.put("+63",philippines);
        CountyModel pitcairnIsland = new CountyModel(); pitcairnIsland.setName("Pitcairn Island");   pitcairnIsland.setAbb("PN");    pitcairnIsland.setCode("+870"); pitcairnIsland.setLogo(R.mipmap.flag_pn);pitcairnIsland.setCurrency("$"); countyModels.add(pitcairnIsland);  countyMap.put("+870",pitcairnIsland);
        CountyModel poland = new CountyModel(); poland.setName("Poland");   poland.setAbb("PL");    poland.setCode("+48"); poland.setLogo(R.mipmap.flag_pl);poland.setCurrency("zł"); countyModels.add(poland);  countyMap.put("+48",poland);
        CountyModel portugal = new CountyModel(); portugal.setName("Portugal");   portugal.setAbb("PT");    portugal.setCode("+351"); portugal.setLogo(R.mipmap.flag_pt);portugal.setCurrency("€"); countyModels.add(portugal);  countyMap.put("+351",portugal);
        CountyModel puertoRico = new CountyModel(); puertoRico.setName("Puerto Rico");   puertoRico.setAbb("PR");    puertoRico.setCode("+1787"); puertoRico.setLogo(R.mipmap.flag_pr);puertoRico.setCurrency("$"); countyModels.add(puertoRico);  countyMap.put("+1787",puertoRico);
        CountyModel qatar = new CountyModel(); qatar.setName("Qatar");   qatar.setAbb("QA");    qatar.setCode("+974"); qatar.setLogo(R.mipmap.flag_qa);qatar.setCurrency("ر.ق"); countyModels.add(qatar);  countyMap.put("+974",qatar);
        CountyModel reunionFrench = new CountyModel(); reunionFrench.setName("Reunion (French)");   reunionFrench.setAbb("RE");    reunionFrench.setCode("+262"); reunionFrench.setLogo(R.mipmap.flag_re);reunionFrench.setCurrency("€"); countyModels.add(reunionFrench);  countyMap.put("+262",reunionFrench);
        CountyModel romania = new CountyModel(); romania.setName("Romania");   romania.setAbb("RO");    romania.setCode("+40"); romania.setLogo(R.mipmap.flag_ro);romania.setCurrency("lei"); countyModels.add(romania);  countyMap.put("+40",romania);
        CountyModel russia = new CountyModel(); russia.setName("Russia");   russia.setAbb("RU");    russia.setCode("+7"); russia.setLogo(R.mipmap.flag_ru);russia.setCurrency("₽"); countyModels.add(russia);  countyMap.put("+7",russia);
        CountyModel rwanda = new CountyModel(); rwanda.setName("Rwanda");   rwanda.setAbb("RW");    rwanda.setCode("+250"); rwanda.setLogo(R.mipmap.flag_rw);rwanda.setCurrency("Fr"); countyModels.add(rwanda);  countyMap.put("+250",rwanda);
        CountyModel saintHelena = new CountyModel(); saintHelena.setName("Saint Helena, Ascension, Tristan da Cunha");   saintHelena.setAbb("SH");    saintHelena.setCode("+290"); saintHelena.setLogo(R.mipmap.flag_sh);saintHelena.setCurrency("£"); countyModels.add(saintHelena);  countyMap.put("+290",saintHelena);
        CountyModel saintKittsNevisAnguilla = new CountyModel(); saintKittsNevisAnguilla.setName("Saint Kitts & Nevis Anguilla");   saintKittsNevisAnguilla.setAbb("KN");    saintKittsNevisAnguilla.setCode("+1869"); saintKittsNevisAnguilla.setLogo(R.mipmap.flag_kn);saintKittsNevisAnguilla.setCurrency("$"); countyModels.add(saintKittsNevisAnguilla);  countyMap.put("+1869",saintKittsNevisAnguilla);
        CountyModel saintLucia = new CountyModel(); saintLucia.setName("Saint Lucia");   saintLucia.setAbb("LC");    saintLucia.setCode("+1758"); saintLucia.setLogo(R.mipmap.flag_lc);saintLucia.setCurrency("$"); countyModels.add(saintLucia);  countyMap.put("+1758",saintLucia);
        CountyModel saintPierreandMiquelon = new CountyModel(); saintPierreandMiquelon.setName("Saint Pierre and Miquelon");   saintPierreandMiquelon.setAbb("PM");    saintPierreandMiquelon.setCode("+508"); saintPierreandMiquelon.setLogo(R.mipmap.flag_pm);saintPierreandMiquelon.setCurrency("€"); countyModels.add(saintPierreandMiquelon);  countyMap.put("+508",saintPierreandMiquelon);
        CountyModel saintVincentGrenadines = new CountyModel(); saintVincentGrenadines.setName("Saint Vincent & Grenadines");   saintVincentGrenadines.setAbb("VC");    saintVincentGrenadines.setCode("+1784"); saintVincentGrenadines.setLogo(R.mipmap.flag_vc);saintVincentGrenadines.setCurrency("$"); countyModels.add(saintVincentGrenadines);  countyMap.put("+1784",saintVincentGrenadines);
        CountyModel samoa = new CountyModel(); samoa.setName("Samoa");   samoa.setAbb("WS");    samoa.setCode("+685"); samoa.setLogo(R.mipmap.flag_ws);samoa.setCurrency("T"); countyModels.add(samoa);  countyMap.put("+685",samoa);
        CountyModel sanMarino = new CountyModel(); sanMarino.setName("San Marino");   sanMarino.setAbb("SM");    sanMarino.setCode("+378"); sanMarino.setLogo(R.mipmap.flag_sm);sanMarino.setCurrency("€"); countyModels.add(sanMarino);  countyMap.put("+378",sanMarino);
        CountyModel saoTomeandPrincipe = new CountyModel(); saoTomeandPrincipe.setName("Sao Tome and Principe");   saoTomeandPrincipe.setAbb("ST");    saoTomeandPrincipe.setCode("+239"); saoTomeandPrincipe.setLogo(R.mipmap.flag_st);saoTomeandPrincipe.setCurrency("Db"); countyModels.add(saoTomeandPrincipe);  countyMap.put("+239",saoTomeandPrincipe);
        CountyModel saudiArabia = new CountyModel(); saudiArabia.setName("Saudi Arabia");   saudiArabia.setAbb("SA");    saudiArabia.setCode("+966"); saudiArabia.setLogo(R.mipmap.flag_sa);saudiArabia.setCurrency("﷼"); countyModels.add(saudiArabia);  countyMap.put("+966",saudiArabia);
        CountyModel senegal = new CountyModel(); senegal.setName("Senegal");   senegal.setAbb("SN");    senegal.setCode("+221"); senegal.setLogo(R.mipmap.flag_sn);senegal.setCurrency("Fr"); countyModels.add(senegal);  countyMap.put("+221",senegal);
        CountyModel serbia = new CountyModel(); serbia.setName("Serbia");   serbia.setAbb("RS");    serbia.setCode("+381"); serbia.setLogo(R.mipmap.flag_rs);serbia.setCurrency("дин."); countyModels.add(serbia);  countyMap.put("+381",serbia);
        CountyModel seychelles = new CountyModel(); seychelles.setName("Seychelles");   seychelles.setAbb("SC");    seychelles.setCode("+248"); seychelles.setLogo(R.mipmap.flag_sc);seychelles.setCurrency("₨"); countyModels.add(seychelles);  countyMap.put("+248",seychelles);
        CountyModel sierraLeone = new CountyModel(); sierraLeone.setName("Sierra Leone");   sierraLeone.setAbb("SL");    sierraLeone.setCode("+232"); sierraLeone.setLogo(R.mipmap.flag_sl);sierraLeone.setCurrency("Le"); countyModels.add(sierraLeone);  countyMap.put("+232",sierraLeone);
        CountyModel singapore = new CountyModel(); singapore.setName("Singapore");   singapore.setAbb("SG");    singapore.setCode("+65"); singapore.setLogo(R.mipmap.flag_sg);singapore.setCurrency("$"); countyModels.add(singapore);  countyMap.put("+65",singapore);
        CountyModel sintmaarten = new CountyModel(); sintmaarten.setName("Sint Maarten");   sintmaarten.setAbb("SX");    sintmaarten.setCode("+599"); sintmaarten.setLogo(R.mipmap.flag_sx);sintmaarten.setCurrency("ƒ"); countyModels.add(sintmaarten);  countyMap.put("+599",sintmaarten);
        CountyModel slovakia = new CountyModel(); slovakia.setName("Slovakia");   slovakia.setAbb("SK");    slovakia.setCode("+421"); slovakia.setLogo(R.mipmap.flag_sk);slovakia.setCurrency("€"); countyModels.add(slovakia);  countyMap.put("+421",slovakia);
        CountyModel slovenia = new CountyModel(); slovenia.setName("Slovenia");   slovenia.setAbb("SI");    slovenia.setCode("+386"); slovenia.setLogo(R.mipmap.flag_si);slovenia.setCurrency("€"); countyModels.add(slovenia);  countyMap.put("+386",slovenia);
        CountyModel solomonIslands = new CountyModel(); solomonIslands.setName("Solomon Islands");   solomonIslands.setAbb("SB");    solomonIslands.setCode("+677"); solomonIslands.setLogo(R.mipmap.flag_sb);solomonIslands.setCurrency("$"); countyModels.add(solomonIslands);  countyMap.put("+677",solomonIslands);
        CountyModel somalia = new CountyModel(); somalia.setName("Somalia");   somalia.setAbb("SO");    somalia.setCode("+252"); somalia.setLogo(R.mipmap.flag_so);somalia.setCurrency("Sh"); countyModels.add(somalia);  countyMap.put("+252",somalia);
        CountyModel southAfrica = new CountyModel(); southAfrica.setName("South Africa");   southAfrica.setAbb("ZA");    southAfrica.setCode("+27"); southAfrica.setLogo(R.mipmap.flag_za);southAfrica.setCurrency("R"); countyModels.add(southAfrica);  countyMap.put("+27",southAfrica);
        CountyModel southossetia = new CountyModel(); southossetia.setName("South Ossetia");   southossetia.setAbb("OS");    southossetia.setCode("+995"); southossetia.setLogo(R.mipmap.flag_os);southossetia.setCurrency("₽"); countyModels.add(southossetia);  countyMap.put("+995",southossetia);
        CountyModel southsudan = new CountyModel(); southsudan.setName("South Sudan");   southsudan.setAbb("SS");    southsudan.setCode("+211"); southsudan.setLogo(R.mipmap.flag_ss);southsudan.setCurrency("€"); countyModels.add(southsudan);  countyMap.put("+211",southsudan);
        CountyModel spain = new CountyModel(); spain.setName("Spain");   spain.setAbb("ES");    spain.setCode("+34"); spain.setLogo(R.mipmap.flag_es);spain.setCurrency("€"); countyModels.add(spain);  countyMap.put("+34",spain);
        CountyModel sriLanka = new CountyModel(); sriLanka.setName("Sri Lanka");   sriLanka.setAbb("LK");    sriLanka.setCode("+94"); sriLanka.setLogo(R.mipmap.flag_lk);sriLanka.setCurrency("ரூ"); countyModels.add(sriLanka);  countyMap.put("+94",sriLanka);
        CountyModel sudan = new CountyModel(); sudan.setName("Sudan");   sudan.setAbb("SD");    sudan.setCode("+249"); sudan.setLogo(R.mipmap.flag_sd);sudan.setCurrency("ج.س."); countyModels.add(sudan);  countyMap.put("+249",sudan);
        CountyModel suriname = new CountyModel(); suriname.setName("Suriname");   suriname.setAbb("SR");    suriname.setCode("+597"); suriname.setLogo(R.mipmap.flag_sr);suriname.setCurrency("$"); countyModels.add(suriname);  countyMap.put("+597",suriname);
        CountyModel svalbardandJanMayenIslands = new CountyModel(); svalbardandJanMayenIslands.setName("Svalbard and Jan Mayen Islands");   svalbardandJanMayenIslands.setAbb("SJ");    svalbardandJanMayenIslands.setCode("+47"); svalbardandJanMayenIslands.setLogo(R.mipmap.flag_sj);svalbardandJanMayenIslands.setCurrency("kr"); countyModels.add(svalbardandJanMayenIslands);  countyMap.put("+47",svalbardandJanMayenIslands);
        CountyModel sweden = new CountyModel(); sweden.setName("Sweden");   sweden.setAbb("SE");    sweden.setCode("+46"); sweden.setLogo(R.mipmap.flag_se);sweden.setCurrency("kr"); countyModels.add(sweden);  countyMap.put("+46",sweden);
        CountyModel switzerland = new CountyModel(); switzerland.setName("Switzerland");   switzerland.setAbb("CH");    switzerland.setCode("+41"); switzerland.setLogo(R.mipmap.flag_ch);switzerland.setCurrency("Fr."); countyModels.add(switzerland);  countyMap.put("+41",switzerland);
        CountyModel syria = new CountyModel(); syria.setName("Syria");   syria.setAbb("SY");    syria.setCode("+963"); syria.setLogo(R.mipmap.flag_sy);syria.setCurrency("£"); countyModels.add(syria);  countyMap.put("+963",syria);
        CountyModel taiwan = new CountyModel(); taiwan.setName("Taiwan");   taiwan.setAbb("TW");    taiwan.setCode("+886"); taiwan.setLogo(R.mipmap.flag_tw);taiwan.setCurrency("$"); countyModels.add(taiwan);  countyMap.put("+886",taiwan);
        CountyModel tajikistan = new CountyModel(); tajikistan.setName("Tajikistan");   tajikistan.setAbb("TJ");    tajikistan.setCode("+992"); tajikistan.setLogo(R.mipmap.flag_tj);tajikistan.setCurrency("ЅМ"); countyModels.add(tajikistan);  countyMap.put("+992",tajikistan);
        CountyModel tanzania = new CountyModel(); tanzania.setName("Tanzania");   tanzania.setAbb("TZ");    tanzania.setCode("+255"); tanzania.setLogo(R.mipmap.flag_tz);tanzania.setCurrency("Sh"); countyModels.add(tanzania);  countyMap.put("+255",tanzania);
        CountyModel thailand = new CountyModel(); thailand.setName("Thailand");   thailand.setAbb("TH");    thailand.setCode("+66"); thailand.setLogo(R.mipmap.flag_th);thailand.setCurrency("฿"); countyModels.add(thailand);  countyMap.put("+66",thailand);
        CountyModel timorLeste = new CountyModel(); timorLeste.setName("Timor-Leste");   timorLeste.setAbb("TL");    timorLeste.setCode("+670"); timorLeste.setLogo(R.mipmap.flag_tl);timorLeste.setCurrency("$"); countyModels.add(timorLeste);  countyMap.put("+670",timorLeste);
        CountyModel togo = new CountyModel(); togo.setName("Togo");   togo.setAbb("TG");    togo.setCode("+228"); togo.setLogo(R.mipmap.flag_tg);togo.setCurrency("Fr"); countyModels.add(togo);  countyMap.put("+228",togo);
        CountyModel tokelau = new CountyModel(); tokelau.setName("Tokelau");   tokelau.setAbb("TK");    tokelau.setCode("+690"); tokelau.setLogo(R.mipmap.flag_tk);tokelau.setCurrency("$"); countyModels.add(tokelau);  countyMap.put("+690",tokelau);
        CountyModel tonga = new CountyModel(); tonga.setName("Tonga");   tonga.setAbb("TO");    tonga.setCode("+676"); tonga.setLogo(R.mipmap.flag_to);tonga.setCurrency("T$"); countyModels.add(tonga);  countyMap.put("+676",tonga);
        CountyModel trinidadandtobago = new CountyModel(); trinidadandtobago.setName("Trinidad and Tobago");   trinidadandtobago.setAbb("TT");    trinidadandtobago.setCode("+1868"); trinidadandtobago.setLogo(R.mipmap.flag_tt);trinidadandtobago.setCurrency("$"); countyModels.add(trinidadandtobago);  countyMap.put("+1868",trinidadandtobago);
        CountyModel tunisia = new CountyModel(); tunisia.setName("Tunisia");   tunisia.setAbb("TN");    tunisia.setCode("+216"); tunisia.setLogo(R.mipmap.flag_tn);tunisia.setCurrency("د.ت"); countyModels.add(tunisia);  countyMap.put("+216",tunisia);
        CountyModel turkey = new CountyModel(); turkey.setName("Turkey");   turkey.setAbb("TR");    turkey.setCode("+90"); turkey.setLogo(R.mipmap.flag_tr);turkey.setCurrency("₺"); countyModels.add(turkey);  countyMap.put("+90",turkey);
        CountyModel turkmenistan = new CountyModel(); turkmenistan.setName("Turkmenistan");   turkmenistan.setAbb("TM");    turkmenistan.setCode("+993"); turkmenistan.setLogo(R.mipmap.flag_tm);turkmenistan.setCurrency("m"); countyModels.add(turkmenistan);  countyMap.put("+993",turkmenistan);
        CountyModel turksandCaicosIslands = new CountyModel(); turksandCaicosIslands.setName("Turks and Caicos Islands");   turksandCaicosIslands.setAbb("TC");    turksandCaicosIslands.setCode("+1649"); turksandCaicosIslands.setLogo(R.mipmap.flag_tc);turksandCaicosIslands.setCurrency("$"); countyModels.add(turksandCaicosIslands);  countyMap.put("+1649",turksandCaicosIslands);
        CountyModel tuvalu = new CountyModel(); tuvalu.setName("Tuvalu");   tuvalu.setAbb("TV");    tuvalu.setCode("+688"); tuvalu.setLogo(R.mipmap.flag_tv);tuvalu.setCurrency("$"); countyModels.add(tuvalu);  countyMap.put("+688",tuvalu);
        CountyModel uganda = new CountyModel(); uganda.setName("Uganda");   uganda.setAbb("UG");    uganda.setCode("+256"); uganda.setLogo(R.mipmap.flag_ug);uganda.setCurrency("Sh"); countyModels.add(uganda);  countyMap.put("+256",uganda);
        CountyModel ukraine = new CountyModel(); ukraine.setName("Ukraine");   ukraine.setAbb("UA");    ukraine.setCode("+380"); ukraine.setLogo(R.mipmap.flag_ua);ukraine.setCurrency("₴"); countyModels.add(ukraine);  countyMap.put("+380",ukraine);
        CountyModel unitedArabEmirates = new CountyModel(); unitedArabEmirates.setName("United Arab Emirates");   unitedArabEmirates.setAbb("AE");    unitedArabEmirates.setCode("+971"); unitedArabEmirates.setLogo(R.mipmap.flag_ae);unitedArabEmirates.setCurrency("د.إ"); countyModels.add(unitedArabEmirates);  countyMap.put("+971",unitedArabEmirates);
        CountyModel unitedKingdom = new CountyModel(); unitedKingdom.setName("United Kingdom");   unitedKingdom.setAbb("GB");    unitedKingdom.setCode("+44"); unitedKingdom.setLogo(R.mipmap.flag_gb);unitedKingdom.setCurrency("£"); countyModels.add(unitedKingdom);  countyMap.put("+44",unitedKingdom);
        CountyModel unitedstate = new CountyModel(); unitedstate.setName("United State");   unitedstate.setAbb("US");    unitedstate.setCode("+1"); unitedstate.setLogo(R.mipmap.flag_us);unitedstate.setCurrency("$"); countyModels.add(unitedstate);  countyMap.put("+1",unitedstate);
        CountyModel uruguay = new CountyModel(); uruguay.setName("Uruguay");   uruguay.setAbb("UY");    uruguay.setCode("+598"); uruguay.setLogo(R.mipmap.flag_uy);uruguay.setCurrency("$"); countyModels.add(uruguay);  countyMap.put("+598",uruguay);
        CountyModel uzbekistan = new CountyModel(); uzbekistan.setName("Uzbekistan");   uzbekistan.setAbb("UZ");    uzbekistan.setCode("+998"); uzbekistan.setLogo(R.mipmap.flag_uz);uzbekistan.setCurrency("сўм"); countyModels.add(uzbekistan);  countyMap.put("+998",uzbekistan);
        CountyModel vanuatu = new CountyModel(); vanuatu.setName("Vanuatu");   vanuatu.setAbb("VU");    vanuatu.setCode("+678"); vanuatu.setLogo(R.mipmap.flag_vu);vanuatu.setCurrency("Vt"); countyModels.add(vanuatu);  countyMap.put("+678",vanuatu);
        CountyModel venezuela = new CountyModel(); venezuela.setName("Venezuela");   venezuela.setAbb("VE");    venezuela.setCode("+58"); venezuela.setLogo(R.mipmap.flag_ve);venezuela.setCurrency("Bs."); countyModels.add(venezuela);  countyMap.put("+58",venezuela);
        CountyModel vietnam = new CountyModel(); vietnam.setName("Vietnam");   vietnam.setAbb("VN");    vietnam.setCode("+84"); vietnam.setLogo(R.mipmap.flag_vn);vietnam.setCurrency("₫"); countyModels.add(vietnam);  countyMap.put("+84",vietnam);
        CountyModel virginIslandsBritish = new CountyModel(); virginIslandsBritish.setName("Virgin Islands (British)");   virginIslandsBritish.setAbb("VG");    virginIslandsBritish.setCode("+1284"); virginIslandsBritish.setLogo(R.mipmap.flag_vg);virginIslandsBritish.setCurrency("$"); countyModels.add(virginIslandsBritish);  countyMap.put("+1284",virginIslandsBritish);
        CountyModel virginIslandsUSA = new CountyModel(); virginIslandsUSA.setName("Virgin Islands (USA)");   virginIslandsUSA.setAbb("VI");    virginIslandsUSA.setCode("+1340"); virginIslandsUSA.setLogo(R.mipmap.flag_vi);virginIslandsUSA.setCurrency("$"); countyModels.add(virginIslandsUSA);  countyMap.put("+1340",virginIslandsUSA);
        CountyModel wallisandFutunaIslands = new CountyModel(); wallisandFutunaIslands.setName("Wallis and Futuna Islands");   wallisandFutunaIslands.setAbb("WF");    wallisandFutunaIslands.setCode("+681"); wallisandFutunaIslands.setLogo(R.mipmap.flag_wf);wallisandFutunaIslands.setCurrency("₣"); countyModels.add(wallisandFutunaIslands);  countyMap.put("+681",wallisandFutunaIslands);
        CountyModel yemen = new CountyModel(); yemen.setName("Yemen");   yemen.setAbb("YE");    yemen.setCode("+967"); yemen.setLogo(R.mipmap.flag_ye);yemen.setCurrency("﷼"); countyModels.add(yemen);  countyMap.put("+967",yemen);
        CountyModel zambia = new CountyModel(); zambia.setName("Zambia");   zambia.setAbb("ZM");    zambia.setCode("+260"); zambia.setLogo(R.mipmap.flag_zm);zambia.setCurrency("ZK"); countyModels.add(zambia);  countyMap.put("+260",zambia);
        CountyModel zimbabwe = new CountyModel(); zimbabwe.setName("Zimbabwe");   zimbabwe.setAbb("ZW");    zimbabwe.setCode("+263"); zimbabwe.setLogo(R.mipmap.flag_zw);zimbabwe.setCurrency("$"); countyModels.add(zimbabwe);  countyMap.put("+263",zimbabwe);


        //  Collections.reverse(countyModels);
        noteListAdapter = new CountryListAdapter(countyModels, activity);
        recyclerView.setAdapter(noteListAdapter);
    //    shimmer_view_container.stopShimmer();
        //
     //   shimmer_view_container.setVisibility(View.GONE);


        //final List<Emp> notesSavedInTheCloud = Emp.getSampleNotes();


        recyclerView.addOnItemTouchListener(
                new RecyclerItemClickListener(getApplicationContext(), new RecyclerItemClickListener.OnItemClickListener() {
                    @Override
                    public void onItemClick(View view, int position) {
                        TextView text = (TextView)view.findViewById(R.id.country_code);
                        String tag = text.getText().toString();
                        CountyModel countyModel = countyMap.get(tag);
                        System.out.println();
                        //Toast.makeText(getApplicationContext(), "ServiceProduct Clicked" + position, Toast.LENGTH_LONG).show();
                        Intent data = new Intent();
                        data.putExtra("flag", countyModel.getLogo());
                        data.putExtra("code", countyModel.getCode());
                        data.putExtra("name", countyModel.getName());
                        data.putExtra("currency", countyModel.getCurrency());
                        setResult(RESULT_OK, data);
                        finish();
                    }
                })
        );



    }




    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.home, menu);
        MenuItem item = menu.findItem(R.id.home);
        item.setTitle("HOME");
       return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {


        switch (item.getItemId()) {
            case R.id.home:
                //Intent intent = new Intent(this, IndexActivity.class);
                //startActivity(intent);
                //finish();
                return (true);

            case R.id.help:
            //intent = new Intent(getApplicationContext(), WebViewActivity.class);
            //intent.putExtra("url", "https://yosofttech.com/yocinemate_help.html");
            //startActivity(intent);
            return (true);
        }
        return super.onOptionsItemSelected(item);
    }

  /*  private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            Intent intent=null;
            //Fragment fragment;
            switch (item.getItemId()) {
                case R.id.one:

                    intent = new Intent(getApplicationContext(), ListMyProjectsFragmentActivity.class);
                    startActivity(intent);

                    return true;
                case R.id.two:
                    intent = new Intent(getApplicationContext(), FestivalPollFragmentActivity.class);
                    intent.putExtra("actionTab","PL");
                    startActivity(intent);
                    return true;
                case R.id.three:
                    //intent = new Intent(getApplicationContext(), MyProductListActivity.class);
                    intent = new Intent(getApplicationContext(), MainOrganizerAccountFragmentActivity.class);
                    intent.putExtra("actionTab","MF");
                    startActivity(intent);
                    return true;
            }
            return false;
        }
    };*/



}
