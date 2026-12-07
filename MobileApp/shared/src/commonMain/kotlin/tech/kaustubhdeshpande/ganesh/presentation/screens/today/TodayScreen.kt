package tech.kaustubhdeshpande.ganesh.presentation.screens.today

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.painterResource
import tech.kaustubhdeshpande.ganesh.designsystem.components.AppButton
import tech.kaustubhdeshpande.ganesh.designsystem.components.AppCardContainer
import tech.kaustubhdeshpande.ganesh.designsystem.components.Divider
import tech.kaustubhdeshpande.ganesh.designsystem.components.ScreenWithToolbar
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.UiRes
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.ballaleshwar
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.chintamani
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.girijatmaj
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.mahaganapati
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.moreshwar
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.siddhivinayak
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.varadavinayak
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.vighnahar
import tech.kaustubhdeshpande.ganesh.designsystem.theme.AppTheme
import tech.kaustubhdeshpande.ganesh.presentation.components.GanpatiIllustration

@Composable
fun TodayScreen(
    modifier: Modifier = Modifier,
    viewModel: TodayViewModel,
    onNavigateToPooja: () -> Unit,
    onNavigateToAarti: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    TodayScreen(
        modifier = modifier.fillMaxSize(),
        uiState = uiState,
        onUiEvent = { event ->
            when (event) {
                TodayUiEvent.StartPooja -> onNavigateToPooja()
                TodayUiEvent.OpenAarti -> onNavigateToAarti()
            }
            viewModel.onUiEvent(event)
        },
    )
}

@Composable
fun TodayScreen(
    modifier: Modifier = Modifier,
    uiState: TodayUiState,
    onUiEvent: (TodayUiEvent) -> Unit,
) {
    ScreenWithToolbar(
        modifier = modifier,
        isScrollableContent = true,
        titleContent = {
            Text("Shree Ganeshaya Namaha",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center)
        },
        includeBottomInsets = false
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sectionSpacing),
        ) {
            GanpatiIllustration(
                modifier = Modifier.fillMaxWidth().height(220.dp),
                contentDescription = "Warm devotional illustration of Lord Ganpati",
            )
            Text(
                text = "Vakratunda Mahakaya Suryakoti Samaprabha,\n" +
                    "\n" +
                    "Nirvighnam Kuru Me Deva Sarva-Karyeshu Sarvada.",
                style = AppTheme.typography.bodyLarge,
                color = AppTheme.colors.text.primary,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Divider()

            Text(
                text = "AshtaVinayak",
                style = AppTheme.typography.h4,
                color = AppTheme.colors.primary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
//************************
            // 1. Moreshwar (Mayureshwar)
            AppCardContainer(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.groupedVerticalElementSpacing)) {
                    Text("Moreshwar (Mayureshwar) — Morgaon, Pune", style = AppTheme.typography.h6)

                    Image(
                        painter = painterResource(UiRes.drawable.moreshwar),
                        contentDescription = "Shri Moreshwar Ganpati, Morgaon",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        "Located by the Karha River, Morgaon is the sacred starting and ending point of the Ashtavinayak yatra. It is believed that Lord Ganesha rode a peacock (Mayura) here to protect the sages from the demon Sindhu. Coated in bright sindoor with his trunk turned left, the self-manifested idol sits peacefully alongside Riddhi and Siddhi, blessing devotees at the start of their spiritual journey.",
                        style = AppTheme.typography.bodyMedium,
                        textAlign = TextAlign.Justify
                    )
                }
            }

// 2. Siddhivinayak
            AppCardContainer(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.groupedVerticalElementSpacing)) {
                    Text("Siddhivinayak — Siddhatek, Ahmednagar", style = AppTheme.typography.h6)

                    Image(
                        painter = painterResource(UiRes.drawable.siddhivinayak),
                        contentDescription = "Shri Siddhivinayak Ganpati, Siddhatek",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        "Resting on a quiet hill beside the Bhima River, Siddhatek is where Lord Vishnu prayed to Ganesha for strength before defeating the demons Madhu and Kaitabha. This is the only Ashtavinayak idol with a right-turned trunk, seated with Riddhi and Siddhi on his lap. Devotees visit this serene shrine seeking siddhi—success, clarity, and fulfillment in their endeavors.",
                        style = AppTheme.typography.bodyMedium,
                        textAlign = TextAlign.Justify
                    )
                }
            }

// 3. Ballaleshwar
            AppCardContainer(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.groupedVerticalElementSpacing)) {
                    Text("Ballaleshwar — Pali, Raigad", style = AppTheme.typography.h6)

                    Image(
                        painter = painterResource(UiRes.drawable.ballaleshwar),
                        contentDescription = "Shri Ballaleshwar Ganpati, Pali",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        "Surrounded by the Sahyadri hills near the Amba River, Pali is the only shrine named after a devotee—a young boy named Ballal whose pure devotion moved Lord Ganesha to appear in person and rescue him. Dressed in simple Brahmin attire with sparkling diamond eyes, this east-facing idol stands as a gentle reminder of the Lord's love for sincere faith.",
                        style = AppTheme.typography.bodyMedium,
                        textAlign = TextAlign.Justify
                    )
                }
            }

