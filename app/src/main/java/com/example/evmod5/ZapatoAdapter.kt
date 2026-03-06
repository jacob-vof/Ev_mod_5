package com.example.evmod5

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.evmod5.databinding.ZapatosDisenioBinding

class ZapatoAdapter( private val lista : List<Zapato>,
    private val onAgregarClick : (Zapato) -> Unit) //AQUI SE AGREGA LA SELECCIÓN DEL ZAPATO PARA EL SEGUNDO FRAGMENTO

    : RecyclerView.Adapter<ZapatoAdapter.ZapatoViewHolder>()
{
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ZapatoViewHolder {

        val binding = ZapatosDisenioBinding.inflate(LayoutInflater.from(parent.context)
        ,parent,false)
        return ZapatoViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ZapatoViewHolder, position: Int) {
       holder.bind(zapato = lista[position])
    }

    override fun getItemCount(): Int = lista.size

    //Relaciono la vista xml del zapato con el adapter (lo que contiene adentro del Recycler view)
    inner class ZapatoViewHolder(private val binding: ZapatosDisenioBinding)
        : RecyclerView.ViewHolder(binding.root){

        fun bind (zapato: Zapato){

            binding.txtNombre.text = zapato.nombre
            binding.txtPrecio.text = "$${zapato.precio}"

            Glide.with(binding.root.context)
                .load(zapato.imagenUrl)
                .centerCrop()
                .into(binding.imgZapato)


            binding.root.setOnClickListener {
                onAgregarClick(zapato)
            }


        }


        }





}