package com.example.data

import com.example.model.AuditMetric
import com.example.model.ChannelAudit
import com.example.model.ChannelCategory
import com.example.model.ChannelProfile
import com.example.model.CreatorCommunityChannel
import com.example.model.GrowthMilestone
import com.example.model.GrowthTask
import com.example.model.ViralVideoConcept
import java.util.UUID
import kotlin.random.Random

object GrowthEngine {

    val INITIAL_COMMUNITY_CHANNELS = listOf(
        CreatorCommunityChannel(
            id = "c1",
            name = "Alex Tech & Code",
            handle = "@alex_tech_hub",
            category = ChannelCategory.TECH,
            subscriberCount = 3840,
            videoCount = 42,
            verified = true,
            isPromoted = true,
            recentUploadTitle = "Build Android Apps 10x Faster with AI",
            earnedCoins = 35
        ),
        CreatorCommunityChannel(
            id = "c2",
            name = "Pixel Knight Gaming",
            handle = "@pixelknight_yt",
            category = ChannelCategory.GAMING,
            subscriberCount = 12900,
            videoCount = 115,
            verified = true,
            isPromoted = false,
            recentUploadTitle = "Top 10 Secret Hidden Bosses in 2026",
            earnedCoins = 30
        ),
        CreatorCommunityChannel(
            id = "c3",
            name = "Shorts Masterclass",
            handle = "@viralshortslab",
            category = ChannelCategory.SHORTS,
            subscriberCount = 84500,
            videoCount = 280,
            verified = true,
            isPromoted = true,
            recentUploadTitle = "This 3-Second Sound Effect Exploded My Channel",
            earnedCoins = 45
        ),
        CreatorCommunityChannel(
            id = "c4",
            name = "Sara's Fitness Vault",
            handle = "@sarafit_daily",
            category = ChannelCategory.FITNESS,
            subscriberCount = 6200,
            videoCount = 64,
            verified = false,
            isPromoted = false,
            recentUploadTitle = "15-Min Calisthenics Core Routine for Busy Creators",
            earnedCoins = 25
        ),
        CreatorCommunityChannel(
            id = "c5",
            name = "Crypto & Cash Mindset",
            handle = "@financemind_yt",
            category = ChannelCategory.FINANCE,
            subscriberCount = 19400,
            videoCount = 98,
            verified = true,
            isPromoted = false,
            recentUploadTitle = "How I Made My First $1,000 on YouTube Passive Income",
            earnedCoins = 40
        ),
        CreatorCommunityChannel(
            id = "c6",
            name = "Luna Beats & Lo-Fi",
            handle = "@lunabeats_vibe",
            category = ChannelCategory.MUSIC,
            subscriberCount = 44100,
            videoCount = 150,
            verified = true,
            isPromoted = true,
            recentUploadTitle = "Chill Study & Focus Beats [Deep Flow Session]",
            earnedCoins = 50
        ),
        CreatorCommunityChannel(
            id = "c7",
            name = "Daily Laughs & Skits",
            handle = "@dailylaughs_show",
            category = ChannelCategory.ENTERTAINMENT,
            subscriberCount = 9200,
            videoCount = 88,
            verified = false,
            isPromoted = false,
            recentUploadTitle = "When You Realize You Forgot to Hit Record",
            earnedCoins = 30
        ),
        CreatorCommunityChannel(
            id = "c8",
            name = "Nomad Explorer Diaries",
            handle = "@nomad_diaries",
            category = ChannelCategory.VLOGS,
            subscriberCount = 7800,
            videoCount = 53,
            verified = false,
            isPromoted = false,
            recentUploadTitle = "Living 48 Hours in Tokyo's Most Secret Neighborhood",
            earnedCoins = 35
        )
    )

    val DEFAULT_MILESTONES = listOf(
        GrowthMilestone("m1", "First Spark (100 Subs)", 100, 50, "Unlock Custom Thumbnail Audit", true),
        GrowthMilestone("m2", "Rising Creator (500 Subs)", 500, 100, "Unlock Community Tab Boosts", false),
        GrowthMilestone("m3", "Monetization Ready (1,000 Subs)", 1000, 250, "Unlock VIP Channel Spotlight & Partner Badge", false),
        GrowthMilestone("m4", "Silver Trajectory (5,000 Subs)", 5000, 500, "Unlock 5x Viral Velocity Multiplier", false),
        GrowthMilestone("m5", "Silver Creator Club (10,000 Subs)", 10000, 1000, "Exclusive Algorithm Priority Index", false),
        GrowthMilestone("m6", "Silver Play Button (100,000 Subs)", 100000, 5000, "Hall of Fame Top Ranked Creator", false)
    )

