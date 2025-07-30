package com.example.hw1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.hw1.databinding.FragmentHomeBinding

class homeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private var animalList = arrayListOf<Animal>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        // Inflate the layout for this fragment
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadData()
        initiaLize()
    }
    private fun loadData() {
        animalList.add(
            Animal(
                title = "Dog",
                image = "https://hips.hearstapps.com/hmg-prod/images/dog-puppy-on-garden-royalty-free-image-1586966191.jpg?crop=0.752xw:1.00xh;0.175xw,0&resize=1200:*",

                )
        )
        animalList.add(
            Animal(
                title = "Cat",
                image = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4d/Cat_November_2010-1a.jpg/960px-Cat_November_2010-1a.jpg",
            )
        )
        animalList.add(
            Animal(
                title = "Bird",
                image = "https://i0.wp.com/www.blog.catandturtle.net/wp-content/uploads/2013/04/201304129_copyrightJessYarnell.jpg?resize=500%2C333",
            )
        )
        animalList.add(
            Animal(
                title = "Cow",
                image = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8c/Cow_%28Fleckvieh_breed%29_Oeschinensee_Slaunger_2009-07-07.jpg/1200px-Cow_%28Fleckvieh_breed%29_Oeschinensee_Slaunger_2009-07-07.jpg",
            )
        )
        animalList.add(
            Animal(
                title = "Mouse",
                image = "https://img.lb.wbmdstatic.com/vim/live/webmd/consumer_assets/site_images/article_thumbnails/BigBead/what_to_know_about_house_mice_bigbead/1800x1200_getty_rf_what_to_know_about_house_mice_bigbead.jpg",
            )
        )
        animalList.add(
            Animal(
                title = "Horse",
                image = "https://yumove.co.uk/cdn/shop/articles/custom_resized_f30ef82c-c32b-4b5f-aab2-7ae103e9c7cf.jpg?v=1742568467&width=1240",
            )
        )
        animalList.add(
            Animal(
                title = "lion",
                image = "https://images.squarespace-cdn.com/content/v1/5b061f0e0dbda31446baccc0/1527893082224-1QNG73UB18IXT2MF3XNV/image-asset.jpeg?format=2500w",
            )
        )
     }
    private fun initiaLize(){
        val animalAdapter  = AnimalAdapter(animalList)
        binding.rvHome.adapter = animalAdapter
    }
}