package com.example.roomdatabase.UI

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.Toast
//import android.widget.Toolbar
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.roomdatabase.Adapters.NoteAdapter
import com.example.roomdatabase.R
import com.example.roomdatabase.ViewModel.NoteViewModel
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
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(), View.OnClickListener {

    @Suppress("UNCHECKED_CAST")
    private val factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return NoteViewModel(application) as T
            //dao
        }
    }



    private val noteViewModel: NoteViewModel by viewModels { factory }
    private lateinit var recyclerView: RecyclerView
    private lateinit var notesAdapter: NoteAdapter
    private lateinit var addButton: FloatingActionButton

    private lateinit var toolbar : Toolbar

    private var isAddNote = true

    val getResult =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            if (it.resultCode == REQUEST_CODE) {
                val title = it.data?.getStringExtra(EXTRA_TITLE)
                val description = it.data?.getStringExtra(EXTRA_DESCRIPTION)
                val priority = it.data?.getIntExtra(EXTRA_PRIORITY, 1)
                val id = it.data?.getIntExtra(EXTRA_ID,0)


                if (title != null && description != null) {
                    val note = Note(title, description, priority!!)
                    if(isAddNote){

                        noteViewModel.addNote(note)
                    }else{
                        note.id = id!!
                        noteViewModel.updateNote(note)
                    }

                } else {
                    Toast.makeText(this, "Failed to get note data", Toast.LENGTH_SHORT).show()
                }

            }
        }

    //-------------------------------------------------------------------------


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.notes_recyclerView)
        addButton = findViewById(R.id.addButton)
        toolbar = findViewById(R.id.main_toolbar)

        //-------------------------------------------------------------------------
        addButton.setOnClickListener(this)
        //-------------------------------------------------------------------------

        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(false)

        window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        or View.SYSTEM_UI_FLAG_FULLSCREEN
                )


        notesAdapter = NoteAdapter(object : NoteAdapter.OnItemClickListener {
            override fun deleteItem(note: Note) {
                noteViewModel.deleteNote(note)
            }

            override fun updateItem(note: Note) {
                updateNote()
            }
        })
        recyclerView.adapter = notesAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)


        noteViewModel.allNotes.observe(this) {
            notesAdapter.setNotes(it)
        }

        //-------------------------------------------------------------------------

        ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(
            0, ItemTouchHelper.LEFT or
                    ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                return false
            }

            override fun onSwiped(
                viewHolder: RecyclerView.ViewHolder,
                direction: Int
            ) {
                noteViewModel.deleteNote(notesAdapter.getCurrentNote(viewHolder.adapterPosition))
            }

        }).attachToRecyclerView(recyclerView)


    }

    //-------------------------------------------------------------------------
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when(item.itemId){
            R.id.delete_all_note_menu -> {
                noteViewModel.deleteAllNotes()
            }
        }

        return super.onContextItemSelected(item)
    }


    //-------------------------------------------------------------------------


    fun addNewNote() {
        isAddNote = true
        val intent = Intent(this@MainActivity, AddEditActivity::class.java)
        getResult.launch(intent)

    }

    fun updateNote() {
        isAddNote = false
        val intent = Intent(this@MainActivity, AddEditActivity::class.java)
        val currentNote = notesAdapter.getCurrentNote()

        intent.putExtra(CURRENT_TITLE, currentNote.title)
        intent.putExtra(CURRENT_DESCRIPTION, currentNote.description)
        intent.putExtra(CURRENT_PRIORITY, currentNote.priority)
        intent.putExtra(CURRENT_ID,currentNote.id)
        intent.putExtra(IS_UPDATED, true)
        getResult.launch(intent)
    }

    //-------------------------------------------------------------------------
    override fun onClick(v: View?) {
        when (v) {
            addButton -> {
                addNewNote()
            }
        }
    }


}