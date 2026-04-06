xpackage com.example.myapplication

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ArtSpaceApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

private val artworks = listOf(
    Artwork(
        imageResId = R.drawable.artwork_1,
        titleResId = R.string.artwork_title_1,
        artistResId = R.string.artwork_artist_1,
        yearResId = R.string.artwork_year_1,
        contentDescriptionResId = R.string.artwork_desc_1
    ),
    Artwork(
        imageResId = R.drawable.artwork_2,
        titleResId = R.string.artwork_title_2,
        artistResId = R.string.artwork_artist_2,
        yearResId = R.string.artwork_year_2,
        contentDescriptionResId = R.string.artwork_desc_2
    ),
    Artwork(
        imageResId = R.drawable.artwork_3,
        titleResId = R.string.artwork_title_3,
        artistResId = R.string.artwork_artist_3,
        yearResId = R.string.artwork_year_3,
        contentDescriptionResId = R.string.artwork_desc_3
    ),
    Artwork(
        imageResId = R.drawable.artwork_4,
        titleResId = R.string.artwork_title_4,
        artistResId = R.string.artwork_artist_4,
        yearResId = R.string.artwork_year_4,
        contentDescriptionResId = R.string.artwork_desc_4
    ),
    Artwork(
        imageResId = R.drawable.artwork_5,
        titleResId = R.string.artwork_title_5,
        artistResId = R.string.artwork_artist_5,
        yearResId = R.string.artwork_year_5,
        contentDescriptionResId = R.string.artwork_desc_5
    )
)

@Composable
fun ArtSpaceApp(modifier: Modifier = Modifier) {
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }

    val currentArtwork = artworks[currentIndex]
    val isPreviousEnabled = currentIndex > 0
    val isNextEnabled = currentIndex < artworks.size - 1

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    if (isLandscape) {
        ArtSpaceLandscape(
            artwork = currentArtwork,
            isPreviousEnabled = isPreviousEnabled,
            isNextEnabled = isNextEnabled,
            onPreviousClick = { currentIndex-- },
            onNextClick = { currentIndex++ },
            modifier = modifier
        )
    } else {
        ArtSpacePortrait(
            artwork = currentArtwork,
            isPreviousEnabled = isPreviousEnabled,
            isNextEnabled = isNextEnabled,
            onPreviousClick = { currentIndex-- },
            onNextClick = { currentIndex++ },
            modifier = modifier
        )
    }
}

@Composable
fun ArtSpacePortrait(
    artwork: Artwork,
    isPreviousEnabled: Boolean,
    isNextEnabled: Boolean,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        ArtworkImage(
            artwork = artwork,
            modifier = Modifier
                .weight(1f, fill = false)
                .fillMaxWidth()
                .padding(vertical = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        ArtworkInfo(
            artwork = artwork,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        NavigationButtons(
            isPreviousEnabled = isPreviousEnabled,
            isNextEnabled = isNextEnabled,
            onPreviousClick = onPreviousClick,
            onNextClick = onNextClick,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun ArtSpaceLandscape(
    artwork: Artwork,
    isPreviousEnabled: Boolean,
    isNextEnabled: Boolean,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        ArtworkImage(
            artwork = artwork,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(end = 16.dp, top = 8.dp, bottom = 8.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
                .padding(start = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ArtworkInfo(
                artwork = artwork,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            NavigationButtons(
                isPreviousEnabled = isPreviousEnabled,
                isNextEnabled = isNextEnabled,
                onPreviousClick = onPreviousClick,
                onNextClick = onNextClick,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun ArtworkImage(artwork: Artwork, modifier: Modifier = Modifier) {
    val description = stringResource(artwork.contentDescriptionResId)

    Surface(
        modifier = modifier
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(8.dp)),
        shape = RoundedCornerShape(8.dp),
        tonalElevation = 4.dp
    ) {
        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = artwork.imageResId),
                contentDescription = description,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )
        }
    }
}

@Composable
fun ArtworkInfo(artwork: Artwork, modifier: Modifier = Modifier) {
    val title = stringResource(artwork.titleResId)
    val artist = stringResource(artwork.artistResId)
    val year = stringResource(artwork.yearResId)

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$artist ($year)",
                fontSize = 16.sp,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun NavigationButtons(
    isPreviousEnabled: Boolean,
    isNextEnabled: Boolean,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val prevHint = stringResource(R.string.btn_previous_hint)
    val nextHint = stringResource(R.string.btn_next_hint)

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = onPreviousClick,
            enabled = isPreviousEnabled,
            modifier = Modifier
                .weight(1f)
                .semantics { contentDescription = prevHint }
        ) {
            Text(text = stringResource(R.string.btn_previous))
        }

        Spacer(modifier = Modifier.width(16.dp))

        Button(
            onClick = onNextClick,
            enabled = isNextEnabled,
            modifier = Modifier
                .weight(1f)
                .semantics { contentDescription = nextHint }
        ) {
            Text(text = stringResource(R.string.btn_next))
        }
    }
}

@Preview(
    showBackground = true,
    name = "Portrait",
    showSystemUi = true
)
@Composable
fun ArtSpacePortraitPreview() {
    MyApplicationTheme {
        ArtSpaceApp()
    }
}

@Preview(
    showBackground = true,
    name = "Landscape",
    showSystemUi = true,
    device = "spec:width=891dp,height=411dp,orientation=landscape"
)
@Composable
fun ArtSpaceLandscapePreview() {
    MyApplicationTheme {
        ArtSpaceApp()
    }
}
