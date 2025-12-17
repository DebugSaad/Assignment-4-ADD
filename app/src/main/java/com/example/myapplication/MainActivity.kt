package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.PopupMenu
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var recyclerView: RecyclerView
    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Theme Setup (Section 1.4)
        prefManager = PrefManager(this)
        if (prefManager.isDarkTheme()) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }

        setContentView(R.layout.activity_main)

        dbHelper = DatabaseHelper(this)
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Try Fetching from API (Section 3), Else Load from DB (Section 4)
        fetchUsers()
    }

    private fun fetchUsers() {
        val api = ApiService.create()
        api.getUsers().enqueue(object : Callback<List<User>> {
            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
                if (response.isSuccessful) {
                    val users = response.body() ?: emptyList()
                    // Save to SQLite
                    users.forEach { dbHelper.insertUser(it) }
                    setupList(users)
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                Toast.makeText(applicationContext, "Offline Mode: Loading from DB", Toast.LENGTH_SHORT).show()
                val offlineUsers = dbHelper.getAllUsers()
                setupList(offlineUsers)
            }
        })
    }

    private fun setupList(users: List<User>) {
        val adapter = UserAdapter(users,
            onClick = { user ->
                // Open WebView (Section 7)
                val intent = Intent(this, WebViewActivity::class.java)
                intent.putExtra("url", "https://${user.website}")
                startActivity(intent)
            },
            onLongClick = { view, user ->
                showPopupMenu(view, user)
            }
        )
        recyclerView.adapter = adapter
    }

    // Popup Menu Implementation (Section 6.3)
    private fun showPopupMenu(view: View, user: User) {
        val popup = PopupMenu(this, view)
        popup.menu.add("Delete")
        popup.menu.add("Edit")
        popup.setOnMenuItemClickListener { item ->
            Toast.makeText(this, "${item.title} clicked for ${user.name}", Toast.LENGTH_SHORT).show()
            true
        }
        popup.show()
    }

    // Options Menu Implementation (Section 6.1)
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menu?.add(0, 1, 0, "Toggle Theme")
        menu?.add(0, 2, 0, "Logout")
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            1 -> { // Theme Switch
                val isDark = !prefManager.isDarkTheme()
                prefManager.saveTheme(isDark)
                recreate() // Restart activity to apply theme
            }
            2 -> { // Logout
                prefManager.setLoggedIn(false)
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }
        return super.onOptionsItemSelected(item)
    }
}