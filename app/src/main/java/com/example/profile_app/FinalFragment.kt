package com.example.profile_app

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.profile_app.databinding.FragmentFinalBinding

class FinalFragment : Fragment() {

    lateinit var viewBinding: FragmentFinalBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        viewBinding= FragmentFinalBinding.inflate(layoutInflater, container, false)
        return viewBinding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewBinding.Goto.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.ContainerFrag, WelcomeFragment())
                .commit()
        }
    }

}
