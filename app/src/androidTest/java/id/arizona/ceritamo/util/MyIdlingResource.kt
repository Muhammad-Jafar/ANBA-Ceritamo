package id.arizona.ceritamo.util

import androidx.test.espresso.IdlingResource
import java.util.concurrent.atomic.AtomicInteger

/**
 * Created by: Muhammad Jafar
 * At: 06.09.25
 * Reach me: 131.powerfull@gmail.com
 */

class MyIdlingResource: IdlingResource {
    private val counter = AtomicInteger(0)
    private var resourceCallback: IdlingResource.ResourceCallback? = null

    override fun getName(): String = "MyIdlingResource"

    override fun isIdleNow(): Boolean = counter.get() == 0

    override fun registerIdleTransitionCallback(callback: IdlingResource.ResourceCallback?) {
        this.resourceCallback = callback
    }

    companion object {
        val instance: MyIdlingResource by lazy { MyIdlingResource() }
    }

}
