package com.example.roomdatabase.Repository

import androidx.lifecycle.LiveData
import com.example.roomdatabase.Data.NoteDao
import com.example.roomdatabase.model.Note

class NoteRepository(private val notesDao: NoteDao) {

    val allNotes : LiveData<MutableList<Note>> = notesDao.getAllNotes()

    suspend fun insert(note : Note) {
        notesDao.insert(note)
    }

    suspend fun delete(note : Note){
        notesDao.delete(note)
    }

    suspend fun update(note : Note){
        notesDao.update(note)
    }


    suspend fun deleteAllNotes(){
        notesDao.deleteAllNotes()
    }

}
