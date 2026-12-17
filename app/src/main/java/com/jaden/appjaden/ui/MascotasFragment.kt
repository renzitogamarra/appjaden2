package com.jaden.appjaden.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.jaden.appjaden.databinding.FragmentMascotasBinding

class MascotasFragment : Fragment() {

    private var _binding: FragmentMascotasBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MascotaViewModel by viewModels()
    private val adapter = MascotaAdapter()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMascotasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvMascotas.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMascotas.adapter = adapter

        viewModel.mascotas.observe(viewLifecycleOwner, Observer { lista ->
            adapter.submitList(lista)
            binding.tvVacio.isVisible = lista.isEmpty()
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
