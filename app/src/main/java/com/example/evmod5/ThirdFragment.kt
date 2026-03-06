package com.example.evmod5
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.replace
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.evmod5.databinding.FragmentFirstBinding
import com.example.evmod5.databinding.FragmentThirdBinding


class ThirdFragment : Fragment() {



    private var _binding: FragmentThirdBinding? = null


    private val binding get() = _binding!!

    private lateinit var adapter: CarritoAdapter

    override fun onCreateView( inflater: LayoutInflater, container: ViewGroup?
    ,savedInstanceState: Bundle?): View
    { _binding = FragmentThirdBinding.inflate(inflater,container,false)
        return binding.root

    }

    override fun onViewCreated (view: View,savedInstanceState: Bundle?){
        super.onViewCreated (view,savedInstanceState)
        binding.recyclerCarrito.layoutManager = LinearLayoutManager(requireContext())



        adapter = CarritoAdapter(Carrito.listaCarrito)

        binding.recyclerCarrito.adapter = adapter

        val totalItem = Carrito.listaCarrito.size
        val totalCompra = Carrito.listaCarrito.sumOf { it.precio }


        binding.txtTotalArticulos.text = "Total de articulos $totalItem"
        binding.txtTotalPrecio.text = "Total compra $$totalCompra"

        binding.btnVolverCarrito.setOnClickListener { parentFragmentManager.popBackStack() }




    }

    override fun onDestroyView(){

        super.onDestroyView()
        _binding = null


    }







    }





