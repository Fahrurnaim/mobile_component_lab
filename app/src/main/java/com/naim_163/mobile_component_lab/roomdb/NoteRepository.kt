package com.naim_163.mobile_components_lab.roomdb

class NoteRepository(private val dao: NoteDao) {
    val notes = dao.getAll()
    suspend fun add(text: String) = dao.insert(Note(text = text))
}
