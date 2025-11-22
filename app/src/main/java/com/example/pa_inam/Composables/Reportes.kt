package com.example.pa_inam.Composables

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pa_inam.R
import com.example.pa_inam.network.GroupDto
import com.example.pa_inam.ui.theme.Azul_f
import androidx.compose.ui.text.input.ImeAction
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.pa_inam.network.NoteReportDto
import com.example.pa_inam.network.RegistrationReportDto
import com.example.pa_inam.network.RetrofitInstance
import com.example.pa_inam.network.StudentDto
import com.example.pa_inam.network.TeacherDto


// ---------------- ENUM PARA CONTROLAR LAS VISTAS ----------------



enum class ReporteView {
    MENU,        // Pantalla principal con 6 botones
    GRUPOS,
    MAESTROS,
    ASIGNATURAS,
    NOTAS,
    MATRICULAS,
    ESTUDIANTES
}

// ---------------- PANTALLA PRINCIPAL DE REPORTES ----------------

//@Composable
//fun ReportesScreen() {
//    var currentView by remember { mutableStateOf(ReporteView.MENU) }
//
//    when (currentView) {
//        ReporteView.MENU -> ReportesMenuScreen(
//            onGruposClick = { currentView = ReporteView.GRUPOS },
//            onMaestrosClick = { currentView = ReporteView.MAESTROS },
//            onAsignaturasClick = { currentView = ReporteView.ASIGNATURAS },
//            onNotasClick = { currentView = ReporteView.NOTAS },
//            onMatriculasClick = { currentView = ReporteView.MATRICULAS },
//            onEstudiantesClick = { currentView = ReporteView.ESTUDIANTES }
//        )
//
//        ReporteView.GRUPOS -> GruposReportScreen(
//            onBack = { currentView = ReporteView.MENU  })
//        ReporteView.MAESTROS -> MaestrosReportScreen (onBack = { currentView = ReporteView.MENU  })
//        ReporteView.ASIGNATURAS -> ReporteAsignaturasScreen { currentView = ReporteView.MENU }
//        ReporteView.NOTAS -> NotasReportScreen (onBack = { currentView = ReporteView.MENU  })
//        ReporteView.MATRICULAS -> MatriculasReportScreen (onBack = { currentView = ReporteView.MENU  })
//        ReporteView.ESTUDIANTES -> EstudiantesReportScreen (onBack = { currentView = ReporteView.MENU  })
//    }
//}



data class ReporteItem(
    @DrawableRes val icon: Int,
    @StringRes val text: Int
)

@Composable
private fun ReportesMenuScreen(
    onGruposClick: () -> Unit,
    onMaestrosClick: () -> Unit,
    onAsignaturasClick: () -> Unit,
    onNotasClick: () -> Unit,
    onMatriculasClick: () -> Unit,
    onEstudiantesClick: () -> Unit
) {
    val items = listOf(
        ReporteItem(R.drawable.grupos,     R.string.grupo),
        ReporteItem(R.drawable.maestro,    R.string.maestros),
        ReporteItem(R.drawable.asignatura, R.string.asignaturas),
        ReporteItem(R.drawable.notas,      R.string.notas),
        ReporteItem(R.drawable.matriculas, R.string.matriculas),
        ReporteItem(R.drawable.estudiante, R.string.estudiantes)
    )

    val acciones: List<() -> Unit> = listOf(
        onGruposClick,
        onMaestrosClick,
        onAsignaturasClick,
        onNotasClick,
        onMatriculasClick,
        onEstudiantesClick
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Título azul (Gestión Académica y Administrativa -> ahora Reportes)
        Text(
            text = stringResource(id = R.string.tituloreporte),
            modifier = Modifier
                .fillMaxWidth()
                .background(Azul_f)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            color = Color.White,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(items.indices.toList()) { index ->
                val item = items[index]
                ReportCard(
                    iconRes = item.icon,
                    textRes = item.text,
                    onClick = acciones[index]
                )
            }
        }
    }
}



// ---------------- CARD (IGUAL ESTILO QUE CONSULTAS) ----------------

