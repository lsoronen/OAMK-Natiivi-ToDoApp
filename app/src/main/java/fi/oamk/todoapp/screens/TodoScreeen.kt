package fi.oamk.todoapp.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import fi.oamk.todoapp.components.TodoList
import fi.oamk.todoapp.viewmodel.TodoViewModel

@Composable
fun TodoScreen(modifier: Modifier = Modifier, todoViewModel: TodoViewModel = viewModel()) {
    TodoList(modifier, todos = todoViewModel.todos)
}
