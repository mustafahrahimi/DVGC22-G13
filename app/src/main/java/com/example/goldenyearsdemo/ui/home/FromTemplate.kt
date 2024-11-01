package com.example.goldenyearsdemo.ui.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.goldenyearsdemo.data.models.Template
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.auth.models.AuthViewModel
import com.example.goldenyearsdemo.ui.customComposable.AppButton
import com.example.goldenyearsdemo.ui.customComposable.AppCloseButton
import com.example.goldenyearsdemo.ui.home.models.GoalState
import com.example.goldenyearsdemo.ui.home.models.TemplateViewModel
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryTextBlack

@RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
@Composable
fun FromTemplate(
    navController: NavController,
    authViewModel: AuthViewModel = viewModel(),
    templateViewModel: TemplateViewModel = TemplateViewModel()
) {

    val templates by remember { templateViewModel.templates }
    val templateState by templateViewModel.activityState.collectAsState()

    LaunchedEffect(templateState) {
        templateViewModel.getTemplates()
        when(templateState) {
            is GoalState.Success -> {
                templateViewModel.resetState()
                navController.navigate(AppRoutes.HOME) {
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                }
            }

            else -> {
                /* TODO */
            }
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(primaryWhite)
            .padding(top = 36.dp)
    ) {
        Column(
            modifier = Modifier
                .background(primaryWhite)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            AppCloseButton(
                onClick = { navController.navigate(AppRoutes.HOME) }
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn (
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val displayedHabits: MutableList<Template> = templates.toMutableList()
                if (displayedHabits.isNotEmpty()) {
                    items(displayedHabits.size) { index ->
                        val activityModel = displayedHabits[index]
                        val activity by activityModel.attributes.collectAsState()
                        if (activity.isNotEmpty()) {
                            Column(
                                modifier = Modifier
                                    .padding(vertical = 8.dp)
                                    .clickable {
                                        navController.navigate(AppRoutes.STANDARD_ACTIVITY_PAGE)

                                        /*
                                        templateViewModel.createActivity(activityModel.docId.toString())
                                         */
                                    }
                            ) {

                                Text(
                                    text = activity["desc"] as String,
                                    style = MaterialTheme.typography.displaySmall
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

        }
    }
}
