package com.example.pa_inam.Composables

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.pa_inam.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pa_inam.ui.theme.Gris
import com.example.pa_inam.ui.theme.Azul_f


data class ConsultaItem(
    @DrawableRes val icon: Int,
    @StringRes val text: Int
)

enum class ConsultaView {
    MENU,        // Pantalla principal con 6 botones
    GRUPOS,      // Pantalla "Grupos de Clases por año"
    MAESTROS,     // Pantalla "Maestros por Áreas o Asignaturas"
    PRIMER_GRADO,
    SEGUNDO_GRADO,
    TERCER_GRADO,
    CUARTO_GRADO,
    QUINTO_GRADO,
    SEXTO_GRADO,
    PRIMER_AÑO,
    SEGUNDO_AÑO,
    TERCER_AÑO,
    CUARTO_AÑO,
    QUINTO_AÑO,

}



@Composable
fun ConsultasScreen() {
    var currentView by remember { mutableStateOf(ConsultaView.MENU) }

    when (currentView) {
        ConsultaView.MENU -> ConsultasMenuScreen(
            onGruposClick = { currentView = ConsultaView.GRUPOS },
            onMaestrosClick = { currentView = ConsultaView.MAESTROS },
            onAsignaturasClick = { /*TODO: más adelante*/ },
            onNotasClick = { /* TODO */ },
            onMatriculasClick = { /* TODO */ },
            onEstudiantesClick = { /* TODO */ }
        )

        ConsultaView.GRUPOS -> GruposScreen(
            onBack = { currentView = ConsultaView.MENU },
            onPrimerGradoClick = { currentView = ConsultaView.PRIMER_GRADO },
            onSegundoGradoClick = { currentView = ConsultaView.SEGUNDO_GRADO },
            onTercerGradoClick = { currentView = ConsultaView.TERCER_GRADO},
            onCuartoGradoClick = { currentView = ConsultaView.CUARTO_GRADO},
            onQuintoGradoClick  = { currentView = ConsultaView.QUINTO_GRADO },
            onSextoGradoClick   = { currentView = ConsultaView.SEXTO_GRADO },
            onPrimerAñoClick  = { currentView = ConsultaView.PRIMER_AÑO },
            onSegundoAñoClick = { currentView = ConsultaView.SEGUNDO_AÑO },
            onTercerAñoClick  = { currentView = ConsultaView.TERCER_AÑO },
            onCuartoAñoClick  = { currentView = ConsultaView.CUARTO_AÑO },
            onQuintoAñoClick  = { currentView = ConsultaView.QUINTO_AÑO },
        )

        ConsultaView.PRIMER_GRADO -> GradoGeneroScreen(
            tituloCabecera = "Primer grado",
            grupos = listOf(
                GrupoGeneroConfig("P1A-M", "Primer grado A Mañana"),
                GrupoGeneroConfig("P1A-T", "Primer grado A Tarde"),
                GrupoGeneroConfig("P1B-M", "Primer grado B Mañana"),
                GrupoGeneroConfig("P1B-T", "Primer grado B Tarde"),
                GrupoGeneroConfig("P1C-M", "Primer grado C Mañana"),
                GrupoGeneroConfig("P1C-T", "Primer grado C Tarde"),
                GrupoGeneroConfig("P1D-M", "Primer grado D Mañana"),
                GrupoGeneroConfig("P1D-T", "Primer grado D Tarde")
            ),
            onBack = { currentView = ConsultaView.GRUPOS }
        )

        ConsultaView.SEGUNDO_GRADO -> GradoGeneroScreen(
            tituloCabecera = "Segundo grado",
            grupos = listOf(
                GrupoGeneroConfig("P2A-M", "Segundo grado A Mañana"),
                GrupoGeneroConfig("P2A-T", "Segundo grado A Tarde"),
                GrupoGeneroConfig("P2B-M", "Segundo grado B Mañana"),
                GrupoGeneroConfig("P2B-T", "Segundo grado B Tarde"),
                GrupoGeneroConfig("P2C-M", "Segundo grado C Mañana"),
                GrupoGeneroConfig("P2C-T", "Segundo grado C Tarde"),
                GrupoGeneroConfig("P2D-M", "Segundo grado D Mañana"),
                GrupoGeneroConfig("P2D-T", "Segundo grado D Tarde")

                // aquí agregas P2B-M, P2B-T, etc. cuando los tengas
            ),
            onBack = { currentView = ConsultaView.GRUPOS }
        )

        ConsultaView.TERCER_GRADO -> GradoGeneroScreen(
            tituloCabecera = "Tercer grado",
            grupos = listOf(
                GrupoGeneroConfig("P3A-M", "Tercer grado A Mañana"),
                GrupoGeneroConfig("P3A-T", "Tercer grado A Tarde"),
                GrupoGeneroConfig("P3B-M", "Tercer grado B Mañana"),
                GrupoGeneroConfig("P3B-T", "Tercer grado B Tarde"),
                GrupoGeneroConfig("P3C-M", "Tercer grado C Mañana"),
                GrupoGeneroConfig("P3C-T", "Tercer grado C Tarde"),
                GrupoGeneroConfig("P3D-M", "Tercer grado D Mañana"),
                GrupoGeneroConfig("P3D-T", "Tercer grado D Tarde")
            ),
            onBack = { currentView = ConsultaView.GRUPOS }
        )
        ConsultaView.CUARTO_GRADO -> GradoGeneroScreen(
            tituloCabecera = "Cuarto grado",
            grupos = listOf(
                GrupoGeneroConfig( "P4A-M", "Cuarto grado A Mañana"),
                GrupoGeneroConfig( "P4A-T", "Cuarto grado A Tarde"),
                GrupoGeneroConfig( "P4B-M", "Cuarto grado B Mañana"),
                GrupoGeneroConfig( "P4B-T", "Cuarto grado B Tarde"),
                GrupoGeneroConfig( "P4C-M", "Cuarto grado C Mañana"),
                GrupoGeneroConfig( "P4C-T", "Cuarto grado C Tarde"),
                GrupoGeneroConfig( "P4D-M", "Cuarto grado D Mañana"),
                GrupoGeneroConfig( "P4D-T", "Cuarto grado D Tarde"),
            ), onBack = { currentView = ConsultaView.GRUPOS }
        )

        ConsultaView.QUINTO_GRADO -> GradoGeneroScreen(
            tituloCabecera = "Quinto grado",
            grupos = listOf(
                GrupoGeneroConfig("P5A-M", "Quinto grado A Mañana"),
                GrupoGeneroConfig("P5A-T", "Quinto grado A Tarde"),
                GrupoGeneroConfig("P5B-M", "Quinto grado B Mañana"),
                GrupoGeneroConfig("P5B-T", "Quinto grado B Tarde"),
                GrupoGeneroConfig("P5C-M", "Quinto grado C Mañana"),
                GrupoGeneroConfig("P5C-T", "Quinto grado C Tarde"),
                GrupoGeneroConfig("P5D-M", "Quinto grado D Mañana"),
                GrupoGeneroConfig("P5D-T", "Quinto grado D Tarde"),
            ),onBack = { currentView = ConsultaView.GRUPOS }

        )

        ConsultaView.SEXTO_GRADO -> GradoGeneroScreen(
            tituloCabecera = "Sexto grado",
            grupos = listOf(
                GrupoGeneroConfig( "P6A-M", "Sexto grado A Mañana"),
                GrupoGeneroConfig( "P6A-T", "Sexto grado A Tarde"),
                GrupoGeneroConfig( "P6B-M", "Sexto grado B Mañana"),
                GrupoGeneroConfig( "P6B-T", "Sexto grado B Tarde"),
                GrupoGeneroConfig( "P6C-M", "Sexto grado C Mañana"),
                GrupoGeneroConfig( "P6C-T", "Sexto grado C Tarde"),
                GrupoGeneroConfig( "P6D-M", "Sexto grado D Mañana"),
                GrupoGeneroConfig( "P6D-T", "Sexto grado D Tarde"),
            ),onBack = { currentView = ConsultaView.GRUPOS }

        )

        ConsultaView.PRIMER_AÑO -> GradoGeneroScreen(
            tituloCabecera = "Primer año",
            grupos = listOf(
                GrupoGeneroConfig("S1A-M",  "Primer año A Mañana"),
                GrupoGeneroConfig("S1A-T",  "Primer año A Tarde"),
                GrupoGeneroConfig("S1B-M",  "Primer año B Mañana"),
                GrupoGeneroConfig("S1B-T",  "Primer año B Tarde"),
                GrupoGeneroConfig("S1C-M",  "Primer año C Mañana"),
                GrupoGeneroConfig("S1C-T",  "Primer año C Tarde"),
                GrupoGeneroConfig("S1D-M",  "Primer año D Mañana"),
                GrupoGeneroConfig("S1D-T",  "Primer año D Tarde"),
            ),onBack = { currentView = ConsultaView.GRUPOS }

        )

        ConsultaView.SEGUNDO_AÑO -> GradoGeneroScreen(
            tituloCabecera = "Segundo año",
            grupos = listOf(
                GrupoGeneroConfig( "S2A-M", "Segundo año A Mañana"),
                GrupoGeneroConfig( "S2A-T", "Segundo año A Tarde"),
                GrupoGeneroConfig( "S2B-M", "Segundo año B Mañana"),
                GrupoGeneroConfig( "S2B-T", "Segundo año B Tarde"),
                GrupoGeneroConfig( "S2C-M", "Segundo año C Mañana"),
                GrupoGeneroConfig( "S2C-T", "Segundo año C Tarde"),
                GrupoGeneroConfig( "S2D-M", "Segundo año D Mañana"),
                GrupoGeneroConfig( "S2D-T", "Segundo año D Tarde"),
            ),onBack = { currentView = ConsultaView.GRUPOS }

        )
        ConsultaView.TERCER_AÑO -> GradoGeneroScreen(
            tituloCabecera = "Tercer año",
            grupos = listOf(
                GrupoGeneroConfig("S3A-M", "Tercer año A Mañana"),
                GrupoGeneroConfig("S3A-T", "Tercer año A Tarde"),
                GrupoGeneroConfig("S3B-M", "Tercer año B Mañana"),
                GrupoGeneroConfig("S3B-T", "Tercer año B Tarde"),
                GrupoGeneroConfig("S3C-M", "Tercer año C Mañana"),
                GrupoGeneroConfig("S3C-T", "Tercer año C Tarde"),
                GrupoGeneroConfig("S3D-M", "Tercer año D Mañana"),
                GrupoGeneroConfig("S3D-T", "Tercer año D Tarde"),
            ),onBack = { currentView = ConsultaView.GRUPOS }

        )

        ConsultaView.CUARTO_AÑO -> GradoGeneroScreen(
            tituloCabecera = "Cuarto año",
            grupos = listOf(
                GrupoGeneroConfig( "S4A-M", "Cuarto año A Mañana"),
                GrupoGeneroConfig( "S4A-T", "Cuarto año A Tarde"),
                GrupoGeneroConfig( "S4B-M", "Cuarto año B Mañana"),
                GrupoGeneroConfig( "S4B-T", "Cuarto año B Tarde"),
                GrupoGeneroConfig( "S4C-M", "Cuarto año C Mañana"),
                GrupoGeneroConfig( "S4C-T", "Cuarto año C Tarde"),
                GrupoGeneroConfig( "S4D-M", "Cuarto año D Mañana"),
                GrupoGeneroConfig( "S4D-T", "Cuarto año D Tarde"),
            ),onBack = { currentView = ConsultaView.GRUPOS }

        )

        ConsultaView.QUINTO_AÑO -> GradoGeneroScreen(
            tituloCabecera = "Quinto año",
            grupos = listOf(
                GrupoGeneroConfig( "S5A-M", "Quinto año A Mañana"),
                GrupoGeneroConfig( "S5A-T", "Quinto año A Tarde"),
                GrupoGeneroConfig( "S5B-M", "Quinto año B Mañana"),
                GrupoGeneroConfig( "S5B-T", "Quinto año B Tarde"),
                GrupoGeneroConfig( "S5C-M", "Quinto año C Mañana"),
                GrupoGeneroConfig( "S5C-T", "Quinto año C Tarde"),
                GrupoGeneroConfig( "S5D-M",  "Quinto año D Mañana"),
                GrupoGeneroConfig( "S5D-T",  "Quinto año D Tarde"),

            ), onBack = { currentView = ConsultaView.GRUPOS }
        )

        ConsultaView.MAESTROS -> MaestrosScreen(
            onBack = { currentView = ConsultaView.MENU }
        )
    }
}


