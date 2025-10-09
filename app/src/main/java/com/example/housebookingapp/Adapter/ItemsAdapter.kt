package com.example.housebookingapp.Adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.housebookingapp.Activity.DetailActivity
import com.example.housebookingapp.Model.ItemsDomain
import com.example.housebookingapp.databinding.ViewholderItemBinding

class ItemsAdapter(private val items: ArrayList<ItemsDomain>) :
    RecyclerView.Adapter<ItemsAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ViewholderItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ViewholderItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        val context = holder.itemView.context

        with(holder.binding) {
            titleTxt.text = item.title
            priceTxt.text = "$${item.price}"
            bedTxt.text = item.bed.toString()
            bathTxt.text = item.bath.toString()

            // ✅ Handle both local drawable name & URL
            when {
                // If you provided a URL
                item.pickUrl != null -> {
                    Glide.with(context)
                        .load(item.pickUrl)
                        .into(pic)
                }

                // If you provided a drawable name like "item_1"
                item.pickPath != null -> {
                    val resId = context.resources.getIdentifier(
                        item.pickPath,
                        "drawable",
                        context.packageName
                    )
                    if (resId != 0) {
                        Glide.with(context)
                            .load(resId)
                            .into(pic)
                    } else {
                        pic.setImageResource(android.R.color.darker_gray) // fallback
                    }
                }

                else -> {
                    pic.setImageResource(android.R.color.darker_gray) // fallback if nothing found
                }
            }
        }

        holder.itemView.setOnClickListener {
       val intent= Intent(context, DetailActivity::class.java)
            intent.putExtra("object",item)
            context.startActivity(intent)

        }
    }

    override fun getItemCount(): Int = items.size
}
