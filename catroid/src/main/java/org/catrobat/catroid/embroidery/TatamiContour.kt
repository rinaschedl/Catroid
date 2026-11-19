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

package org.catrobat.catroid.embroidery

import org.catrobat.catroid.content.Sprite

class TatamiContour(private var sprite: Sprite) {

    private val coordinates: MutableList<Pair<Float, Float>> = mutableListOf()
    private var isRunning: Boolean = false

    fun update() {
        if (isRunning) {
            val currentX: Int = sprite.look.xInUserInterfaceDimensionUnit.toInt()
            val currentY: Int = sprite.look.yInUserInterfaceDimensionUnit.toInt()
            coordinates.add(Pair(currentX.toFloat(), currentY.toFloat()))
        }
    }

    fun reset() {
        isRunning = false
        coordinates.clear()
    }

    fun start() {
        isRunning = true
    }

    fun getCoordinates(): List<Pair<Float, Float>> {
        return coordinates
    }

    fun getIsRunningStatus(): Boolean {
        return isRunning
    }

    fun setSprit(sprite: Sprite) {
        this.sprite = sprite
    }
}