@Composable
fun ReportCard(
    @DrawableRes iconRes: Int,
    @StringRes textRes: Int,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(150.dp)
            .clip(RoundedCornerShape(16.dp))
            .border(2.dp, Blue, RoundedCornerShape(16.dp))
            .background(Color.White)
            .clickable { onClick() }
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            modifier = Modifier.size(44.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = stringResource(id = textRes),
            color = Color.Black,
            fontSize = 20.sp
        )
    }
}



@Composable
fun ReporteDetalleScreen(
    titulo: String,
    subtitulo: String,
    onBack: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Barra azul con flecha y título
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Azul_f)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "<",
                color = Color.White,
                fontSize = 22.sp,
                modifier = Modifier
                    .clickable { onBack() }
                    .padding(end = 12.dp)
            )
            Text(
                text = titulo,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Banda gris con el nombre de la pestaña
        Text(
            text = subtitulo,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE0E0E0))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            color = Azul_f,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )

        // Contenido propio del reporte
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            content = content
        )
    }
}



// ---------------- PANTALLAS SIMPLES DE EJEMPLO PARA CADA REPORTE ----------------
//    onBack: () -> Unit,
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun GruposReportScreen()

// (solo para que compile; luego las reemplazas por el diseño real de cada reporte)
//    viewModel: GruposReportViewModel = viewModel())
//{
//    val context = LocalContext.current
//
//    // Creamos el ViewModel con un factory que le pasa la API
//    val viewModel: GruposReportViewModel = viewModel(
//        factory = object : ViewModelProvider.Factory {
//            @Suppress("UNCHECKED_CAST")
//            override fun <T : ViewModel> create(modelClass: Class<T>): T {
//                val api = RetrofitInstance
//                return GruposReportViewModel(api) as T
//            }
//        }
//    )
//
//
//    val state by viewModel.state.collectAsState()
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text("Reporte de grupos") },
//                navigationIcon = {
//                    IconButton(onClick = onBack) {
//                        Icon(
//                            imageVector = Icons.Default.ArrowBack,
//                            contentDescription = "Volver"
//                        )
//                    }
//                }
//            )
//        }
//    ) { padding ->
//        Column(
//            modifier = Modifier
//                .padding(padding)
//                .fillMaxSize()
//                .padding(16.dp)
//        ) {
//
//            // --- Cuadro de búsqueda por código ---
//            OutlinedTextField(
//                value = state.searchText,
//                onValueChange = viewModel::onSearchTextChange,
//                label = { Text("Código de grupo (ej. P3A-M)") },
//                singleLine = true,
//                modifier = Modifier.fillMaxWidth(),
//                keyboardOptions = KeyboardOptions(
//                    imeAction = ImeAction.Search
//                ),
//                keyboardActions = KeyboardActions(
//                    onSearch = { viewModel.buscarPorCodigo() }
//                )
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Row(
//                horizontalArrangement = Arrangement.spacedBy(8.dp),
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Button(
//                    onClick = { viewModel.buscarPorCodigo() },
//                    modifier = Modifier.weight(1f)
//                ) {
//                    Text("Buscar")
//                }
//
//                OutlinedButton(
//                    onClick = {
//                        // recargar lista completa
//                        viewModel.cargarGrupos()
//                    },
//                    modifier = Modifier.weight(1f)
//                ) {
//                    Text("Ver todos")
//                }
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            if (state.isLoading) {
//                Box(
//                    modifier = Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) {
//                    CircularProgressIndicator()
//                }
//            } else {
//                if (state.error != null) {
//                    Text(
//                        text = state.error ?: "",
//                        color = MaterialTheme.colorScheme.error
//                    )
//                }
//
//                LazyColumn(
//                    modifier = Modifier.fillMaxSize(),
//                    verticalArrangement = Arrangement.spacedBy(8.dp)
//                ) {
//                    items(state.grupos) { grupo ->
//                        GrupoReportItem(grupo = grupo)
//                    }
//                }
//            }
//        }
//    }
//}
//
//@Composable
//private fun GrupoReportItem(grupo: GroupDto) {
//    Card(
//        modifier = Modifier.fillMaxWidth()
//    ) {
//        Column(modifier = Modifier.padding(12.dp)) {
//            Text(
//                text = "Código: ${grupo.code_group}",
//                style = MaterialTheme.typography.titleMedium
//            )
//            Text(text = "Nivel: ${grupo.level_group ?: "-"}")
//            Text(text = "Sección: ${grupo.section_group ?: "-"}")
//            Text(text = "Capacidad: ${grupo.amount_group ?: 0} estudiantes")
//        }
//    }
//}



//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun MaestrosReportScreen(
//    onBack: () -> Unit,
//    viewModel: MaestrosReportViewModel = viewModel()
//) {
//    val state by viewModel.state.collectAsState()
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text("Reporte de maestros") },
//                navigationIcon = {
//                    IconButton(onClick = onBack) {
//                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
//                    }
//                }
//            )
//        }
//    ) { padding ->
//        Column(
//            modifier = Modifier
//                .padding(padding)
//                .fillMaxSize()
//                .padding(16.dp)
//        ) {
//            OutlinedTextField(
//                value = state.searchText,
//                onValueChange = viewModel::onSearchTextChange,
//                label = { Text("Código de maestro (ej. TCH001)") },
//                singleLine = true,
//                modifier = Modifier.fillMaxWidth(),
//                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
//                keyboardActions = KeyboardActions(
//                    onSearch = { viewModel.buscarPorCodigo() }
//                )
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Row(
//                horizontalArrangement = Arrangement.spacedBy(8.dp),
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Button(
//                    onClick = { viewModel.buscarPorCodigo() },
//                    modifier = Modifier.weight(1f)
//                ) { Text("Buscar") }
//
//                OutlinedButton(
//                    onClick = { viewModel.cargarMaestros() },
//                    modifier = Modifier.weight(1f)
//                ) { Text("Ver todos") }
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            if (state.isLoading) {
//                Box(
//                    modifier = Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) { CircularProgressIndicator() }
//            } else {
//                state.error?.let {
//                    Text(it, color = MaterialTheme.colorScheme.error)
//                    Spacer(modifier = Modifier.height(8.dp))
//                }
//
//                LazyColumn(
//                    modifier = Modifier.fillMaxSize(),
//                    verticalArrangement = Arrangement.spacedBy(8.dp)
//                ) {
//                    items(state.maestros) { maestro ->
//                        MaestroReportItem(maestro)
//                    }
//                }
//            }
//        }
//    }
//}

//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun EstudiantesReportScreen(
//    onBack: () -> Unit,
//    viewModel: EstudiantesReportViewModel = viewModel()
//) {
//    val state by viewModel.state.collectAsState()
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text("Reporte de estudiantes") },
//                navigationIcon = {
//                    IconButton(onClick = onBack) {
//                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
//                    }
//                }
//            )
//        }
//    ) { padding ->
//        Column(
//            modifier = Modifier
//                .padding(padding)
//                .fillMaxSize()
//                .padding(16.dp)
//        ) {
//            OutlinedTextField(
//                value = state.searchText,
//                onValueChange = viewModel::onSearchTextChange,
//                label = { Text("Código de estudiante (ej. STU001)") },
//                singleLine = true,
//                modifier = Modifier.fillMaxWidth(),
//                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
//                keyboardActions = KeyboardActions(
//                    onSearch = { viewModel.buscarPorCodigo() }
//                )
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Row(
//                horizontalArrangement = Arrangement.spacedBy(8.dp),
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Button(
//                    onClick = { viewModel.buscarPorCodigo() },
//                    modifier = Modifier.weight(1f)
//                ) { Text("Buscar") }
//
//                OutlinedButton(
//                    onClick = { viewModel.cargarEstudiantes() },
//                    modifier = Modifier.weight(1f)
//                ) { Text("Ver todos") }
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            if (state.isLoading) {
//                Box(
//                    modifier = Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) { CircularProgressIndicator() }
//            } else {
//                state.error?.let {
//                    Text(it, color = MaterialTheme.colorScheme.error)
//                    Spacer(modifier = Modifier.height(8.dp))
//                }
//
//                LazyColumn(
//                    modifier = Modifier.fillMaxSize(),
//                    verticalArrangement = Arrangement.spacedBy(8.dp)
//                ) {
//                    items(state.estudiantes) { est ->
//                        EstudianteReportItem(est)
//                    }
//                }
//            }
//        }
//    }
//}
//
//@Composable
//private fun EstudianteReportItem(est: StudentDto) {
//    Card(modifier = Modifier.fillMaxWidth()) {
//        Column(modifier = Modifier.padding(12.dp)) {
//            Text("Código: ${est.code_student}", style = MaterialTheme.typography.titleMedium)
//            Text("Nombre: ${est.name_student} ${est.surname_student}")
//            Text("Fecha nac.: ${est.birthday_student ?: "-"}")
//            Text("Teléfono: ${est.phone_student ?: "-"}")
//            Text("Correo: ${est.email_student ?: "-"}")
//        }
//    }
//}
//
//
//
//
//
//
//
//
//
//
//
//
//
//@Composable
//private fun MaestroReportItem(maestro: TeacherDto) {
//    Card(modifier = Modifier.fillMaxWidth()) {
//        Column(modifier = Modifier.padding(12.dp)) {
//            Text(
//                "Código: ${maestro.code_teacher}",
//                style = MaterialTheme.typography.titleMedium
//            )
//            Text("Nombre: ${maestro.name_teacher} ${maestro.surname_teacher}")
//            Text("Área: ${maestro.area_teacher ?: "-"}")
//            Text("Teléfono: ${maestro.phone_teacher ?: "-"}")
//            Text("Correo: ${maestro.email_teacher ?: "-"}")
//        }
//    }
//}
//@Composable
//fun ReporteAsignaturasScreen(onBack: () -> Unit) {
//    ReporteDetalleScreen(
//        titulo = "Asignaturas",
//        subtitulo = "Asignaturas registradas",
//        onBack = onBack
//    ) {
//        // TODO: contenido reporte asignaturas
//    }
//}
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun NotasReportScreen(
//    onBack: () -> Unit,
//    viewModel: NotasReportViewModel = viewModel()
//) {
//    val state by viewModel.state.collectAsState()
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text("Reporte de notas") },
//                navigationIcon = {
//                    IconButton(onClick = onBack) {
//                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
//                    }
//                }
//            )
//        }
//    ) { padding ->
//        Column(
//            modifier = Modifier
//                .padding(padding)
//                .fillMaxSize()
//                .padding(16.dp)
//        ) {
//            OutlinedTextField(
//                value = state.searchText,
//                onValueChange = viewModel::onSearchTextChange,
//                label = { Text("Código de matrícula (para filtrar notas)") },
//                singleLine = true,
//                modifier = Modifier.fillMaxWidth(),
//                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
//                keyboardActions = KeyboardActions(
//                    onSearch = { viewModel.buscarPorCodigoMatricula() }
//                )
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Row(
//                horizontalArrangement = Arrangement.spacedBy(8.dp),
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Button(
//                    onClick = { viewModel.buscarPorCodigoMatricula() },
//                    modifier = Modifier.weight(1f)
//                ) { Text("Buscar") }
//
//                OutlinedButton(
//                    onClick = { viewModel.cargarNotas() },
//                    modifier = Modifier.weight(1f)
//                ) { Text("Ver todas") }
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            if (state.isLoading) {
//                Box(
//                    modifier = Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) { CircularProgressIndicator() }
//            } else {
//                state.error?.let {
//                    Text(it, color = MaterialTheme.colorScheme.error)
//                    Spacer(modifier = Modifier.height(8.dp))
//                }
//
//                LazyColumn(
//                    modifier = Modifier.fillMaxSize(),
//                    verticalArrangement = Arrangement.spacedBy(8.dp)
//                ) {
//                    items(state.notas) { nota ->
//                        NotaReportItem(nota)
//                    }
//                }
//            }
//        }
//    }
//}
//
//@Composable
//private fun NotaReportItem(nota: NoteReportDto) {
//    Card(modifier = Modifier.fillMaxWidth()) {
//        Column(modifier = Modifier.padding(12.dp)) {
//            Text(
//                "Matrícula: ${nota.code_registration}",
//                style = MaterialTheme.typography.titleMedium
//            )
//            Text("Estudiante: ${nota.student_name ?: "-"}")
//            Text("Grupo: ${nota.group_code ?: "-"}")
//            Text("Asignatura: ${nota.subject_name ?: "-"}")
//            Text("Primer parcial: ${nota.first_partial ?: 0}")
//            Text("Segundo parcial: ${nota.second_partial ?: 0}")
//            Text("Primer semestre: ${nota.first_semester ?: 0}")
//            Text("Tercer parcial: ${nota.third_partial ?: 0}")
//            Text("Cuarto parcial: ${nota.quarter_partial ?: 0}")
//            Text("Segundo semestre: ${nota.second_semester ?: 0}")
//            Text(
//                "Nota final: ${nota.final_grade ?: 0}",
//                style = MaterialTheme.typography.titleMedium
//            )
//        }
//    }
//}
//
//
//
//
//
//
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun MatriculasReportScreen(
//    onBack: () -> Unit,
//    viewModel: MatriculasReportViewModel = viewModel()
//) {
//    val state by viewModel.state.collectAsState()
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text("Reporte de matrículas") },
//                navigationIcon = {
//                    IconButton(onClick = onBack) {
//                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
//                    }
//                }
//            )
//        }
//    ) { padding ->
//        Column(
//            modifier = Modifier
//                .padding(padding)
//                .fillMaxSize()
//                .padding(16.dp)
//        ) {
//            OutlinedTextField(
//                value = state.searchText,
//                onValueChange = viewModel::onSearchTextChange,
//                label = { Text("Código de matrícula (ej. REG001)") },
//                singleLine = true,
//                modifier = Modifier.fillMaxWidth(),
//                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
//                keyboardActions = KeyboardActions(
//                    onSearch = { viewModel.buscarPorCodigo() }
//                )
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            Row(
//                horizontalArrangement = Arrangement.spacedBy(8.dp),
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Button(
//                    onClick = { viewModel.buscarPorCodigo() },
//                    modifier = Modifier.weight(1f)
//                ) { Text("Buscar") }
//
//                OutlinedButton(
//                    onClick = { viewModel.cargarMatriculas() },
//                    modifier = Modifier.weight(1f)
//                ) { Text("Ver todas") }
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            if (state.isLoading) {
//                Box(
//                    modifier = Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) { CircularProgressIndicator() }
//            } else {
//                state.error?.let {
//                    Text(it, color = MaterialTheme.colorScheme.error)
//                    Spacer(modifier = Modifier.height(8.dp))
//                }
//
//                LazyColumn(
//                    modifier = Modifier.fillMaxSize(),
//                    verticalArrangement = Arrangement.spacedBy(8.dp)
//                ) {
//                    items(state.matriculas) { reg ->
//                        MatriculaReportItem(reg)
//                    }
//                }
//            }
//        }
//    }
//}
//
//@Composable
//private fun MatriculaReportItem(reg: RegistrationReportDto) {
//    Card(modifier = Modifier.fillMaxWidth()) {
//        Column(modifier = Modifier.padding(12.dp)) {
//            Text(
//                "Código: ${reg.code_registration}",
//                style = MaterialTheme.typography.titleMedium
//            )
//            Text("Fecha: ${reg.date_registration ?: "-"}")
//            Text("Nivel: ${reg.level_registration ?: "-"}  |  Turno: ${reg.mode_registration ?: "-"}")
//            Text("Estudiante: ${reg.student_code ?: ""} - ${reg.student_name ?: ""}")
//            Text("Grupo: ${reg.group_code ?: ""}  (${reg.group_level ?: ""} ${reg.group_section ?: ""})")
//            Text("Tutor: ${reg.tutor_name ?: ""} ${reg.tutor_surname ?: ""}")
//        }
//    }
//}


