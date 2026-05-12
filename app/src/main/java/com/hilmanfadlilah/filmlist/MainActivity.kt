// Bagian ini digunakan untuk menentukan package atau lokasi file Kotlin
// dalam project Android. Package membantu mengelompokkan file agar lebih rapi dan terstruktur.
package com.hilmanfadlilah.filmlist


// Baris import digunakan untuk mengambil library yang diperlukan.
// Library ini dipakai untuk:
// membuat tampilan dengan Jetpack Compose,
// mengatur layout,
// membuat daftar data,
// menggunakan komponen Material Design,
// mengatur state,
// serta mengatur ukuran tampilan.
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


// MainActivity adalah activity utama aplikasi.
// Class ini menjadi halaman pertama yang dijalankan saat aplikasi dibuka.
class MainActivity : ComponentActivity() {

    // Fungsi onCreate() dipanggil saat activity dibuat.
    // setContent digunakan untuk menampilkan UI Compose.
    // MaterialTheme memberikan tema Material Design,
    // lalu memanggil composable FilmApp() sebagai tampilan utama aplikasi.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                FilmApp()
            }
        }
    }
}


// data class Film digunakan untuk menyimpan data film.
// Class ini memiliki dua properti:
//
// title → judul film
// genre → genre film
data class Film(
    val title: String,
    val genre: String
)


// FilmApp() adalah composable utama aplikasi.
// Composable adalah fungsi untuk membuat tampilan UI di Jetpack Compose.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmApp() {


    // Bagian ini membuat daftar film awal menggunakan mutableStateListOf.
    // remember digunakan agar data tetap tersimpan selama composable aktif.
    // Daftar film akan otomatis memperbarui tampilan ketika data berubah.
    val filmList = remember {
        mutableStateListOf(
            Film("Avengers", "Action"),
            Film("Interstellar", "Sci-Fi"),
            Film("KKN Desa Penari", "Horror")
        )
    }


    // Variabel ini digunakan untuk menyimpan input pengguna:
    //
    // titleInput → input judul film
    // genreInput → input genre film
    //
    // mutableStateOf membuat data dapat berubah
    // dan otomatis memperbarui UI.
    var titleInput by remember {
        mutableStateOf("")
    }

    var genreInput by remember {
        mutableStateOf("")
    }


    // Scaffold digunakan sebagai kerangka dasar tampilan aplikasi.
    // Di dalamnya terdapat TopAppBar yang menampilkan
    // judul aplikasi “Rekomendasi Film”.
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Rekomendasi Film")
                }
            )
        }
    ) { paddingValues ->


        // Column digunakan untuk menyusun komponen
        // secara vertikal dari atas ke bawah.
        //
        // Modifier digunakan untuk:
        // memenuhi ukuran layar,
        // memberi jarak dari scaffold,
        // memberi padding 16dp.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {


            // Menampilkan teks judul bagian “Tambah Film”.
            Text(
                text = "Tambah Film",
                fontSize = 22.sp
            )


            // Spacer digunakan untuk memberi jarak antar komponen.
            Spacer(modifier = Modifier.height(10.dp))


            // OutlinedTextField digunakan untuk input judul film.
            // Nilai input disimpan ke variabel titleInput.
            OutlinedTextField(
                value = titleInput,
                onValueChange = {
                    titleInput = it
                },
                label = {
                    Text("Judul Film")
                },
                modifier = Modifier.fillMaxWidth()
            )


            // Memberi jarak antar komponen.
            Spacer(modifier = Modifier.height(10.dp))


            // OutlinedTextField digunakan untuk input genre film.
            // Nilai input disimpan ke variabel genreInput.
            OutlinedTextField(
                value = genreInput,
                onValueChange = {
                    genreInput = it
                },
                label = {
                    Text("Genre")
                },
                modifier = Modifier.fillMaxWidth()
            )


            // Memberi jarak sebelum tombol.
            Spacer(modifier = Modifier.height(12.dp))


            // Button digunakan untuk menambahkan data film baru.
            Button(
                onClick = {


                    // Mengecek apakah input judul dan genre tidak kosong.
                    if (titleInput.isNotEmpty() &&
                        genreInput.isNotEmpty()
                    ) {


                        // Menambahkan data film baru ke dalam daftar film.
                        filmList.add(
                            Film(titleInput, genreInput)
                        )


                        // Mengosongkan kembali input setelah data ditambahkan.
                        titleInput = ""
                        genreInput = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {


                // Teks yang ditampilkan pada tombol.
                Text("Tambah Film")
            }


            // Memberi jarak sebelum daftar film.
            Spacer(modifier = Modifier.height(20.dp))


            // Menampilkan judul bagian daftar film.
            Text(
                text = "Daftar Film",
                fontSize = 22.sp
            )


            // Memberi jarak antar komponen.
            Spacer(modifier = Modifier.height(10.dp))


            // LazyColumn digunakan untuk menampilkan daftar data secara vertikal.
            // items(filmList) akan menampilkan setiap data film
            // menggunakan composable FilmCard.
            LazyColumn {

                items(filmList) { film ->


                    // Memanggil composable FilmCard
                    // untuk menampilkan setiap item film.
                    FilmCard(film)

                }
            }
        }
    }
}


// FilmCard adalah composable untuk menampilkan
// satu data film dalam bentuk card.
@Composable
fun FilmCard(film: Film) {


    // Card digunakan untuk membuat tampilan kotak/card.
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp)
    ) {


        // Column digunakan untuk menyusun isi card secara vertikal.
        Column(
            modifier = Modifier.padding(16.dp)
        ) {


            // Menampilkan judul film.
            Text(
                text = film.title,
                fontSize = 20.sp
            )


            // Menampilkan genre film.
            Text(
                text = "Genre: ${film.genre}"
            )
        }
    }
}