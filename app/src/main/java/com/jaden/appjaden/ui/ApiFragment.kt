package com.jaden.appjaden.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.jaden.appjaden.databinding.FragmentApiBinding

class ApiFragment : Fragment() {

    private var _binding: FragmentApiBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ProductViewModel by activityViewModels()
    private val adapter = ProductAdapter()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentApiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvProducts.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProducts.adapter = adapter

        viewModel.products.observe(viewLifecycleOwner, Observer { lista ->
            adapter.submitList(lista)
        })
        viewModel.loading.observe(viewLifecycleOwner, Observer { cargando ->
            binding.progressBar.isVisible = cargando
        })
        viewModel.error.observe(viewLifecycleOwner, Observer { mensaje ->
            binding.tvError.isVisible = mensaje != null
            binding.tvError.text = mensaje
        })

        viewModel.cargarProductos()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
