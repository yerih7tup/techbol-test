package com.techbol.test.ui.user_detail

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.navigation.NavController
import com.techbol.test.domain.User
import com.techbol.test.ui.task.TaskItemUiState
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class UserDetailScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val navController = mockk<NavController>(relaxed = true)

    @Test
    fun `when UI state is success shows user data`() {
        val user = User(
            id = "1",
            name = "John Doe",
            email = "john.doe@example.com",
            phone = "123-456-7890",
            website = "johndoe.com",
            city = "Test City",
            company = "Test Company"
        )
        val uiState = TaskItemUiState.Success(listOf(user))
        val viewModel = mockk<UserDetailViewModel> {
            every { this@mockk.uiState } returns MutableStateFlow(uiState)
        }

        composeTestRule.setContent {
            UserDetailScreen(
                viewModel = viewModel,
                navController = navController
            )
        }

        composeTestRule.onNodeWithText("User: John Doe").assertIsDisplayed()
        composeTestRule.onNodeWithText("Email: john.doe@example.com").assertIsDisplayed()
        composeTestRule.onNodeWithText("City: Test City").assertIsDisplayed()
        composeTestRule.onNodeWithText("Phone: 123-456-7890").assertIsDisplayed()
        composeTestRule.onNodeWithText("Company: Test Company").assertIsDisplayed()
        composeTestRule.onNodeWithText("Website: johndoe.com").assertIsDisplayed()
    }
}
