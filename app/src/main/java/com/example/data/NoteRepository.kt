package com.example.data

import kotlinx.coroutines.flow.Flow
import java.util.UUID

class NoteRepository(
    private val noteDao: NoteDao
) {
    val allNotes: Flow<List<Note>> = noteDao.getAllNotes()

    suspend fun getNoteById(id: String): Note? {
        return noteDao.getNoteById(id)
    }

    suspend fun saveNote(
        id: String?,
        title: String,
        content: String,
        category: String
    ): Note {
        val finalId = id ?: UUID.randomUUID().toString()
        val timestamp = System.currentTimeMillis()
        val note = Note(
            id = finalId,
            title = title,
            content = content,
            updatedAt = timestamp,
            category = category
        )
        noteDao.insertNote(note)
        return note
    }

    suspend fun deleteNote(id: String) {
        noteDao.deleteNoteById(id)
    }

    suspend fun clearAll() {
        noteDao.clearAll()
    }
}
