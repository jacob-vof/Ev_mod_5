package com.example.evmod5

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.evmod5.databinding.ItemCarritoBinding

class CarritoAdapter(private val lista :List<Zapato>):
RecyclerView.Adapter<CarritoAdapter.CarritoViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CarritoViewHolder {


        val binding = ItemCarritoBinding.inflate(LayoutInflater.from(parent.context)
        ,parent, false)
        return CarritoViewHolder(binding)

    }

    override fun onBindViewHolder(
        holder: CarritoViewHolder, position: Int
    ) {
        holder.bind(zapato = lista[position])

    }

    override fun getItemCount(): Int = lista.size


    inner class CarritoViewHolder(private val binding: ItemCarritoBinding)
        : RecyclerView.ViewHolder(binding.root){

        fun bind(zapato: Zapato){

            binding.txtNombreCarrito.text = zapato.nombre
            binding.txtPrecioCarrito.text = "$${zapato.precio}"


        }



        }










}