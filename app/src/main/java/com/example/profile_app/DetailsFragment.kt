package com.example.profile_app

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.profile_app.databinding.FragmentDetailsBinding


class DetailsFragment : Fragment() {

    lateinit var viewBinding: FragmentDetailsBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        viewBinding = FragmentDetailsBinding.inflate(layoutInflater, container, false)
        return viewBinding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val answer = arguments?.getString("answer")
        val Ename = arguments?.getString("Name")
        val Eage = arguments?.getString("age")

        viewBinding.nameD.text = "Name: $Ename"
        viewBinding.ageD.text = "Age: $Eage"
        viewBinding.genderD.text = "Gender: $answer"
        Log.d("DATA_CHECK", arguments.toString())

        viewBinding.backbt.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        viewBinding.confirmButton.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.ContainerFrag, FinalFragment())
                .commit()
        }
    }
    }
