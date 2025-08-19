import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class NoteViewModel(private val dao: NoteDao) : ViewModel() {

    val notes: Flow<List<Note>> = dao.getAllNotes()

    fun addNote(note: Note) {
        viewModelScope.launch {
            dao.insert(note)
        }
    }
}