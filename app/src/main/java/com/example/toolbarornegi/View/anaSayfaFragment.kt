package com.example.toolbarornegi.View

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.toolbarornegi.R
import com.example.toolbarornegi.databinding.FragmentAnaSayfaBinding

class anaSayfaFragment : Fragment() {

    private var _binding: FragmentAnaSayfaBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAnaSayfaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.gitProfilButton.setOnClickListener {
            findNavController().navigate(R.id.action_anaSayfaFragment_to_profilFragment)
        }
        binding.buttonDetay2.setOnClickListener {
            findNavController().navigate(R.id.action_anaSayfaFragment_to_detayFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}