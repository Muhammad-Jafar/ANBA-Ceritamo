package id.arizona.ceritamo.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.isDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.test.espresso.IdlingRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.LSpacer
import id.arizona.ceritamo.components.widgets.CTextField
import id.arizona.ceritamo.util.MyIdlingResource
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Created by: Muhammad Jafar
 * At: 07.09.25
 * Reach me: 131.powerfull@gmail.com
 */

@RunWith(AndroidJUnit4::class)
@LargeTest
class AddStoryUiTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Before
    fun setup() {
        IdlingRegistry.getInstance()
            .register(MyIdlingResource.instance)
    }

    @After
    fun tearDown() {
        IdlingRegistry.getInstance()
            .unregister(MyIdlingResource.instance)
    }

    @Test
    fun addStoryFlow() {
        var description by mutableStateOf(TextFieldValue())
        var showImagePicker by mutableStateOf(false)
        var selectedImageUri by mutableStateOf<String?>(null)

        composeTestRule.setContent {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(LSpace)
                    .testTag("addStoryScreen")
            ) {
                CTextField(
                    modifier = Modifier
                        .fillMaxWidth(),
                    testTag = "descriptionTextField",
                    value = description,
                    onValueChange = { description = it }
                )

                LSpacer()

                Button(
                    onClick = { showImagePicker = true },
                    modifier = Modifier.testTag("toChooseImagePicker")
                ) {
                    Text("Choose Image")
                }

                if (showImagePicker) {
                    Column {
                        Button(
                            onClick = {
                                selectedImageUri = "content://fake.camera.uri/image.jpg"
                                showImagePicker = false
                            },
                            modifier = Modifier.testTag("fromCameraButton")
                        ) {
                            Text("From Camera")
                        }

                        Button(
                            onClick = {
                                selectedImageUri = "content://fake.gallery.uri/image.jpg"
                                showImagePicker = false
                            },
                            modifier = Modifier.testTag("fromGalleryButton")
                        ) {
                            Text("From Gallery")
                        }
                    }
                }

                LSpacer()

                selectedImageUri?.let { uri ->
                    Box(
                        modifier = Modifier
                            .size(200.dp)
                            .background(Color.Gray)
                            .testTag("postImageView"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Selected Image\n$uri",
                            textAlign = TextAlign.Center,
                        )
                    }

                    LSpacer()
                }

                Button(
                    onClick = {
                        println("Posted: $description with image: $selectedImageUri")
                    },
                    enabled = description.text.isNotBlank() && selectedImageUri != null,
                    modifier = Modifier.testTag("postButton")
                ) {
                    Text("Post Story")
                }
            }
        }

        composeTestRule.onNodeWithTag("addStoryScreen")
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag("descriptionTextField")
            .performTextInput("this is description for ui test")

        composeTestRule.onNodeWithTag("toChooseImagePicker")
            .performClick()

        composeTestRule.waitUntil(1_000L) {
            composeTestRule.onNodeWithTag("fromGalleryButton")
                .isDisplayed()
        }

        composeTestRule.onNodeWithTag("fromGalleryButton")
            .performClick()

        composeTestRule.waitUntil(2_000L) {
            composeTestRule.onNodeWithTag("postImageView")
                .isDisplayed()
        }

        composeTestRule.onNodeWithTag("postImageView")
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag("postButton")
            .assertIsEnabled()
            .performClick()
    }

}