// 4. Varadavinayak
            AppCardContainer(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.groupedVerticalElementSpacing)) {
                    Text("Varadavinayak — Mahad, Raigad", style = AppTheme.typography.h6)

                    Image(
                        painter = painterResource(UiRes.drawable.varadavinayak),
                        contentDescription = "Shri Varadavinayak Ganpati, Mahad",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        "Nestled in the lush greenery of Mahad, Varadavinayak is lovingly worshiped as the generous bestower of boons. Found in a nearby lake centuries ago, the east-facing, left-trunked idol is lit by a sacred oil lamp (Nandadeep) that has burned continuously since 1892. It is the only Ashtavinayak temple where devotees are allowed directly inside the inner sanctum to offer prayers up close.",
                        style = AppTheme.typography.bodyMedium,
                        textAlign = TextAlign.Justify
                    )
                }
            }

// 5. Chintamani
            AppCardContainer(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.groupedVerticalElementSpacing)) {
                    Text("Chintamani — Theur, Pune", style = AppTheme.typography.h6)

                    Image(
                        painter = painterResource(UiRes.drawable.chintamani),
                        contentDescription = "Shri Chintamani Ganpati, Theur",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        "Set at the peaceful meeting point of three rivers, Theur is where Lord Ganesha recovered the wish-fulfilling Chintamani jewel for Sage Kapila. Devotees come here to surrender their worries (chinta) and find inner calm. With precious stones glowing in his eyes and his trunk turned left, Shri Chintamani brings peace to a restless heart.",
                        style = AppTheme.typography.bodyMedium,
                        textAlign = TextAlign.Justify
                    )
                }
            }

// 6. Girijatmaj
            AppCardContainer(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.groupedVerticalElementSpacing)) {
                    Text("Girijatmaj — Lenyadri, Pune", style = AppTheme.typography.h6)

                    Image(
                        painter = painterResource(UiRes.drawable.girijatmaj),
                        contentDescription = "Shri Girijatmaj Ganpati, Lenyadri",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        "High up on Lenyadri hill, reached by climbing 307 stone steps, lies the only mountain temple of the Ashtavinayak circuit. Here, Goddess Parvati (Girija) meditated with deep devotion to have Ganesha born as her son (Atmaja). Carved directly into the ancient cave wall, this unique south-facing idol radiates quiet strength and maternal grace.",
                        style = AppTheme.typography.bodyMedium,
                        textAlign = TextAlign.Justify
                    )
                }
            }

// 7. Vighnahar (Vighneshwar)
            AppCardContainer(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.groupedVerticalElementSpacing)) {
                    Text("Vighnahar (Vighneshwar) — Ozar, Pune", style = AppTheme.typography.h6)

                    Image(
                        painter = painterResource(UiRes.drawable.vighnahar),
                        contentDescription = "Shri Vighnahar Ganpati, Ozar",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        "Standing gracefully along the Kukadi River with its golden dome shining in the sun, Ozar is where Lord Ganesha humbled the demon Vighnasura and became Vighnahar—the remover of all obstacles. Adorned with emeralds in his eyes and a diamond on his forehead, this radiant idol reassures devotees that no hurdle is too big when faced with faith.",
                        style = AppTheme.typography.bodyMedium,
                        textAlign = TextAlign.Justify
                    )
                }
            }

// 8. Mahaganapati
            AppCardContainer(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.groupedVerticalElementSpacing)) {
                    Text("Mahaganapati — Ranjangaon, Pune", style = AppTheme.typography.h6)

                    Image(
                        painter = painterResource(UiRes.drawable.mahaganapati),
                        contentDescription = "Shri Mahaganapati, Ranjangaon",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        "Considered the most powerful form of the eight, Ranjangaon is where Lord Shiva himself sought Ganesha's blessings before defeating the demon Tripurasura. Seated in a lotus posture flanked by Riddhi and Siddhi against a golden backdrop, Shri Mahaganapati symbolizes divine grace, protection, and the triumphant conclusion of the sacred pilgrimage.",
                        style = AppTheme.typography.bodyMedium,
                        textAlign = TextAlign.Justify
                    )
                }
            }

// ***********************

            AppCardContainer(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.groupedVerticalElementSpacing)) {
                    Text("Today's pooja", style = AppTheme.typography.h6)
                    Text(
                        "Morning Ganpati Pooja · ${uiState.poojaProgress} of ${uiState.poojaTotal} steps",
                        style = AppTheme.typography.bodyMedium,
                    )
                    AppButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = if (uiState.isPoojaComplete) "View pooja" else "Start pooja",
                        onClick = { onUiEvent(TodayUiEvent.StartPooja) },
                    )
                }
            }
            AppCardContainer(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.groupedVerticalElementSpacing)) {
                    Text("Featured prayer", style = AppTheme.typography.h6)
                    Text("Sukhkarta Dukhharta", style = AppTheme.typography.bodyLarge)
                    AppButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Open Aarti",
                        onClick = { onUiEvent(TodayUiEvent.OpenAarti) },
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun TodayScreenPreview() {
    AppTheme {
        TodayScreen(uiState = TodayUiState(), onUiEvent = {})
    }
}
