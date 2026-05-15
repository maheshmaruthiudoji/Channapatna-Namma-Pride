package com.example.channapatnanammapride.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.channapatnanammapride.R
import com.example.channapatnanammapride.models.ChatMessage

class ChatAdapter(private val messages: MutableList<ChatMessage>) : RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        return ChatViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_chat, parent, false))
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) = holder.bind(messages[position])

    override fun getItemCount(): Int = messages.size

    fun add(message: ChatMessage) {
        messages.add(message)
        notifyItemInserted(messages.lastIndex)
    }

    class ChatViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(message: ChatMessage) {
            val text = itemView.findViewById<TextView>(R.id.chatText)
            text.text = message.text
            text.setBackgroundResource(if (message.fromUser) R.drawable.bg_chat_user else R.drawable.bg_chat_bot)
        }
    }
}
