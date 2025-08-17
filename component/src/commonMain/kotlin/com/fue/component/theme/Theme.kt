package com.fue.component.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle


class Theme {
     /*Color weight -> Higher the weight the higher values it get*/
     // Brand & Accent Colors
     val primary = Color(0xFF0D47A1)      // A deep blue
     val primary500 = Color(0xFF2196F3)   // A standard blue
     val secondary = Color(0xFF424242)   // A dark grey
     val danger = Color(0xFFD32F2F)       // A standard red for errors

     // General UI Colors
     val backgroundColor = Color(0xFFF5F5F5)   // Light grey app background
     val white = Color(0xFFFFFFFF)             // Pure white

     // Text & Line Colors
     val bodyText = Color(0xFF212121)           // Dark grey for main text
     val placeholderText = Color(0xFF9E9E9E)   // Medium grey for hints
     val lineStroke = Color(0xFFBDBDBD)         // Default line/border color

     // TextField Specific Colors
     val textFieldContent = Color(0xFF212121)              // Dark grey for text input
     val textFieldBackground = Color(0xFFFAFAFA)            // Off-white for field background
     val textFieldBackgroundDisabled = Color(0xFFEEEEEE)  // Lighter grey for disabled field
     val lineStrokeDisabled = Color(0xFFE0E0E0)           // Very light grey for disabled line


     val popUpStyle = TextStyle.Default
     val bodyStyle = TextStyle.Default
     val titleStyle = TextStyle.Default
}