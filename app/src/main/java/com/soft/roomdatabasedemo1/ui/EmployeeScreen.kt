package com.soft.roomdatabasedemo1.ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.soft.roomdatabasedemo1.R
import com.soft.roomdatabasedemo1.model.Employee
import com.soft.roomdatabasedemo1.viewmodel.EmployeeViewModel

// STEP 6: SCREEN = shows the list and calls add / update / delete on the ViewModel.
@Composable
fun EmployeeScreen(viewModel: EmployeeViewModel = viewModel()) {
    val employees by viewModel.employees.collectAsStateWithLifecycle()
    var showAddDialog by rememberSaveable { mutableStateOf(false) }
    var employeeToEdit by remember { mutableStateOf<Employee?>(null) }
    var employeeToDelete by remember { mutableStateOf<Employee?>(null) }

    Scaffold(
        topBar = { Header(count = employees.size) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.tertiary,
                contentColor = MaterialTheme.colorScheme.onTertiary,
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = stringResource(R.string.add_employee),
                )
            }
        },
    ) { innerPadding ->
        EmployeeList(
            employees = employees,
            onEdit = { employeeToEdit = it },
            onDelete = { employeeToDelete = it },
            modifier = Modifier.padding(innerPadding),
        )
    }

    if (showAddDialog) {
        EmployeeDialog(
            title = stringResource(R.string.add_employee),
            confirmText = stringResource(R.string.add),
            onSave = { name, department, salary ->
                viewModel.add(name, department, salary)
                showAddDialog = false
            },
            onDismiss = { showAddDialog = false },
        )
    }

    employeeToEdit?.let { employee ->
        EmployeeDialog(
            title = stringResource(R.string.edit_employee),
            confirmText = stringResource(R.string.save),
            employee = employee,
            onSave = { name, department, salary ->
                // copy() keeps the same id, so Room updates this row.
                viewModel.update(
                    employee.copy(name = name, department = department, salary = salary)
                )
                employeeToEdit = null
            },
            onDismiss = { employeeToEdit = null },
        )
    }

    employeeToDelete?.let { employee ->
        DeleteEmployeeDialog(
            employee = employee,
            onDelete = {
                viewModel.delete(employee)
                employeeToDelete = null
            },
            onDismiss = { employeeToDelete = null },
        )
    }
}

@Composable
private fun Header(count: Int) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(HeaderColor)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 16.dp),
    ) {
        Text(
            text = stringResource(R.string.title),
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
        )
        Text(
            text = stringResource(R.string.subtitle, count),
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.85f),
        )
    }
}

