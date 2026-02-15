package com.example.myapplication.presentation.product.view.details
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.myapplication.data.model.product.ProductEntity
import com.example.myapplication.presentation.UiState
import com.example.myapplication.presentation.product.viewmodel.product.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailsScreen(
    productId: Int,
    viewModel: ProductViewModel,
    onBackClick: () -> Unit,

) {
     val uiState by viewModel.products.collectAsState()



    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Details") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "back"
                        )
                    }
                }
            )
        }
    ) { padding ->
         when (val state = uiState) {
            is UiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is UiState.Success -> {
                val p = state.data.firstOrNull { it.id == productId }


                if (p != null) {
                    ProductDetailsContent(p,viewModel, )
                } else {

                 }
            }
            is UiState.Error -> {
             }
        }
    }
}

@Composable
fun ProductDetailsContent(p: ProductEntity,    viewModel: ProductViewModel,
                          ) {
    Column(
        modifier = Modifier
            .fillMaxSize()
             .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {


        AsyncImage(
            model = p.thumbnail,
            contentDescription = p.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = p.title ?: "", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        IconToggleButton(
            checked =p.isFavourite,
            onCheckedChange = { newValue ->
                viewModel.addFavourites(p)
                viewModel.updateFavourite(p.id, newValue)
            }
        ) {
            Icon(
                imageVector =
                    if (p.isFavourite) Icons.Default.Favorite
                    else Icons.Default.FavoriteBorder,
                contentDescription = "Favourite"
                ,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )

        }

        Text(text = "Price: $${p.price}", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Description:", fontWeight = FontWeight.Bold)
        Text(text = p.description ?: "")

        Spacer(modifier = Modifier.height(16.dp))
        InfoRow("Category", p.category)
        InfoRow("Brand", p.brand)
        InfoRow("Rating", "${p.rating}/5")
        InfoRow("Stock", "${p.stock}")
    }
}
@Composable

fun InfoRow(label: String, value: String?) {

    if (value != null) {

        Row(

            modifier = Modifier

                .fillMaxWidth()

                .padding(vertical = 4.dp)

        ) {

            Text(

                text = "$label: ",

                fontWeight = FontWeight.Bold,

                style = MaterialTheme.typography.bodyMedium

            )

            Text(

                text = value,

                style = MaterialTheme.typography.bodyMedium

            )

        }

    }

}