@Composable
private fun GruposScreen(
    onBack: () -> Unit,
    onPrimerGradoClick: () -> Unit,
    onSegundoGradoClick: () -> Unit,
    onTercerGradoClick: () -> Unit,
    onCuartoGradoClick: () -> Unit,
    onQuintoGradoClick: () -> Unit,
    onSextoGradoClick: () -> Unit,
    onPrimerAñoClick: () -> Unit,
    onSegundoAñoClick: () -> Unit,
    onTercerAñoClick: () -> Unit,
    onCuartoAñoClick: () -> Unit,
    onQuintoAñoClick: () -> Unit,
) {


    val grupos = listOf(
        ConsultaItem(R.drawable.grupos, R.string.primaria1),
        ConsultaItem(R.drawable.grupos, R.string.primaria2),
        ConsultaItem(R.drawable.grupos, R.string.primaria3),
        ConsultaItem(R.drawable.grupos, R.string.primaria4),
        ConsultaItem(R.drawable.grupos, R.string.primaria5),
        ConsultaItem(R.drawable.grupos, R.string.primaria6),
        ConsultaItem(R.drawable.grupos, R.string.grupo1),
        ConsultaItem(R.drawable.grupos, R.string.grupo2),
        ConsultaItem(R.drawable.grupos, R.string.grupo3),
        ConsultaItem(R.drawable.grupos, R.string.grupo4),
        ConsultaItem(R.drawable.grupos, R.string.grupo5),

        )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5FBFF))
    ) {
        // Barra azul con botón atrás y título "Grupos"
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF0A4FA8))
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "<",
                color = Color.White,
                fontSize = 22.sp,
                modifier = Modifier
                    .padding(end = 12.dp)
                    .clickable { onBack() }
            )
            Text(
                text = "Grupos",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Banda gris
        Text(
            text = "Grupos de Clases por año",
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE0E0E0))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            color = Color(0xFF0A4FA8),
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(12.dp))

        // Grid con las tarjetas
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            itemsIndexed(grupos) { index, item ->
                ConsultaCard(
                    iconRes = item.icon,
                    textRes = item.text,
                    onClick = {
                        when (index) {
                            0 -> onPrimerGradoClick()
                            1 -> onSegundoGradoClick()
                            2 -> onTercerGradoClick()
                            3 -> onCuartoGradoClick()
                            4 -> onQuintoGradoClick()
                            5 -> onSextoGradoClick()
                            6 -> onPrimerAñoClick()
                            7 -> onSegundoAñoClick()
                            8 -> onTercerAñoClick()
                            9 -> onCuartoAñoClick()
                            10 ->onQuintoAñoClick()
                        }
                    }
                )
            }
        }
    }
}





