package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class UserAdapter(
    private val users: List<User>,
    private val onClick: (User) -> Unit, // Normal Click for WebView
    private val onLongClick: (View, User) -> Unit // For Popup Menu
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    class UserViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvEmail: TextView = view.findViewById(R.id.tvEmail)
        val tvWebsite: TextView = view.findViewById(R.id.tvWebsite)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_user, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        holder.tvName.text = user.name
        holder.tvEmail.text = user.email
        holder.tvWebsite.text = user.website

        // Click listener for WebView
        holder.itemView.setOnClickListener { onClick(user) }

        // Long click for PopUp Menu
        holder.itemView.setOnLongClickListener {
            onLongClick(it, user)
            true
        }
    }

    override fun getItemCount() = users.size
}