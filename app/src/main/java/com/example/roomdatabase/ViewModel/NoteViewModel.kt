package com.example.roomdatabase.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.roomdatabase.Data.NoteDatabase
import com.example.roomdatabase.Repository.NoteRepository
import com.example.roomdatabase.model.Note
import kotlinx.coroutines.launch

// dao
class NoteViewModel(application: Application) : AndroidViewModel(application) {

    val allNotes : LiveData<MutableList<Note>>
    val repository : NoteRepository

    init {
        val noteDatabase = NoteDatabase.getInstance(this.getApplication<Application>())
        val noteDao = noteDatabase.getNotesDao()

        repository = NoteRepository(noteDao)
        allNotes = repository.allNotes
    }



    fun deleteNote(note : Note) = viewModelScope.launch {
        repository.delete(note)
    }

    fun updateNote(note : Note) = viewModelScope.launch {
        repository.update(note)
    }

    fun addNote(note : Note) = viewModelScope.launch {
        repository.insert(note)
    }

    fun deleteAllNotes() = viewModelScope.launch {
        repository.deleteAllNotes()
    }



}