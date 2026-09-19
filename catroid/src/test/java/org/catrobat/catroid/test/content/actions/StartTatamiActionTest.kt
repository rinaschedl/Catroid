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

import io.mockk.verify
import org.catrobat.catroid.content.Look
import org.catrobat.catroid.content.Sprite
import org.catrobat.catroid.embroidery.EmbroideryPatternManager
import org.catrobat.catroid.embroidery.StitchCommand
import org.catrobat.catroid.stage.StageActivity
import org.catrobat.catroid.stage.StageListener
import org.catrobat.catroid.test.StaticSingletonInitializer.Companion.initializeStaticSingletonMethods
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito

class StartTatamiAction {
    private lateinit var sprite: Sprite
    private var spriteLook: Look? = null
    private var embroideryPatternManager: EmbroideryPatternManager? = null

    @Before
    fun setUp() {
        initializeStaticSingletonMethods()
        sprite = Mockito.mock<Sprite>(Sprite::class.java)
        spriteLook = Mockito.mock<Look?>(Look::class.java)
        sprite.look = spriteLook
        embroideryPatternManager =
            Mockito.mock<EmbroideryPatternManager?>(EmbroideryPatternManager::class.java)
        StageActivity.stageListener = Mockito.mock<StageListener?>(StageListener::class.java)
        StageActivity.stageListener.embroideryPatternManager = embroideryPatternManager
    }

    @Test
    fun testStartTatamiActionAddsStartPoint() {
        val action = StartTatamiAction()
        action.setSprite(sprite)
        action.begin()
        verify(sprite.startTatami).activateTatamiStitching(sprite)
        val commandCaptor = argumentCaptor<StitchCommand>()
        verify(embroideryPatternManager).addStitchCommand(commandCaptor)

    }
}
