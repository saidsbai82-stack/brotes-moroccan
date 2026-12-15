package com.example

import com.example.data.curriculum.ArabicAlphabetCatalog
import com.example.data.curriculum.ArabicReadingAndStoriesData
import com.example.data.curriculum.EnglishCurriculumData
import com.example.data.curriculum.FrenchCurriculumData
import com.example.data.curriculum.MathCurriculumGenerator
import com.example.data.curriculum.SpanishCurriculumData
import com.example.data.model.DifficultyLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CurriculumAndMathTest {

    private fun stripArabicDiacritics(input: String): String {
        return input.filter { ch ->
            ch !in '\u064B'..'\u065F' && ch != '\u0670'
        }
    }

    private fun matchesBaseChar(ch: Char, target: Char): Boolean {
        if (ch == target) return true
        if (target == 'أ' && (ch == 'إ' || ch == 'آ' || ch == 'أ' || ch == 'ا')) return true
        return false
    }

    @Test
    fun verifyAll28ArabicLettersAnd252PositionalWords() {
        val letters = ArabicAlphabetCatalog.allLetters
        assertEquals(28, letters.size)

        for (letter in letters) {
            assertTrue("${letter.nameEn} needs >=3 initial words", letter.initialWords.size >= 3)
            assertTrue("${letter.nameEn} needs >=3 medial words", letter.medialWords.size >= 3)
            assertTrue("${letter.nameEn} needs >=3 final words", letter.finalWords.size >= 3)

            for (w in letter.initialWords) {
                val bare = stripArabicDiacritics(w.word)
                assertTrue(
                    "Initial word ${w.word} (${w.meaning}) must start with ${letter.baseChar}",
                    bare.isNotEmpty() && matchesBaseChar(bare.first(), letter.baseChar)
                )
            }
            for (w in letter.medialWords) {
                val bare = stripArabicDiacritics(w.word)
                val midSlice = if (bare.length > 2) bare.substring(1, bare.length - 1) else ""
                assertTrue(
                    "Medial word ${w.word} (${w.meaning}) must contain ${letter.baseChar} in the middle (bare=$bare)",
                    midSlice.any { matchesBaseChar(it, letter.baseChar) }
                )
            }
            for (w in letter.finalWords) {
                val bare = stripArabicDiacritics(w.word)
                assertTrue(
                    "Final word ${w.word} (${w.meaning}) must end with ${letter.baseChar} (bare=$bare)",
                    bare.isNotEmpty() && matchesBaseChar(bare.last(), letter.baseChar)
                )
            }
        }
    }

    @Test
    fun verify16ReadingTextsPerLanguage() {
        assertTrue(ArabicReadingAndStoriesData.readingTexts.size >= 16)
        assertTrue(FrenchCurriculumData.readingTexts.size >= 16)
        assertTrue(SpanishCurriculumData.readingTexts.size >= 16)
        assertTrue(EnglishCurriculumData.readingTexts.size >= 16)
        assertTrue(ArabicReadingAndStoriesData.stories.size >= 8)
    }

    @Test
    fun verifyGeneratedMathAnswers() {
        for (diff in DifficultyLevel.entries) {
            repeat(25) {
                val addNoCarry = MathCurriculumGenerator.generateAdditionExercise(diff, withCarry = false)
                assertEquals(addNoCarry.a + addNoCarry.b, addNoCarry.correctAnswer)
                assertTrue(addNoCarry.correctAnswer in addNoCarry.options)

                val addCarry = MathCurriculumGenerator.generateAdditionExercise(diff, withCarry = true)
                assertEquals(addCarry.a + addCarry.b, addCarry.correctAnswer)
                assertTrue(addCarry.correctAnswer in addCarry.options)

                val subNoBorrow = MathCurriculumGenerator.generateSubtractionExercise(diff, withBorrow = false)
                assertEquals(subNoBorrow.a - subNoBorrow.b, subNoBorrow.correctAnswer)
                assertTrue(subNoBorrow.correctAnswer >= 0)
                assertTrue(subNoBorrow.correctAnswer in subNoBorrow.options)

                val subBorrow = MathCurriculumGenerator.generateSubtractionExercise(diff, withBorrow = true)
                assertEquals(subBorrow.a - subBorrow.b, subBorrow.correctAnswer)
                assertTrue(subBorrow.correctAnswer >= 0)
                assertTrue(subBorrow.correctAnswer in subBorrow.options)

                val wp = MathCurriculumGenerator.generateWordProblem(diff)
                val expected = if (wp.operator == "+") wp.a + wp.b else wp.a - wp.b
                assertEquals(expected, wp.correctAnswer)
                assertTrue(wp.correctAnswer in wp.options)
            }
        }
    }
}