@Composable
private fun ConsultasMenuScreen(
    onGruposClick: () -> Unit,
    onMaestrosClick: () -> Unit,
    onAsignaturasClick: () -> Unit,
    onNotasClick: () -> Unit,
    onMatriculasClick: () -> Unit,
    onEstudiantesClick: () -> Unit
) {


    val items = listOf(
        ConsultaItem(R.drawable.grupos,     R.string.grupo),
        ConsultaItem(R.drawable.maestro,    R.string.maestros),
        ConsultaItem(R.drawable.asignatura, R.string.asignaturas),
        ConsultaItem(R.drawable.notas,      R.string.notas),
        ConsultaItem(R.drawable.matriculas, R.string.matriculas),
        ConsultaItem(R.drawable.estudiante, R.string.estudiantes)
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
        // Título azul (Gestión Académica y Administrativa)
        Text(
            text = stringResource(id = R.string.tituloconsulta),
            modifier = Modifier
                .fillMaxWidth()
                .background(Azul_f)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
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
                ConsultaCard(
                    iconRes = item.icon,
                    textRes = item.text,
                    onClick = acciones[index]
                )
            }
        }
    }
}



@Composable
private fun MaestrosScreen(
    onBack: () -> Unit
) {


    val areas = listOf(
        ConsultaItem(R.drawable.maestro, R.string.area1),
        ConsultaItem(R.drawable.maestro, R.string.area2),
        ConsultaItem(R.drawable.maestro, R.string.area3),
        ConsultaItem(R.drawable.maestro, R.string.area4),
        ConsultaItem(R.drawable.maestro, R.string.area5),
        ConsultaItem(R.drawable.maestro, R.string.area6)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Barra azul con botón "<" y título "Maestros"
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Azul_f)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("<", color = Color.White, fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(id = R.string.maestros),
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Subtítulo gris "Maestros por Áreas o Asignaturas"
        Text(
            text = stringResource(id = R.string.titulomaestros),
            modifier = Modifier
                .fillMaxWidth()
                .background(Gris)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            color = Azul_f,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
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
            items(areas) { item ->
                ConsultaCard(
                    iconRes = item.icon,
                    textRes = item.text,
                    onClick = { /* aquí luego harás la consulta para esa área */ }
                )
            }
        }
    }
}


//@Preview(showBackground = true)
//@Composable
//fun ConsultasScreenPreview() {
//    ConsultasScreen()
//}



