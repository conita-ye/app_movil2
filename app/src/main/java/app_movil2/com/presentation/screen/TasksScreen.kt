package app_movil2.com.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import app_movil2.com.data.model.Priority
import app_movil2.com.data.model.Task
import app_movil2.com.presentation.viewmodel.TaskViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksScreen(
    taskViewModel: TaskViewModel = hiltViewModel()
) {
    val tasks by taskViewModel.tasks.collectAsState()
    val pendingTasks by taskViewModel.pendingTasks.collectAsState()
    val completedTasks by taskViewModel.completedTasks.collectAsState()
    val isLoading by taskViewModel.isLoading.collectAsState()
    
    var showAddDialog by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf(0) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tareas") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar tarea")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            TabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Todas") }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Pendientes") }
                )
                Tab(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    text = { Text("Completadas") }
                )
            }
            
            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            } else {
                val currentTasks = when (selectedTab) {
                    0 -> tasks
                    1 -> pendingTasks
                    2 -> completedTasks
                    else -> tasks
                }
                
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(currentTasks) { task ->
                        TaskItem(
                            task = task,
                            onToggleComplete = { taskViewModel.toggleTaskCompletion(task) },
                            onDelete = { taskViewModel.deleteTask(task) }
                        )
                    }
                }
            }
        }
    }
    
    if (showAddDialog) {
        TaskFormDialog(
            onDismiss = { showAddDialog = false },
            onSave = { title, description, priority, dueDate ->
                taskViewModel.addTask(title, description, priority, dueDate)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun TaskItem(
    task: Task,
    onToggleComplete: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = { onToggleComplete() }
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (task.isCompleted) Color.Gray else Color.Unspecified
                )
                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (task.isCompleted) Color.Gray else Color.Unspecified
                )
                
                Row(
                    modifier = Modifier.padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AssistChip(
                        onClick = { },
                        label = { Text(task.priority.name) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = when (task.priority) {
                                Priority.HIGH -> Color.Red.copy(alpha = 0.2f)
                                Priority.MEDIUM -> Color.Orange.copy(alpha = 0.2f)
                                Priority.LOW -> Color.Green.copy(alpha = 0.2f)
                            }
                        )
                    )
                    
                    if (task.dueDate != null) {
                        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                        AssistChip(
                            onClick = { },
                            label = { Text("Vence: ${dateFormat.format(Date(task.dueDate))}") }
                        )
                    }
                }
            }
            
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar")
            }
        }
    }
}

@Composable
fun TaskFormDialog(
    onDismiss: () -> Unit,
    onSave: (String, String, Priority, Long?) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf(Priority.MEDIUM) }
    var showDatePicker by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf<Long?>(null) }
    
    var titleError by remember { mutableStateOf("") }
    var descriptionError by remember { mutableStateOf("") }
    
    fun validateForm(): Boolean {
        titleError = ""
        descriptionError = ""
        
        var isValid = true
        
        if (title.isBlank()) {
            titleError = "El título es requerido"
            isValid = false
        }
        
        if (description.isBlank()) {
            descriptionError = "La descripción es requerida"
            isValid = false
        }
        
        return isValid
    }
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Nueva Tarea") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { 
                        title = it
                        titleError = ""
                    },
                    label = { Text("Título") },
                    isError = titleError.isNotEmpty(),
                    supportingText = if (titleError.isNotEmpty()) {
                        { Text(titleError) }
                    } else null,
                    modifier = Modifier.fillMaxWidth()
                )
                
                OutlinedTextField(
                    value = description,
                    onValueChange = { 
                        description = it
                        descriptionError = ""
                    },
                    label = { Text("Descripción") },
                    isError = descriptionError.isNotEmpty(),
                    supportingText = if (descriptionError.isNotEmpty()) {
                        { Text(descriptionError) }
                    } else null,
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = priority == Priority.LOW,
                        onClick = { priority = Priority.LOW },
                        label = { Text("Baja") }
                    )
                    FilterChip(
                        selected = priority == Priority.MEDIUM,
                        onClick = { priority = Priority.MEDIUM },
                        label = { Text("Media") }
                    )
                    FilterChip(
                        selected = priority == Priority.HIGH,
                        onClick = { priority = Priority.HIGH },
                        label = { Text("Alta") }
                    )
                }
                
                if (selectedDate != null) {
                    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    AssistChip(
                        onClick = { showDatePicker = true },
                        label = { Text("Fecha: ${dateFormat.format(Date(selectedDate!!))}") }
                    )
                } else {
                    AssistChip(
                        onClick = { showDatePicker = true },
                        label = { Text("Seleccionar fecha") }
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (validateForm()) {
                        onSave(title, description, priority, selectedDate)
                    }
                }
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
