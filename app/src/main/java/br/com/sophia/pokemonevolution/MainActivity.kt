package br.com.sophia.pokemonevolution

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.sophia.pokemonevolution.ui.theme.PokemonEvolutionTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokemonEvolutionTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   PokemonEvolutionScreen()
                }
            }
        }
    }
}

data class CadeiaEvolucao(
    val pokemons: List<Pokemon>
)

val cadeiasDeEvolucao = listOf(

    CadeiaEvolucao(
        pokemons = listOf(
            Pokemon("Happiny", R.drawable.happiny),
            Pokemon("Chansey", R.drawable.chansey),
            Pokemon("Blissey", R.drawable.blissey),
        )
    ),

    CadeiaEvolucao(
        pokemons = listOf(
            Pokemon("Hatenna", R.drawable.hatenna),
            Pokemon("Hattrem", R.drawable.hattrem),
            Pokemon("Hatterene", R.drawable.hatterene),
        )
    ),

    CadeiaEvolucao(
        pokemons = listOf(
            Pokemon("Smoliv", R.drawable.smoliv),
            Pokemon("Dolliv", R.drawable.dolliv),
            Pokemon("Arboliva", R.drawable.arboliva),
        )
    ),

)

@Composable
fun PokemonEvolutionScreen() {

    var cadeiaIndex by remember { mutableStateOf(0) }
    var pokemonSelected by remember { mutableStateOf(cadeiasDeEvolucao[0].pokemons[0])}

    val cadeiaAtual = cadeiasDeEvolucao[cadeiaIndex]

    LaunchedEffect(cadeiaIndex) {
        pokemonSelected = cadeiaAtual.pokemons.first()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        PokeHeader("Evolutions")

        PokemonCard(pokemonSelected)

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color(0xFFFFCC00), RoundedCornerShape(20.dp))
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Evoluções",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.size(10.dp))

                PokemonOptionList(
                    options = cadeiaAtual.pokemons,
                    pokemonSelected = pokemonSelected,
                    onSelected = { pokemonSelected = it }
                )
            }

            Spacer(modifier = Modifier.size(12.dp))

            PokemonNavigationButtons(
                cadeiaIndex = cadeiaIndex,
                totalCadeias = cadeiasDeEvolucao.size,
                onPrevious = { cadeiaIndex-- },
                onNext = { cadeiaIndex++ }
            )
        }
    }
}

@Composable
fun PokeHeader(
    label: String
) {
    Column {
        Image(
            painter = painterResource(id = R.drawable.logo_pokemon),
            contentDescription = "Logo Pokémon"
        )

        Text(
            text = label,
            fontSize = 29.sp,
            color = Color(0xFF2A5CAA),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.SemiBold,
            fontFamily = FontFamily(Font(resId = R.font.pokemon_solid)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )
    }
}

data class Pokemon(
    val name: String = "",
    val imageRes: Int = R.drawable.pokeball_unselected
)

@Composable
fun PokemonCard(pokemon: Pokemon) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = pokemon.imageRes),
            contentDescription = pokemon.name,
            modifier = Modifier.size(300.dp)
        )

        Text(
            text = pokemon.name.uppercase(),
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun PokemonOption(
    selected: Boolean,
    pokemon: Pokemon,
    onSelected: (Pokemon) -> Unit
) {
    Column(
        modifier = Modifier
            .clickable { onSelected(pokemon) }
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = if (selected) painterResource(id = R.drawable.pokeball_selected)
            else painterResource(id = R.drawable.pokeball_unselected),
            contentDescription = pokemon.name,
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = pokemon.name,
            fontSize = 18.sp
        )
    }
}

@Composable
fun PokemonOptionList(
    options: List<Pokemon>,
    pokemonSelected: Pokemon,
    onSelected: (Pokemon) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        options.forEach { pokemon ->
            PokemonOption(
                pokemon = pokemon,
                selected = pokemon == pokemonSelected,
                onSelected = onSelected
            )
        }
    }
}

@Composable
fun PokemonNavigationButtons(
    cadeiaIndex: Int,
    totalCadeias: Int,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        ElevatedButton(
            onClick = onPrevious,
            enabled = cadeiaIndex > 0,
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.elevatedButtonColors(
                containerColor = Color(0xFF284AC7),
                contentColor = Color.White,
                disabledContainerColor = Color(0xFF2167BB).copy(alpha = 0.4f),
                disabledContentColor = Color.White.copy(alpha = 0.6f)
            ),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            Text(
                text = "Voltar",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        ElevatedButton(
            onClick = onNext,
            enabled = cadeiaIndex < totalCadeias - 1,
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.elevatedButtonColors(
                containerColor = Color(0xFF2167BB),
                contentColor = Color.White,
                disabledContainerColor = Color(0xFF2167BB).copy(alpha = 0.4f),
                disabledContentColor = Color.White.copy(alpha = 0.6f)
            ),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            Text(
                text = "Próximo",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Preview
@Composable
private fun PokemonEvolutionScreenPreview() {
    PokemonEvolutionScreen()
}