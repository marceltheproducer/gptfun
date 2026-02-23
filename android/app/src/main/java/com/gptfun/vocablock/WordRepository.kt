package com.gptfun.vocablock

import android.content.Context

object WordRepository {

    private const val PREFS_NAME = "vocablock_prefs"
    private const val KEY_INDEX = "word_index"

    // Words are a mix of:
    // - Genuinely usable, beautiful English words (majority)
    // - A handful of whimsical/archaic ones that are still understandable from context
    private val words = listOf(
        VocabWord(
            word = "Petrichor",
            pronunciation = "/PET·ri·kor/",
            partOfSpeech = "noun",
            definition = "The pleasant, earthy smell that arises when rain falls on dry ground.",
            example = "She stepped outside and breathed in the petrichor after the first storm of the season."
        ),
        VocabWord(
            word = "Ephemeral",
            pronunciation = "/ih·FEM·er·ul/",
            partOfSpeech = "adjective",
            definition = "Lasting for only a very short time; transitory.",
            example = "The cherry blossoms were ephemeral — gone within a week."
        ),
        VocabWord(
            word = "Serendipity",
            pronunciation = "/ser·en·DIP·uh·tee/",
            partOfSpeech = "noun",
            definition = "The occurrence of fortunate events by happy accident; stumbling into something wonderful.",
            example = "By pure serendipity, she found her favorite book at a garage sale."
        ),
        VocabWord(
            word = "Mellifluous",
            pronunciation = "/muh·LIF·loo·us/",
            partOfSpeech = "adjective",
            definition = "Having a pleasantly smooth, rich, flowing sound.",
            example = "The mellifluous voice of the narrator made even the credits worth listening to."
        ),
        VocabWord(
            word = "Insouciant",
            pronunciation = "/in·SOO·see·unt/",
            partOfSpeech = "adjective",
            definition = "Casually calm and carefree; showing a breezy lack of concern.",
            example = "He gave an insouciant shrug and ordered another coffee."
        ),
        VocabWord(
            word = "Quixotic",
            pronunciation = "/kwik·SOT·ik/",
            partOfSpeech = "adjective",
            definition = "Exceedingly idealistic; chasing noble but impractical goals.",
            example = "Her quixotic plan to open a bookshop on a boat somehow worked."
        ),
        VocabWord(
            word = "Halcyon",
            pronunciation = "/HAL·see·on/",
            partOfSpeech = "adjective",
            definition = "Idyllically happy, peaceful, and golden — usually referring to a remembered past.",
            example = "Those halcyon summers felt endless at the time."
        ),
        VocabWord(
            word = "Zephyr",
            pronunciation = "/ZEF·er/",
            partOfSpeech = "noun",
            definition = "A soft, gentle breeze; anything airy, light, or insubstantial.",
            example = "A zephyr stirred the curtains and carried in the smell of jasmine."
        ),
        VocabWord(
            word = "Flummox",
            pronunciation = "/FLUM·uks/",
            partOfSpeech = "verb",
            definition = "To bewilder or perplex someone completely.",
            example = "The final clue in the puzzle utterly flummoxed her."
        ),
        VocabWord(
            word = "Kerfuffle",
            pronunciation = "/ker·FUF·ul/",
            partOfSpeech = "noun",
            definition = "A commotion or fuss, especially one caused by conflicting views.",
            example = "The seating chart caused an unexpected kerfuffle at the reception."
        ),
        VocabWord(
            word = "Sanguine",
            pronunciation = "/SAN·gwin/",
            partOfSpeech = "adjective",
            definition = "Optimistic or positive, especially in a difficult situation.",
            example = "Despite the delays, she remained sanguine about the project."
        ),
        VocabWord(
            word = "Languid",
            pronunciation = "/LANG·gwid/",
            partOfSpeech = "adjective",
            definition = "Pleasantly drowsy and relaxed; moving or speaking with unhurried ease.",
            example = "They spent a languid Sunday reading and barely speaking."
        ),
        VocabWord(
            word = "Wistful",
            pronunciation = "/WIST·ful/",
            partOfSpeech = "adjective",
            definition = "Feeling a gentle, melancholy longing for something past or out of reach.",
            example = "She gave the old photo a wistful look before packing it away."
        ),
        VocabWord(
            word = "Nebulous",
            pronunciation = "/NEB·yoo·lus/",
            partOfSpeech = "adjective",
            definition = "Vague, hazy, or unclear — like a cloud without edges.",
            example = "The plan was still nebulous, more feeling than strategy."
        ),
        VocabWord(
            word = "Gossamer",
            pronunciation = "/GOS·uh·mer/",
            partOfSpeech = "adjective / noun",
            definition = "Delicate, light, and insubstantial — like fine cobweb or thin mist.",
            example = "The morning fog was gossamer, burning off before nine."
        ),
        VocabWord(
            word = "Ineffable",
            pronunciation = "/in·EF·uh·bul/",
            partOfSpeech = "adjective",
            definition = "Too great, extreme, or beautiful to be expressed in words.",
            example = "There was something ineffable about the way the light hit the water that evening."
        ),
        VocabWord(
            word = "Liminal",
            pronunciation = "/LIM·in·ul/",
            partOfSpeech = "adjective",
            definition = "Relating to a threshold or transitional state — in-between, not quite one thing or another.",
            example = "3 a.m. is the most liminal hour, belonging to neither night nor day."
        ),
        VocabWord(
            word = "Apricity",
            pronunciation = "/ay·PRIS·ih·tee/",
            partOfSpeech = "noun",
            definition = "The warmth of the sun on your skin during a cold winter's day.",
            example = "She sat on the bench just to feel the apricity on her face."
        ),
        VocabWord(
            word = "Psithurism",
            pronunciation = "/SITH·yoo·riz·um/",
            partOfSpeech = "noun",
            definition = "The soft, whispering sound of wind moving through leaves and trees.",
            example = "She fell asleep to nothing but psithurism and the occasional bird."
        ),
        VocabWord(
            word = "Susurrus",
            pronunciation = "/soo·SUR·us/",
            partOfSpeech = "noun",
            definition = "A soft, continuous murmuring or whispering sound.",
            example = "The susurrus of conversation filled the café without interrupting it."
        ),
        VocabWord(
            word = "Numinous",
            pronunciation = "/NOO·min·us/",
            partOfSpeech = "adjective",
            definition = "Having a mysterious, awe-inspiring, deeply spiritual quality.",
            example = "Standing in the old cathedral felt quietly numinous."
        ),
        VocabWord(
            word = "Crepuscular",
            pronunciation = "/krih·PUS·kyoo·ler/",
            partOfSpeech = "adjective",
            definition = "Of, relating to, or resembling twilight — the dimming edge of day.",
            example = "Deer are crepuscular animals, most active at dusk and dawn."
        ),
        VocabWord(
            word = "Hiraeth",
            pronunciation = "/HEER·eyth/",
            partOfSpeech = "noun",
            definition = "A Welsh word for a deep, bittersweet longing for a home — or a version of life — that may no longer exist.",
            example = "He felt a familiar hiraeth every time he drove past his childhood street."
        ),
        VocabWord(
            word = "Flibbertigibbet",
            pronunciation = "/FLIB·er·tee·JIB·it/",
            partOfSpeech = "noun",
            definition = "A frivolous, flighty, or excessively chatty person.",
            example = "She called her younger self a flibbertigibbet, all talk and no direction."
        ),
        VocabWord(
            word = "Discombobulate",
            pronunciation = "/dis·kum·BOB·yuh·layt/",
            partOfSpeech = "verb",
            definition = "To disconcert or thoroughly confuse someone.",
            example = "The sudden time zone change completely discombobulated her."
        ),
        VocabWord(
            word = "Lollygag",
            pronunciation = "/LOL·ee·gag/",
            partOfSpeech = "verb",
            definition = "To spend time aimlessly; to dawdle or lounge about without purpose.",
            example = "They lollygagged through the farmer's market for two hours without buying a thing."
        ),
        VocabWord(
            word = "Gobsmacked",
            pronunciation = "/GOB·smakt/",
            partOfSpeech = "adjective",
            definition = "Utterly astonished; completely speechless with shock or surprise.",
            example = "He was genuinely gobsmacked when they called his name."
        ),
        VocabWord(
            word = "Bamboozle",
            pronunciation = "/bam·BOO·zul/",
            partOfSpeech = "verb",
            definition = "To fool, trick, or deceive someone; to confuse into doing something.",
            example = "She felt bamboozled by the terms and conditions she'd agreed to."
        ),
        VocabWord(
            word = "Brouhaha",
            pronunciation = "/BROO·hah·hah/",
            partOfSpeech = "noun",
            definition = "A noisy, overexcited reaction to something; a lively uproar.",
            example = "The brouhaha over the casting choice lasted about a week before everyone moved on."
        ),
        VocabWord(
            word = "Sonder",
            pronunciation = "/SON·der/",
            partOfSpeech = "noun",
            definition = "The sudden, humbling realization that every stranger you pass has a life as full and complex as your own.",
            example = "Sitting in a busy airport terminal, she was overcome with sonder."
        ),
        VocabWord(
            word = "Perspicacious",
            pronunciation = "/per·spih·KAY·shus/",
            partOfSpeech = "adjective",
            definition = "Having a sharp, ready insight; keenly perceptive and discerning.",
            example = "A perspicacious editor, she spotted the plot hole in the first chapter."
        ),
        VocabWord(
            word = "Garrulous",
            pronunciation = "/GAR·uh·lus/",
            partOfSpeech = "adjective",
            definition = "Excessively talkative, especially about unimportant things.",
            example = "The garrulous cab driver narrated every block of the trip."
        ),
        VocabWord(
            word = "Vivacious",
            pronunciation = "/vih·VAY·shus/",
            partOfSpeech = "adjective",
            definition = "Attractively lively, high-spirited, and animated.",
            example = "Her vivacious energy made the whole room brighter."
        ),
        VocabWord(
            word = "Pensive",
            pronunciation = "/PEN·siv/",
            partOfSpeech = "adjective",
            definition = "Engaged in deep, often slightly melancholy thought.",
            example = "He stood at the window with a pensive look, coffee going cold."
        ),
        VocabWord(
            word = "Melancholy",
            pronunciation = "/MEL·un·kol·ee/",
            partOfSpeech = "noun / adjective",
            definition = "A quiet, lingering sadness; a thoughtful gloom without a specific cause.",
            example = "Rainy Sunday afternoons had a particular melancholy she'd grown to love."
        ),
        VocabWord(
            word = "Effervescent",
            pronunciation = "/ef·er·VES·ent/",
            partOfSpeech = "adjective",
            definition = "Vivacious and enthusiastic; sparkling with energy.",
            example = "Her effervescent personality made the interview feel like a conversation."
        ),
        VocabWord(
            word = "Cattywampus",
            pronunciation = "/KAT·ee·wom·pus/",
            partOfSpeech = "adjective",
            definition = "Positioned awkwardly or crookedly; not lined up the way it should be.",
            example = "The picture frame was cattywampus no matter how many times he straightened it."
        ),
        VocabWord(
            word = "Woolgathering",
            pronunciation = "/WOOL·gath·er·ing/",
            partOfSpeech = "noun",
            definition = "Indulging in idle, aimless daydreaming; letting the mind wander completely.",
            example = "She'd been woolgathering for ten minutes before the meeting even started."
        ),
        VocabWord(
            word = "Sempiternal",
            pronunciation = "/sem·pih·TER·nul/",
            partOfSpeech = "adjective",
            definition = "Eternal and unchanging; existing without beginning or end.",
            example = "The sea felt sempiternal — indifferent to everything that happened at its edges."
        ),
        VocabWord(
            word = "Fugacious",
            pronunciation = "/fyoo·GAY·shus/",
            partOfSpeech = "adjective",
            definition = "Fleeting; tending to disappear quickly.",
            example = "Youth is fugacious — that's what makes it worth paying attention to."
        ),
        VocabWord(
            word = "Bumfuzzle",
            pronunciation = "/BUM·fuz·ul/",
            partOfSpeech = "verb",
            definition = "To confuse, fluster, or bewilder someone.",
            example = "The last question on the exam completely bumfuzzled her."
        ),
        VocabWord(
            word = "Vellichor",
            pronunciation = "/VEL·ih·kor/",
            partOfSpeech = "noun",
            definition = "The strange wistfulness of used bookshops — the sense that lives and stories have piled up there over time.",
            example = "She always felt a wash of vellichor the moment she stepped into the old shop."
        ),
        VocabWord(
            word = "Defenestrate",
            pronunciation = "/dee·FEN·uh·strayt/",
            partOfSpeech = "verb",
            definition = "To throw something — or someone — out of a window. (Also used figuratively for sudden removal.)",
            example = "After the third update broke her settings, she wanted to defenestrate her laptop."
        ),
        VocabWord(
            word = "Snollygoster",
            pronunciation = "/SNOL·ee·gos·ter/",
            partOfSpeech = "noun",
            definition = "A shrewd, unprincipled person — especially one in politics who says whatever is convenient.",
            example = "The speech sounded noble, but every local knew he was a snollygoster."
        ),
        VocabWord(
            word = "Evanescent",
            pronunciation = "/ev·uh·NES·ent/",
            partOfSpeech = "adjective",
            definition = "Quickly fading from sight, memory, or existence; delicately short-lived.",
            example = "The evanescent light after a storm is unlike anything else."
        ),
        VocabWord(
            word = "Lugubrious",
            pronunciation = "/luh·GOO·bree·us/",
            partOfSpeech = "adjective",
            definition = "Looking or sounding mournful, gloomy, or dismal — often to an exaggerated degree.",
            example = "The hound wore a permanently lugubrious expression."
        ),
        VocabWord(
            word = "Limerence",
            pronunciation = "/LIM·er·ents/",
            partOfSpeech = "noun",
            definition = "The intense, involuntary state of infatuation with another person — intrusive thoughts and all.",
            example = "He recognized limerence for what it was, which didn't make it any easier."
        ),
        VocabWord(
            word = "Absquatulate",
            pronunciation = "/ab·SKWOCH·uh·layt/",
            partOfSpeech = "verb",
            definition = "To leave abruptly and in secret; to make off without warning.",
            example = "By midnight, the guests of honor had absquatulated without saying goodbye."
        ),
        VocabWord(
            word = "Palimpsest",
            pronunciation = "/PAL·imp·sest/",
            partOfSpeech = "noun",
            definition = "Something that carries visible traces of an earlier form — a thing rewritten over but not erased.",
            example = "The city is a palimpsest — every new building built on the bones of something older."
        ),
        VocabWord(
            word = "Aubade",
            pronunciation = "/oh·BAHD/",
            partOfSpeech = "noun",
            definition = "A poem, song, or greeting that celebrates the dawn — or laments having to leave with it.",
            example = "He hummed something that felt like an aubade as the sun came through the blinds."
        )
    )

    fun getCurrentWord(context: Context): VocabWord {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val index = prefs.getInt(KEY_INDEX, 0)
        return words[index % words.size]
    }

    fun advanceAndGetWord(context: Context): VocabWord {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val current = prefs.getInt(KEY_INDEX, -1)
        val next = (current + 1) % words.size
        prefs.edit().putInt(KEY_INDEX, next).apply()
        return words[next]
    }

    fun totalWords(): Int = words.size
}
