import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.mynave2application.retrofit.PostResponseItem
import com.example.mynave2application.retrofit.RetrofitInstance
import com.example.mynave2application.retrofit.ApiService
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ApiCallData(modifier: Modifier = Modifier) {


    var posts by remember { mutableStateOf<List<PostResponseItem>>(emptyList()) }
    val apiService: ApiService by lazy { RetrofitInstance.getApiService() }

    LaunchedEffect(Unit) {
        try {
            posts = apiService.getPosts()
        } catch (e: Exception) {
            println("Error: ${e.localizedMessage}")
        }
    }

    LazyColumn(
        modifier = modifier
            .padding(20.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(posts.size) { index ->
            val post = posts[index]
            Card(
                modifier = Modifier.padding(8.dp)
            ) {
                Column {
                    Text(text = post.title ?: "No Title",
                        modifier = Modifier.padding(16.dp)
                    )
//                    val body: String,
//                    val id: Int,
//                    val title: String,
//                    val userId: Int
                    Text(text = post.body ?: "No body",
                        modifier = Modifier.padding(16.dp)
                    )
                    Text(text = post.userId.toString() ?: "No body",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}
