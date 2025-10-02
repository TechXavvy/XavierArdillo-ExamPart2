package ph.edu.auf.japhetong.exampart2.dialog

import androidx.appcompat.app.AlertDialog
import android.app.Dialog
import androidx.fragment.app.DialogFragment
import android.os.Bundle

import ph.edu.auf.japhetong.exampart2.databinding.DialogAddNoteBinding
import ph.edu.auf.japhetong.exampart2.models.NoteModel

class AddNoteDialog : DialogFragment() {

    private lateinit var binding: DialogAddNoteBinding

    var onNoteAdded: ((NoteModel) -> Unit)? = null

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        binding = DialogAddNoteBinding.inflate(layoutInflater)

        return AlertDialog.Builder(requireContext())
            .setTitle("Add Note")
            .setView(binding.root)
            .setPositiveButton("Add") { _, _ ->
                val title = binding.etTitle.text.toString()
                val content = binding.etContent.text.toString()
                if (title.isNotEmpty() && content.isNotEmpty()) {
                    onNoteAdded?.invoke(NoteModel(title, content))
                }
            }
            .setNegativeButton("Cancel", null)
            .create()
    }
}