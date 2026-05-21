package com.example.profile_app

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.Toast
import com.example.profile_app.databinding.FragmentWelcomeBinding

class WelcomeFragment : Fragment() {

    lateinit var viewBinding: FragmentWelcomeBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        viewBinding = FragmentWelcomeBinding.inflate(layoutInflater, container, false)
        return viewBinding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        viewBinding.NextBtn.setOnClickListener {

            val Ename = viewBinding.Ename.text.toString()
            val Eage = viewBinding.Eage.text.toString()

            val selectedid = viewBinding.radiogroup.checkedRadioButtonId
            val radioButton = view?.findViewById<RadioButton>(selectedid)
            val answer = radioButton?.text.toString()

            if (Ename == null || Eage == null || selectedid == -1){
                Toast.makeText(requireContext(),"Add Detail", Toast.LENGTH_LONG).show()
                return@setOnClickListener // it is used to stop execution and retrun to set on click listner

            }

            val bundle = Bundle() //we have to send data by bundle
            bundle.putString("Name", Ename)
            bundle.putString("age",Eage)
            bundle.putString("answer", answer)

            val fragment = DetailsFragment()
            fragment.arguments = bundle

            parentFragmentManager.beginTransaction()
                .replace(R.id.ContainerFrag, fragment)
                .addToBackStack(null) //When user presses the back button, Android can return to the previous Fragment instead of closing the Activity. with the same state. Android remembers the previous fragment state.
                .commit()
        }

    }



}
