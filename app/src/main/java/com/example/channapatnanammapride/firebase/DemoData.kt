package com.example.channapatnanammapride.firebase

import com.example.channapatnanammapride.R
import com.example.channapatnanammapride.models.Artisan
import com.example.channapatnanammapride.models.CatalogToy
import com.example.channapatnanammapride.models.Toy

object DemoData {
    val toys = listOf(
        Toy("102345", "Rocking Horse", "Mahesh Maruti Udoji", "", "Udoji Lac Works"),
        Toy("204816", "Wooden Puzzle", "Lakshmi Narayan", "", "Rangoli Toy Studio"),
        Toy("309572", "Spinning Top", "Prakash Gowda", "", "Hale Mara Crafts"),
        Toy("481206", "Doll Set", "Sowmya Ravi", "", "Namma Lac Workshop"),
        Toy("650921", "Stacking Rings", "Rafiq Ahmed", "", "Karnataka Heritage Toys")
    )

    val artisans = listOf(
        Artisan("a1", "Mahesh Maruti Udoji", "", "Channapatna Town", "Udoji Lac Works", 12.6518, 77.2064),
        Artisan("a2", "Lakshmi Narayan", "", "Near Railway Station", "Rangoli Toy Studio", 12.6501, 77.2086),
        Artisan("a3", "Prakash Gowda", "", "B.M. Road", "Hale Mara Crafts", 12.6546, 77.2034),
        Artisan("a4", "Sowmya Ravi", "", "Kuvempu Nagar", "Namma Lac Workshop", 12.6483, 77.2132),
        Artisan("a5", "Rafiq Ahmed", "", "Ramanagara Road", "Karnataka Heritage Toys", 12.6579, 77.2104)
    )

    val catalog = listOf(
        CatalogToy("Rocking Horse", R.drawable.ic_toy_horse, "A playful ride-on heirloom finished with natural lac colors."),
        CatalogToy("Wooden Puzzle", R.drawable.ic_toy_puzzle, "Hand-turned learning blocks that teach shape, color, and patience."),
        CatalogToy("Spinning Top", R.drawable.ic_toy_top, "A classic Channapatna toy balanced on polished hale wood."),
        CatalogToy("Doll Set", R.drawable.ic_toy_doll, "A bright storytelling set inspired by local festivals and families.")
    )
}
