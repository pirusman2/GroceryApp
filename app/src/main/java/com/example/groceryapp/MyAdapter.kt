package com.example.groceryapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// itemlist is an arraylist containing element of ItemModel
class MyAdapter (val itemList: ArrayList<ItemModel>): RecyclerView.Adapter<MyAdapter.MyViewHolder>() {
    // the adapter act as the bridge between the datasource
    // and the recyclerView UI components


    inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {


        // create the refrences of each item view in the recycler view which is
        // 1 imageview , and 2 textViews

        var itemImg: ImageView
        var itemTitle: TextView
        var itemDesc: TextView

        init {
            itemImg = itemView.findViewById(R.id.imageView)
            itemTitle = itemView.findViewById(R.id.title_txt)
            itemDesc = itemView.findViewById(R.id.description_txt)
        }
    }


    // RecyclerView calls this method when it needs a fresh empty cell
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {

        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_layout,parent,false)

        return MyViewHolder(v)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        // bind data to the view holder at a specific position
        holder.itemTitle.setText(itemList[position].name)
        holder.itemDesc.setText(itemList[position].desc)
        holder.itemImg.setImageResource(itemList[position].img)

    }

    override fun getItemCount(): Int {
        return itemList.size
    }

}