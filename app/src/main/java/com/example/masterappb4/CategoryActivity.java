package com.example.masterappb4;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;

public class CategoryActivity extends AppCompatActivity {
    RecyclerView recycler;

    int[] categoryIdArray = {1,2,3};
    String[] categoryNameArray = {"Electronics", "Clothes", "Books"};
    int[] categoryImageArray = {R.drawable.electronics, R.drawable.clothes, R.drawable.books};



    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);
        recycler = findViewById(R.id.category_recycler);

        recycler.setLayoutManager(new LinearLayoutManager(CategoryActivity.this));
//        recycler.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));
//        recycler.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.HORIZONTAL));

        CategoryAdapter adapter = new CategoryAdapter(CategoryActivity.this, categoryIdArray, categoryNameArray, categoryImageArray);
        recycler.setAdapter(adapter);

    }
}

//1. view/layout set krna
//2. adapter me data pass krna