    val DAILY_GROWTH_TASKS = listOf(
        GrowthTask("t1", "Audit Your Channel SEO", 40, "Run a 100-point audit to discover instant quick fixes"),
        GrowthTask("t2", "Discover 3 Creator Channels", 60, "Support fellow creators to earn instant Boost Energy"),
        GrowthTask("t3", "Generate 1 Viral Hook Script", 30, "Create a high-retention 3-second script in Viral Studio"),
        GrowthTask("t4", "Launch a 2x Instant Boost", 50, "Promote your channel into the community discovery feed")
    )

    fun auditChannel(handle: String, name: String, category: ChannelCategory, currentSubs: Long): ChannelAudit {
        val cleanHandle = if (handle.startsWith("@")) handle else "@$handle"
        val seed = cleanHandle.hashCode()
        val random = Random(seed)

        val seoScore = 65 + (random.nextInt(30))
        val hookScore = 58 + (random.nextInt(35))
        val ctrScore = 62 + (random.nextInt(32))
        val retentionScore = 70 + (random.nextInt(26))
        val consistencyScore = 60 + (random.nextInt(35))
        val conversionScore = 64 + (random.nextInt(30))

        val overall = ((seoScore + hookScore + ctrScore + retentionScore + consistencyScore + conversionScore) / 6.0).toInt()
        val potentialSubs = (currentSubs * 0.35 + 250 + random.nextInt(400)).toInt()

        val metrics = listOf(
            AuditMetric(
                "Title & Keyword SEO",
                seoScore,
                if (seoScore >= 80) "Optimal" else "Needs Polish",
                "Place your primary high-search keywords in the first 40 characters of video titles."
            ),
            AuditMetric(
                "3-Second Hook Retention",
                hookScore,
                if (hookScore >= 80) "Strong Retention" else "High Dropoff Risk",
                "Remove long intro logos. Start directly with the climax or curiosity hook."
            ),
            AuditMetric(
                "Thumbnail CTR Potential",
                ctrScore,
                if (ctrScore >= 80) "High Click Magnet" else "Average Visibility",
                "Increase color contrast by 25% and limit thumbnail text to under 4 words."
            ),
            AuditMetric(
                "Viewer-to-Subscriber Conversion",
                conversionScore,
                if (conversionScore >= 80) "High Conversion" else "Low Conversion",
                "Add an interactive 'Subscribe for Part 2' visual popup at the 40% watch mark."
            ),
            AuditMetric(
                "Shorts Algorithmic Velocity",
                retentionScore,
                if (retentionScore >= 80) "Viral Ready" else "Good Foundation",
                "Utilize seamless looping audio tracks to increase average percentage viewed past 100%."
            )
        )

        val instantFixes = listOf(
            "⚡ Add your top niche keyword into your Channel Description within the first 150 characters.",
            "🎯 Replace passive video titles with high-urgency curiosity formulas.",
            "🔥 Pin a high-value comment on your latest 3 videos with a direct channel subscribe link.",
            "✨ Add 3 relevant `#Shorts` and niche hashtags to your video descriptions for algorithm indexing.",
            "🚀 Schedule uploads during peak viewer activity (typically 4:00 PM - 7:00 PM local time)."
        )

        val highTrafficKeywords = when (category) {
            ChannelCategory.GAMING -> listOf("how to get free skins 2026", "secret easter eggs", "best loadout build", "impossible challenge run", "funny moments clip")
            ChannelCategory.TECH -> listOf("best ai tools 2026", "how to code android app", "chatgpt tricks you missed", "laptop buyer guide", "productivity workflow")
            ChannelCategory.SHORTS -> listOf("viral shorts hack", "satisfying loop", "did you know facts", "insane life hacks", "plot twist ending")
            ChannelCategory.FITNESS -> listOf("10 min belly fat burner", "calisthenics progression", "high protein meal prep", "grow muscles fast", "daily stretch routine")
            ChannelCategory.FINANCE -> listOf("passive income 2026", "how to make money online", "investing for beginners", "crypto breakout alert", "save first 10k")
            ChannelCategory.MUSIC -> listOf("lofi hip hop chill beats", "deep focus study music", "relaxing instrumental", "night vibe remix", "sleep meditation sound")
            else -> listOf("how to get 1000 subscribers fast", "youtube algorithm secret 2026", "viral video formula", "youtube growth tips", "increase views instantly")
        }

        val shortsHooks = listOf(
            "\"Stop scrolling! If you create content, you need to hear this right now...\"",
            "\"I tested this viral strategy for 7 days, and what happened was insane...\"",
            "\"99% of people get this completely wrong, here is the secret trick...\"",
            "\"Do NOT upload your next video until you fix these 3 settings...\""
        )

        return ChannelAudit(
            channelHandle = cleanHandle,
            channelName = name.ifBlank { "Creator Channel" },
            overallScore = overall,
            potentialSubscribersMonth = potentialSubs,
            metrics = metrics,
            instantFixes = instantFixes,
            highTrafficKeywords = highTrafficKeywords,
            recommendedShortsHooks = shortsHooks
        )
    }

