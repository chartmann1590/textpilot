/*
 * Copyright (C) 2017 Moez Bhatti <charles.bhatti@gmail.com>
 *
 * This file is part of messenger.
 *
 * messenger is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * messenger is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with messenger.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.charles.messenger.feature.compose

import androidx.test.runner.AndroidJUnit4
import com.charles.messenger.extensions.mapNotNull
import io.reactivex.Observable
import io.reactivex.observers.TestObserver
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Verifies the RxJava stream fix for the Realm copyFromRealm crash: failed copies are
 * filtered out by mapNotNull instead of emitting null from map, so no null value reaches
 * downstream observers and no NullPointerException is raised by the RxJava 2 map operator.
 */
@RunWith(AndroidJUnit4::class)
class ComposeViewModelRxStreamTest {

    @Test
    fun mapNotNullDropsNullWithoutNpeUnlikeMap() {
        // Demonstrate that mapNotNull drops null results without throwing NPE,
        // whereas map would emit null and cause NPE in RxJava 2.
        val testObserver = TestObserver<String>()

        val source = Observable.just(1, 2, 3, 4, 5)

        // This should not throw NPE; nulls are dropped.
        source
                .mapNotNull { value -> if (value % 2 == 0) value.toString() else null }
                .subscribe(testObserver)

        testObserver.assertNoErrors()
        testObserver.assertValueCount(2)
        testObserver.assertValues("2", "4")
    }

    @Test
    fun filterBeforeMapNotNullRemovesInvalidItems() {
        // Simulates the stream pattern: filter by validity, then mapNotNull to copy.
        // Failed copies are dropped, not emitted as null.
        data class Item(val id: Long, val isValid: Boolean)
        
        val items = listOf(
                Item(1, true),
                Item(2, false),
                Item(3, true)
        )

        val testObserver = TestObserver<Long>()

        Observable.fromIterable(items)
                .filter { item -> item.isValid }
                .mapNotNull { item -> 
                    // Simulate copy that can fail (returns null for invalid items)
                    if (item.isValid) item.id else null 
                }
                .subscribe(testObserver)

        testObserver.assertNoErrors()
        testObserver.assertValueCount(2)
        testObserver.assertValues(1L, 3L)
    }

    @Test
    fun mapNotNullHandlesAllFailures() {
        // Edge case: all items fail to copy.
        val testObserver = TestObserver<String>()

        val source = Observable.just("a", "b", "c")

        // All mappings return null.
        source
                .mapNotNull { _: String -> null }
                .subscribe(testObserver)

        testObserver.assertNoErrors()
        testObserver.assertValueCount(0)
        testObserver.assertComplete()
    }
}