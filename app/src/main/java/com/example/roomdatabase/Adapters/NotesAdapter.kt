package com.example.roomdatabase.Adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.roomdatabase.R
import com.example.roomdatabase.UI.MainActivity
import com.example.roomdatabase.ViewModel.NoteViewModel
import com.example.roomdatabase.model.Note
import com.google.android.material.imageview.ShapeableImageView


class NoteAdapter(private val listener : OnItemClickListener ) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>(){

    private var notesList : MutableList<Note> = mutableListOf()

    private var defaultPosition  = 0



    interface OnItemClickListener{

        fun deleteItem(note : Note)
        fun updateItem(note : Note)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteViewHolder {
        return NoteViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.note_item, parent, false))
    }

    override fun onBindViewHolder(
        holder: NoteViewHolder,
        position: Int
    ) {

        val note = notesList[position]
        holder.textViewTitle.text = note.title
        holder.textViewDescription.text = note.description
        holder.textViewPriority.text = note.priority.toString()

        holder.delete_item_button.setOnClickListener {
            defaultPosition = position
            listener.deleteItem(notesList[position])
        }

        holder.update_item_button.setOnClickListener{
            defaultPosition = position
            listener.updateItem(notesList[position])
        }

    }

    override fun getItemCount(): Int {
        return notesList.size
    }

    fun setNotes(notes : MutableList<Note>){
        notesList = notes
        notifyDataSetChanged()
    }

    fun getCurrentNote(position : Int = defaultPosition) = notesList[position]




    inner class NoteViewHolder(view: View) : RecyclerView.ViewHolder(view) {
         val textViewTitle: TextView = view.findViewById(R.id.text_view_title)
         val textViewDescription: TextView = view.findViewById(R.id.text_view_description)
         val textViewPriority: TextView = view.findViewById(R.id.text_view_priority)

         val delete_item_button : ShapeableImageView = view.findViewById(R.id.delete_item_icon)
         val update_item_button : ShapeableImageView = view.findViewById(R.id.update_item_icon)
    }

}