@Composable
private fun EmployeeList(
    employees: List<Employee>,
    onEdit: (Employee) -> Unit,
    onDelete: (Employee) -> Unit,
    modifier: Modifier = Modifier,
) {
    val listState = rememberLazyListState()

    // A new employee is added at the top, so scroll up to show it.
    LaunchedEffect(employees.firstOrNull()?.id) {
        listState.animateScrollToItem(0)
    }

    LazyColumn(
        state = listState,
        modifier = modifier.fillMaxSize(),
        // The bottom space keeps the last row clear of the add button.
        contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 88.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        items(employees, key = { it.id }) { employee ->
            EmployeeCard(
                employee = employee,
                onEdit = { onEdit(employee) },
                onDelete = { onDelete(employee) },
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun EmployeeCard(employee: Employee, onEdit: () -> Unit, onDelete: () -> Unit) {
    val color = departmentColor(employee.department)
    val isDark = isSystemInDarkTheme()
    // A light wash of the department color for the card, and a readable shade of it for text.
    val cardColor = lerp(MaterialTheme.colorScheme.surface, color, if (isDark) 0.30f else 0.12f)
    val accentColor = readable(color)

    Card(colors = CardDefaults.cardColors(containerColor = cardColor)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .combinedClickable(
                    onClick = {},
                    onLongClickLabel = stringResource(R.string.delete),
                    onLongClick = onDelete,
                )
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(color, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = initials(employee.name),
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                )
            }
            Column(Modifier.weight(1f)) {
                Text(
                    text = "${employee.id}. ${employee.name}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = employee.department,
                    style = MaterialTheme.typography.bodyMedium,
                    color = accentColor,
                )
                Text(
                    text = "₹${employee.salary}",
                    style = MaterialTheme.typography.titleMedium,
                    color = accentColor,
                )
            }
            CardButton(
                icon = R.drawable.ic_edit,
                description = stringResource(R.string.edit_name, employee.name),
                color = EditColor,
                onClick = onEdit,
            )
            CardButton(
                icon = R.drawable.ic_delete,
                description = stringResource(R.string.delete_name, employee.name),
                color = DeleteColor,
                onClick = onDelete,
            )
        }
    }
}

@Composable
private fun CardButton(
    @DrawableRes icon: Int,
    description: String,
    color: Color,
    onClick: () -> Unit,
) {
    val iconColor = readable(color)
    FilledIconButton(
        onClick = onClick,
        colors = IconButtonDefaults.filledIconButtonColors(
            containerColor = iconColor.copy(alpha = 0.15f),
            contentColor = iconColor,
        ),
    ) {
        Icon(painter = painterResource(icon), contentDescription = description)
    }
}

/** Dark shades are hard to read on a dark background, so lighten them in dark mode. */
@Composable
private fun readable(color: Color): Color =
    if (isSystemInDarkTheme()) lerp(color, Color.White, 0.65f) else color

/** "Asha Rao" becomes "AR". */
private fun initials(name: String): String =
    name.split(" ").filter { it.isNotEmpty() }.take(2).joinToString("") { it.take(1).uppercase() }

/** Used for both add and edit. Pass the [employee] to edit, or null to start empty. */
@Composable
private fun EmployeeDialog(
    title: String,
    confirmText: String,
    onSave: (name: String, department: String, salary: Int) -> Unit,
    onDismiss: () -> Unit,
    employee: Employee? = null,
) {
    var name by rememberSaveable { mutableStateOf(employee?.name ?: "") }
    var department by rememberSaveable { mutableStateOf(employee?.department ?: "") }
    var salary by rememberSaveable { mutableStateOf(employee?.salary?.toString() ?: "") }

    ColorfulDialog(
        title = title,
        headerColor = HeaderColor,
        confirmText = confirmText,
        confirmColor = MaterialTheme.colorScheme.tertiary,
        confirmTextColor = MaterialTheme.colorScheme.onTertiary,
        confirmEnabled = name.isNotBlank() && department.isNotBlank() && salary.isNotEmpty(),
        onConfirm = { onSave(name.trim(), department.trim(), salary.toInt()) },
        onDismiss = onDismiss,
    ) {
        ColorfulField(
            value = name,
            onValueChange = { name = it },
            label = stringResource(R.string.name),
            color = NameColor,
        )
        ColorfulField(
            value = department,
            onValueChange = { department = it },
            label = stringResource(R.string.department),
            color = DepartmentColor,
        )
        ColorfulField(
            value = salary,
            // Digits only, and at most 9 of them so the number fits in an Int.
            onValueChange = { text -> salary = text.filter { it in '0'..'9' }.take(9) },
            label = stringResource(R.string.salary),
            color = SalaryColor,
            keyboardType = KeyboardType.Number,
        )
    }
}

@Composable
private fun DeleteEmployeeDialog(
    employee: Employee,
    onDelete: () -> Unit,
    onDismiss: () -> Unit,
) {
    ColorfulDialog(
        title = stringResource(R.string.delete_employee),
        headerColor = DeleteColor,
        confirmText = stringResource(R.string.delete),
        confirmColor = DeleteColor,
        confirmTextColor = Color.White,
        onConfirm = onDelete,
        onDismiss = onDismiss,
    ) {
        Text(text = employee.name, style = MaterialTheme.typography.titleLarge)
        Text(
            text = employee.department,
            style = MaterialTheme.typography.bodyLarge,
            color = readable(departmentColor(employee.department)),
        )
    }
}

/** A dialog with a colored header and a solid colored confirm button. */
@Composable
private fun ColorfulDialog(
    title: String,
    headerColor: Color,
    confirmText: String,
    confirmColor: Color,
    confirmTextColor: Color,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    confirmEnabled: Boolean = true,
    content: @Composable ColumnScope.() -> Unit,
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(shape = RoundedCornerShape(24.dp)) {
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(headerColor)
                        .padding(horizontal = 24.dp, vertical = 20.dp),
                )
                Column(
                    modifier = Modifier
                        // Only this part scrolls, so the buttons stay visible above the keyboard.
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState())
                        .padding(start = 24.dp, top = 20.dp, end = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    content = content,
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) }
                    Button(
                        onClick = onConfirm,
                        enabled = confirmEnabled,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = confirmColor,
                            contentColor = confirmTextColor,
                        ),
                    ) {
                        Text(confirmText)
                    }
                }
            }
        }
    }
}

@Composable
private fun ColorfulField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    color: Color,
    keyboardType: KeyboardType = KeyboardType.Text,
) {
    val fieldColor = readable(color)
    val background = fieldColor.copy(alpha = 0.10f)
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = fieldColor,
            unfocusedBorderColor = fieldColor.copy(alpha = 0.5f),
            focusedLabelColor = fieldColor,
            unfocusedLabelColor = fieldColor,
            cursorColor = fieldColor,
            focusedContainerColor = background,
            unfocusedContainerColor = background,
        ),
        modifier = Modifier.fillMaxWidth(),
    )
}
