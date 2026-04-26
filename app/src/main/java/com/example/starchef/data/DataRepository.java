package com.example.starchef.data;

import com.example.starchef.R;
import com.example.starchef.model.ChefItem;
import com.example.starchef.model.CollectionItem;
import com.example.starchef.model.VideoItem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataRepository {

    // ====== TOP CHEFS ======
    public static List<ChefItem> getTopChefs() {
        List<ChefItem> list = new ArrayList<>();
        list.add(new ChefItem("Gordon Ramsay", R.drawable.chef_gordon));
        list.add(new ChefItem("Jamie Oliver", R.drawable.chef_jamie));
        list.add(new ChefItem("Nick DiGiovanni", R.drawable.chef_nick));
        list.add(new ChefItem("Joshua Weissman", R.drawable.chef_joshua));
        return list;
    }

    // ====== TRENDING VIDEOS (aap ke 5 chefs links wale) ======
    public static List<VideoItem> getTrendingVideos() {
        List<VideoItem> list = new ArrayList<>();

        list.add(new VideoItem(
                "Gordon Ramsay Special",
                "Gordon Ramsay",
                "https://youtu.be/VDj8Hn57arQ?si=Sb1YnccTg-9zrxZA",
                R.drawable.dish_gordon_wellington
        ));

        list.add(new VideoItem(
                "Jamie Oliver Recipe",
                "Jamie Oliver",
                "https://youtu.be/gcfae0bjhTs?si=iHqCJXaOsEbirnog",
                R.drawable.dish_jamie_roast_chicken
        ));

        list.add(new VideoItem(
                "Nick DiGiovanni Recipe 1",
                "Nick DiGiovanni",
                "https://youtu.be/TBL74Wsfbig?si=cMgRV50cpAa8mgk3",
                R.drawable.dish_nick_dessert
        ));

        list.add(new VideoItem(
                "Joshua Weissman Recipe",
                "Joshua Weissman",
                "https://youtu.be/AJiGaXRsFNU?si=Xj12cyZeH-7_ran8",
                R.drawable.dish_joshua_burger
        ));

        list.add(new VideoItem(
                "Nick DiGiovanni Recipe 2",
                "Nick DiGiovanni",
                "https://youtu.be/RWdSzFvI7Cw?si=BfxypoSjgPRqMxGV",
                R.drawable.dish_nick_pasta
        ));

        return list;
    }

    // ====== COLLECTIONS (20 items) ======
    public static List<CollectionItem> getCollections() {
        List<CollectionItem> list = new ArrayList<>();

        // 20 YouTube links (aap ne diye)
        String[] urls = new String[]{
                "https://www.youtube.com/watch?v=trI0D-Lzn_U",
                "https://www.youtube.com/watch?v=zXv8Kvn7oBQ",
                "https://www.youtube.com/watch?v=6gLB3YHOOUg",
                "https://www.youtube.com/watch?v=DY8RV523J1U",
                "https://www.youtube.com/watch?v=XskhZMswCpY",
                "https://www.youtube.com/watch?v=xAxxE9TTZjU",
                "https://www.youtube.com/watch?v=UwTfQJ65nP4",
                "https://www.youtube.com/watch?v=6rSAjOJYf34",
                "https://www.youtube.com/watch?v=DWgDvBp8BwY",
                "https://www.youtube.com/watch?v=u5vSHTW1UP8",
                "https://www.youtube.com/watch?v=NYHhDQBz4ZE",
                "https://www.youtube.com/watch?v=mzDCuS2l_qI",
                "https://www.youtube.com/watch?v=Y39WG5ykX2Y",
                "https://www.youtube.com/watch?v=Q8iTjyT7FOU",
                "https://www.youtube.com/watch?v=JBxT8NVGgvg",
                "https://www.youtube.com/watch?v=cu_WdfBsS4I",
                "https://www.youtube.com/watch?v=iBuyL03yNSw",
                "https://www.youtube.com/watch?v=Lw-kuSmPrTA",
                "https://www.youtube.com/watch?v=AWYruBOCndA",
                "https://www.youtube.com/watch?v=B7jxnNjIXHY"
        };

        // Steps template (fast demo – har item me 6-7 steps)
        List<String> basicSteps = Arrays.asList(
                "Ingredients collect karein (as per recipe).",
                "Sabzi/Chicken/Meat ko wash karke prep karein.",
                "Pan garam karke oil add karein.",
                "Masalay add karke 1–2 min bhunain.",
                "Main ingredient add karke medium heat par cook karein.",
                "Taste adjust (salt/spice/lemon).",
                "Serve hot and garnish."
        );

        // --- SAME CODE, ONLY DRAWABLES REPLACED ACCORDING TO YOUR 20 IMAGES LIST ---
        list.add(new CollectionItem("c01", "Healthy Protein", "15 Recipes • High Protein", R.drawable.thumb_super_easy_fast, urls[0], basicSteps));
        list.add(new CollectionItem("c02", "Dessert Favorites", "10 Recipes • Winter Dessert", R.drawable.thumb_till_halwa, urls[1], basicSteps));
        list.add(new CollectionItem("c03", "Quick Snacks", "12 Recipes • Fast & Easy", R.drawable.thumb_new_dinner_recipe, urls[2], basicSteps));
        list.add(new CollectionItem("c04", "Date Night Dinners", "15 Recipes • Special Meals", R.drawable.thumb_pakistani_special_10, urls[3], basicSteps));
        list.add(new CollectionItem("c05", "Summer Refreshment", "10 Recipes • Cool & Fresh", R.drawable.thumb_everyday_sabzi, urls[4], basicSteps));
        list.add(new CollectionItem("c06", "Vegetarian Delights", "10 Recipes • Veg Meals", R.drawable.thumb_iftar_6_popular, urls[5], basicSteps));

        list.add(new CollectionItem("c07", "Italian Classics", "Pasta • Pizza • More", R.drawable.thumb_bakra_eid_dawat, urls[6], basicSteps));
        list.add(new CollectionItem("c08", "Street Food", "Spicy • Crispy • Fun", R.drawable.thumb_creamy_tawa_chicken, urls[7], basicSteps));
        list.add(new CollectionItem("c09", "BBQ & Grill", "Smoky • Juicy • BBQ", R.drawable.thumb_lab_e_shireen, urls[8], basicSteps));
        list.add(new CollectionItem("c10", "Breakfast Power", "Energy • Healthy Start", R.drawable.thumb_kolkata_chicken_biryani, urls[9], basicSteps));
        list.add(new CollectionItem("c11", "Soup Comfort", "Warm • Cozy • Light", R.drawable.thumb_family_dinners_20, urls[10], basicSteps));
        list.add(new CollectionItem("c12", "Seafood", "Fish • Prawns • More", R.drawable.thumb_gordon_20_min, urls[11], basicSteps));

        list.add(new CollectionItem("c13", "Pasta Nights", "Creamy • Cheesy • Fast", R.drawable.thumb_today_viral_recipe, urls[12], basicSteps));
        list.add(new CollectionItem("c14", "Keto / Low Carb", "Low Carb • Healthy", R.drawable.thumb_25_recipes_2025, urls[13], basicSteps));
        list.add(new CollectionItem("c15", "Baking Basics", "Cakes • Cookies • Bread", R.drawable.thumb_top10_popular, urls[14], basicSteps));
        list.add(new CollectionItem("c16", "Chef’s Specials", "Top Picks • Signature", R.drawable.thumb_tasty_highest_rated, urls[15], basicSteps));
        list.add(new CollectionItem("c17", "Lunch Box", "Quick • Packable", R.drawable.thumb_heads_legs_fry, urls[16], basicSteps));
        list.add(new CollectionItem("c18", "Party Bites", "Snacks • Finger Food", R.drawable.thumb_global_cooking, urls[17], basicSteps));
        list.add(new CollectionItem("c19", "Spicy & Hot", "Chilli • Masala • Heat", R.drawable.thumb_easy_special_dish, urls[18], basicSteps));
        list.add(new CollectionItem("c20", "Healthy Bowls", "Balanced • Fresh", R.drawable.thumb_homemade_ideas, urls[19], basicSteps));

        return list;
    }

    // ====== Get single collection by id ======
    public static CollectionItem getCollectionById(String id) {
        for (CollectionItem c : getCollections()) {
            if (c.id.equals(id)) return c;
        }
        return null;
    }
}
