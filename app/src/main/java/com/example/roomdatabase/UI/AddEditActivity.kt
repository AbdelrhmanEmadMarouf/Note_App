package com.example.roomdatabase.UI

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.EditText
import android.widget.NumberPicker
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.roomdatabase.R
import com.example.roomdatabase.model.Note
import com.example.roomdatabase.utils.CURRENT_DESCRIPTION
import com.example.roomdatabase.utils.CURRENT_ID
import com.example.roomdatabase.utils.CURRENT_PRIORITY
import com.example.roomdatabase.utils.CURRENT_TITLE
import com.example.roomdatabase.utils.EXTRA_DESCRIPTION
import com.example.roomdatabase.utils.EXTRA_ID
import com.example.roomdatabase.utils.EXTRA_PRIORITY
import com.example.roomdatabase.utils.EXTRA_TITLE
import com.example.roomdatabase.utils.IS_UPDATED
import com.example.roomdatabase.utils.REQUEST_CODE
import com.google.android.material.appbar.MaterialToolbar

class AddEditActivity : AppCompatActivity() {

    private lateinit var editTextTitle: TextView
    private lateinit var editTextDescription: TextView
    private lateinit var numberPicker: NumberPicker

    private lateinit var toolbar: Toolbar

    var isUpdated = false

    var Updated_id_for_previous_note = 0


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_edit)

        editTextTitle = findViewById(R.id.edit_text_title)
        editTextDescription = findViewById(R.id.edit_text_description)
        numberPicker = findViewById(R.id.number_picker_priority)

        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        numberPicker.maxValue = 10
        numberPicker.minValue = 0


        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        title = "Add Note"


         isUpdated = intent.getBooleanExtra(IS_UPDATED,false)

        if(isUpdated){
            val previousTitle : String = intent.getStringExtra(CURRENT_TITLE).toString()
            val previousDescreption = intent.getStringExtra(CURRENT_DESCRIPTION).toString()
            val previousPriority = intent.getIntExtra(CURRENT_PRIORITY,0)
            Updated_id_for_previous_note = intent.getIntExtra(CURRENT_ID,0)

            editTextTitle.text = previousTitle
            editTextDescription.text = previousDescreption
            numberPicker.value = previousPriority

        }


    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {

        menuInflater.inflate(R.menu.save_menu, menu)



        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when (item.itemId) {
            R.id.save_menu_item -> {
                saveNote()
                true
            }
            android.R.id.home->{
                onBackPressedDispatcher.onBackPressed()
                true

            }

        }

        return super.onOptionsItemSelected(item)
    }

    private fun saveNote() {
        val title = editTextTitle.text.toString()
        val description = editTextDescription.text.toString()
        val priority: Int = numberPicker.value
        val noteId : Int = Updated_id_for_previous_note

        if (title.trim().isEmpty() || description.trim().isEmpty()) {
            Toast.makeText(this, "please , Fill the hole data", Toast.LENGTH_SHORT).show()
        } else {
            val result = Intent().apply {
                this.putExtra(EXTRA_TITLE, title)
                this.putExtra(EXTRA_DESCRIPTION, description)
                this.putExtra(EXTRA_PRIORITY, priority)
                this.putExtra(EXTRA_ID,noteId)
            }

            setResult(REQUEST_CODE, result)
            finish()
        }


    }




}