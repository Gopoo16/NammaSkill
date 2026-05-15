package com.example.nammaskill.data

import com.example.nammaskill.model.Course

object CourseRepository {
    val courses = listOf(
        Course(
            id = 1,
            title = "Mobile Repair Technician",
            trade = "Electronics",
            duration = "Short Term - 3 Months",
            center = "Govt Skill Center, Bagalkot",
            eligibility = "SSLC / PUC",
            jobGuarantee = true
        ),
        Course(
            id = 2,
            title = "Electrician Training",
            trade = "Electrical",
            duration = "Long Term - 6 Months",
            center = "District Skill Center",
            eligibility = "SSLC Pass",
            jobGuarantee = true
        ),
        Course(
            id = 3,
            title = "Tailoring and Sewing",
            trade = "Garments",
            duration = "Short Term - 2 Months",
            center = "Women Skill Center",
            eligibility = "Basic reading skills",
            jobGuarantee = false
        ),
        Course(
            id = 4,
            title = "Basic Coding Course",
            trade = "IT/Software",
            duration = "Long Term - 6 Months",
            center = "Digital Skill Center",
            eligibility = "PUC / Degree",
            jobGuarantee = true
        ),
        Course(
            id = 5,
            title = "Welding & Fabrication",
            trade = "Mechanical",
            duration = "Short Term - 3 Months",
            center = "Industrial Training Center",
            eligibility = "8th Std Pass",
            jobGuarantee = true
        ),
        Course(
            id = 6,
            title = "Plumbing Excellence",
            trade = "Construction",
            duration = "Short Term - 1 Month",
            center = "Local Skill Hub",
            eligibility = "No formal education required",
            jobGuarantee = true
        ),
        Course(
            id = 7,
            title = "Computer Hardware",
            trade = "IT/Hardware",
            duration = "Long Term - 6 Months",
            center = "Digital Skill Center",
            eligibility = "SSLC / PUC",
            jobGuarantee = true
        )
    )
}
