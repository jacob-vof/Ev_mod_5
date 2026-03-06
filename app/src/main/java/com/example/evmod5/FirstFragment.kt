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

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null


    private val binding get() = _binding!!

    private lateinit var adapter: ZapatoAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.recyclerZapato.layoutManager= LinearLayoutManager(requireContext())


        val listaZapato = obtenerListaZapato()


        adapter = ZapatoAdapter(listaZapato){

            zapatoSeleccionado ->
              //Hago una variable para señalar el segundo fragmento
            val secondFragment = SecondFragment()
             //Guardo el zapato seleccionado con bundle parceleado
            val bundle = Bundle()
            bundle.putParcelable("zapato",zapatoSeleccionado)
            //Le paso la información al segundo fragmento mediante arguments
            secondFragment.arguments = bundle

            //se comienza la transacción mediante parentfragmentmanage

            parentFragmentManager.beginTransaction()
                .replace(R.id.nav_host_fragment_content_main,secondFragment)
                .addToBackStack(null)
                .commit()

        }
        binding.recyclerZapato.adapter = adapter

       val thirdFragment = ThirdFragment()

        binding.btnIrCarrito.setOnClickListener { parentFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment_content_main, thirdFragment)
            .addToBackStack(null)
            .commit()}



    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


    fun obtenerListaZapato() : List<Zapato>{
    return listOf(

        Zapato("Zapato de montañista", 10.99, "https://www.pz.cl/94556-thickbox_default/zapato-de-seguridad-unisex.jpg" ),
        Zapato("Zapato de charol",20.99,"https://www.16hrs.cl/167223-home_default/zapato-mujer-charol.jpg"),
        Zapato("Zapato urbano", 12.99,"https://blackbison.co/cdn/shop/files/Black-Bison-En-Blanco-SNK_701_Londres_Verde_1.jpg?v=1744299836&width=2048"),
        Zapato("Runner", 15.99, "https://cdn.pixabay.com/photo/2016/11/18/22/29/footwear-1837170_640.jpg"),
        Zapato("Zapato artesanal", 30.99, "https://cdn.pixabay.com/photo/2014/01/22/19/38/boot-250012_640.jpg"),
        Zapato("Zapato formal hombre", 70.99, "https://albasini.cl/wp-content/uploads/2026/02/product_image_59969.png"),
        Zapato("Zapato formal dama", 40.99, "https://rimage.ripley.cl/home.ripley/Attachment/MKP/7716/MPM10000290877/imagen2-3.jpeg")


    )
    }

}