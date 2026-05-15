package com.example.nammaskill.genai

import com.example.nammaskill.model.Course

object GenAIHelper {

    fun recommendCourse(userInterest: String, courses: List<Course>): Course {
        return courses.firstOrNull {
            it.trade.contains(userInterest, ignoreCase = true) ||
            it.title.contains(userInterest, ignoreCase = true)
        } ?: courses.first()
    }

    fun generateCandidateSummary(
        name: String,
        education: String,
        interest: String,
        course: Course
    ): String {
        return """
            Candidate Summary:
            Name: $name
            Education: $education
            Interested Trade: $interest
            Applied Course: ${course.title}
            Preferred Center: ${course.center}
            Eligibility Match: ${course.eligibility}
            Job Guarantee: ${if (course.jobGuarantee) "Available" else "Not Confirmed"}
        """.trimIndent()
    }

    fun chatbotReply(message: String): String {
        return when {
            message.contains("course", ignoreCase = true) ->
                "You can use Course Finder to search by trade, duration, and eligibility."
            message.contains("apply", ignoreCase = true) ->
                "Tap the Apply button to send your basic profile to the training center."
            message.contains("center", ignoreCase = true) ->
                "Use Center Map to find the nearest government skill center."
            else ->
                "I can help you find courses, training centers, eligibility, and application steps."
        }
    }
}
