package com.example.hw1

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.hw1.databinding.ItemHomeBinding

class AnimalAdapter(
    private val animalList: ArrayList<Animal>
): RecyclerView.Adapter<AnimalAdapter.ViewHolder>() {
    class ViewHolder(private val binding: ItemHomeBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(animal: Animal) {
            binding.txtTitle.text = animal.title
            Glide.with(binding.ivAnimal).load(animal.image)
        }
    }
        override fun onCreateViewHolder(
            parent: ViewGroup,
            viewType: Int
        ): ViewHolder {
            return ViewHolder(
                ItemHomeBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        }
        override fun onBindViewHolder(
            holder: ViewHolder,
            position: Int
        ) {
            holder.bind(animalList[position])
        }
        override fun getItemCount(): Int {
           return animalList.size
        }
    }
