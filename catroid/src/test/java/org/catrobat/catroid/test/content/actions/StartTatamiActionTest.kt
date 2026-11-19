/*
 * Catroid: An on-device visual programming system for Android devices
 * Copyright (C) 2010-2026 The Catrobat Team
 * (<http://developer.catrobat.org/credits>)
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * An additional term exception under section 7 of the GNU Affero
 * General Public License, version 3, is available at
 * http://developer.catrobat.org/license_additional_term
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package org.catrobat.catroid.test.content.actions


import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import org.catrobat.catroid.content.Look
import org.catrobat.catroid.content.Sprite
import org.catrobat.catroid.embroidery.EmbroideryPatternManager
import org.catrobat.catroid.formulaeditor.Formula

import org.junit.Before
import org.junit.Test
import org.mockito.Mockito

class StartTatamiActionTest {
    private lateinit var sprite: Sprite
    private var spriteLook: Look? = null
    private var embroideryPatternManager: EmbroideryPatternManager? = null

    @Before
    fun setUp() {
        sprite = Sprite("TestSprite")
        sprite.resetSprite()

        spriteLook = Mockito.mock((Look::class.java))
        sprite.look = spriteLook
    }

    @Test
    fun testIsEmptyAtStart() {
        val tatamiContour = sprite.tatamiContour
        val coordinates = tatamiContour.getCoordinates()
        assertTrue(coordinates.isEmpty())
    }

    @Test
    fun testStartTatamiContour() {
        sprite.actionFactory.createStartTatamiContourAction(sprite).act(1f)

        val tatamiContour = sprite.tatamiContour
        val isRunning = tatamiContour.getIsRunningStatus()
        assertTrue(isRunning)
    }

    @Test
    fun testStartTatamiContourHasCoordinates() {
        sprite.actionFactory.createStartTatamiContourAction(sprite).act(1f)

        val tatamiContour = sprite.tatamiContour
        val coordinates = tatamiContour.getCoordinates()
        assertTrue(coordinates.isNotEmpty())
    }

    @Test
    fun testStartTatamiContourHasStartCoordinates() {
        sprite.actionFactory.createStartTatamiContourAction(sprite).act(1f)

        val tatamiContour = sprite.tatamiContour
        val coordinates = tatamiContour.getCoordinates()
        val currentSpriteCoordinates = Pair(
            sprite.look.xInUserInterfaceDimensionUnit,
            sprite.look.yInUserInterfaceDimensionUnit
        )
        assertTrue(coordinates.size == 1)
        assertTrue(coordinates[0].first == currentSpriteCoordinates.first)
        assertTrue(coordinates[0].second == currentSpriteCoordinates.second)
    }

    @Test
    fun testSimpleMovementHorizontal() {
        sprite.actionFactory.createStartTatamiContourAction(sprite).act(1f)
        sprite.actionFactory.createChangeXByNAction(
            sprite,
            SequenceAction(),
            Formula(100)
        ).act(1f)

        val tatamiContour = sprite.tatamiContour
        val coordinates = tatamiContour.getCoordinates()
        val currentSpriteCoordinatesX = spriteLook!!.xInUserInterfaceDimensionUnit

        assertEquals(100.0f, coordinates[1].first, 0.0f)
    }
}