    fun generateViralConcepts(topicOrNiche: String, category: ChannelCategory): List<ViralVideoConcept> {
        val baseTopic = topicOrNiche.ifBlank { category.displayName }
        return listOf(
            ViralVideoConcept(
                id = UUID.randomUUID().toString(),
                title = "I Tried $baseTopic for 30 Days (The Shocking Result!)",
                viralScore = 96,
                estimatedCtr = 15.4f,
                hookFormula = "Curiosity Gap + Radical Transformation",
                first3SecondsScript = "\"I spent the last 30 days testing everything people said was impossible about $baseTopic... and on day 19, this happened.\"",
                descriptionCta = "If this helped you, hit that Subscribe button! New breakdowns drop every Tuesday. Join 10k+ creators who subscribe today!",
                tags = listOf(baseTopic.lowercase(), "challenge", "results", "guide 2026", "viral tutorial", "step by step"),
                thumbnailConcept = "Split screen: Day 1 (worried face) vs Day 30 (shocked face + green +450% arrow), bold text: 'IT WORKED?!'"
            ),
            ViralVideoConcept(
                id = UUID.randomUUID().toString(),
                title = "5 Fatal $baseTopic Mistakes That Are Ruining Your Growth",
                viralScore = 93,
                estimatedCtr = 13.8f,
                hookFormula = "Loss Aversion + High Urgency",
                first3SecondsScript = "\"If you are still doing this one thing with $baseTopic, you are losing 80% of your potential right now.\"",
                descriptionCta = "Subscribe to level up your channel! Comment below which mistake you were making and I'll reply to everyone.",
                tags = listOf("mistakes to avoid", baseTopic.lowercase(), "how to fix", "algorithm guide", "tips and tricks"),
                thumbnailConcept = "Red 'X' over a common mistake icon, extreme close-up expression, bold text: 'DON'T DO THIS!'"
            ),
            ViralVideoConcept(
                id = UUID.randomUUID().toString(),
                title = "The $baseTopic Secret Nobody Is Telling You in 2026",
                viralScore = 98,
                estimatedCtr = 16.9f,
                hookFormula = "Insider Secret + Authority",
                first3SecondsScript = "\"Top creators won't share this publicly, but this single $baseTopic tweak changed everything.\"",
                descriptionCta = "Subscribe for free weekly insider secrets! Turn on notifications so you never miss an algorithm update.",
                tags = listOf("secret strategy", baseTopic.lowercase(), "masterclass", "growth hack", "2026 guide"),
                thumbnailConcept = "Padlock opening with golden rays, subtle blur in background, text: 'TOP SECRET' with red arrow"
            ),
            ViralVideoConcept(
                id = UUID.randomUUID().toString(),
                title = "From 0 to 10,000 with $baseTopic (Full Blueprint)",
                viralScore = 91,
                estimatedCtr = 12.5f,
                hookFormula = "Zero-to-Hero Roadmap",
                first3SecondsScript = "\"Here is the exact step-by-step roadmap to go from 0 to 10k using $baseTopic without spending a single dime.\"",
                descriptionCta = "Subscribe and leave a comment to get the free Notion checklist linked in the pinned comment!",
                tags = listOf("0 to 10k", "step by step", baseTopic.lowercase(), "blueprint", "monetization"),
                thumbnailConcept = "Clean graphic chart going from 0 -> 10,000, glowing play badge, text: 'ROADMAP 2026'"
            )
        )
    }
}
