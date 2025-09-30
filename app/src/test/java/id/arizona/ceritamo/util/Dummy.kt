package id.arizona.ceritamo.util

import id.arizona.ceritamo.models.responses.Story

/**
 * Created by: Muhammad Jafar
 * At: 06.09.25
 * Reach me: 131.powerfull@gmail.com
 */

object Dummy {
    fun story(): List<Story> {
        val items = mutableListOf<Story>()

        for (i in 0..100) {
            val story = Story(
                "story-$i",
                "dicoding",
                "dicoding story desc",
                "https://dicoding-web-img.sgp1.cdn.digitaloceanspaces.com/original/commons/feature-1-kurikulum-global-3.png",
                "2022-10-03T03:48:09.330Z",
                -6.288288288288288,
                106.82289451908555,
            )
            items.add(story)
        }

        return items
    }
}
