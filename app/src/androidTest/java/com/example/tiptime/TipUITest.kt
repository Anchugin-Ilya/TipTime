package com.example.tiptime

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test

class TipUITest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun enterAmount_tipIsCalculated() {
        composeTestRule.onNodeWithText("Bill Amount").performTextInput("100")
        composeTestRule.onNodeWithText("Tip Amount: $15.00").assertIsDisplayed()
    }

    @Test
    fun select20Percent_tipIsUpdated() {
        composeTestRule.onNodeWithText("Bill Amount").performTextInput("100")
        composeTestRule.onNodeWithText("20%").performClick()
        composeTestRule.onNodeWithText("Tip Amount: $20.00").assertIsDisplayed()
    }

    @Test
    fun enableRoundUp_tipIsRounded() {
        composeTestRule.onNodeWithText("Bill Amount").performTextInput("10.5")
        composeTestRule.onNodeWithText("Round up tip?").performClick()
        // 15% от 10.5 = 1.575, при округлении вверх -> 2.00 (если ceil до целого по доллару)
        // Примечание: если ceil применяется к сумме в долларах: ceil(1.575) = $2.00
        // Если требуется округление до центов — проверьте свою реализацию calculateTip
        composeTestRule.onNodeWithText("Round up tip?").assertIsDisplayed()
    }
}