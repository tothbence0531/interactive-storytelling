package com.recmode.daos;

import com.recmode.models.Choice;
import com.recmode.models.StoryNode;
import com.recmode.utils.TextStyles;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Az összes story node itt van definiálva.
 * Ha új node-ot akarsz hozzáadni, csak ide kell írni - az engine-t nem kell módosítani.
 * A LinkedHashMap megőrzi a beillesztési sorrendet (fontos a list parancshoz).
 */
public class StoryNodeRepository {

    private static final String ASCII_ENDING_PRESERVED = """
         
         
         _________________________
        ||                       ||    archive intact
        ||       [▆▆▆▆▆▆▆]       ||    clarity restored
        ||       | o   o |       ||    PRESERVED
        ||       |___▲___|       ||    [ THE TRUTH KEPT ]
        ||_______________________||""";

    private static final String ASCII_ENDING_REWRITTEN = """
           
           
           /\\             /\\
          /  \\___________/  \\      cognition weaponized
         /   /_/\\     /\\_\\   \\     REWRITTEN
         |  | <  👁️  > |  |     SYSTEM ACCESS
         \\   \\_\\/_____\\/_/   /     [ OVERRIDING... ]
          \\_________________/""";

    private static final String ASCII_ENDING_LAST_VOICE = """
          
          
          _______________________
         |  __________           |    grief laid bare
         | | (O)  (O) |          |    THE LAST VOICE
         | |  .----.  |  v . .   |    [ recording ends ]
         | |__|____|__|__________|
         '-----------------------'""";

    private static final String ASCII_ENDING_UNCERTAIN = """
               
               
               .-------.           
          ?   /   ___   \\   ?      gaps in the record
             |   | ? |   |         UNCERTAIN GRIEF
          ~  \\   '---'   /  ~      [ truth unknown ]
             .`---------'.         
            /___________\\""";

    private StoryNodeRepository() {
    }

    public static Map<String, StoryNode> loadNodes() {
        Map<String, StoryNode> nodes = new LinkedHashMap<>();

        // ── 01 · INTRODUCTION ───────────────────────────────────────────────
        nodes.put("frag_01.txt", new StoryNode(
                "frag_01.txt",
                "System Recovery - Introduction",
                TextStyles.YELLOW + "[RECOVERY FRAGMENT 01]\n" +
                        "Status: unstable\n" +
                        "Source: frontline memory cluster\n" +
                        "Reconstruction level: 6%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...static... \n" + TextStyles.RESET +
                        "\n" +
                        "Snow melts slowly against the rusted metal sheets above the trench. \n" +
                        "Water drips through cracks in the ceiling in an uneven rhythm, mixing with the distant thunder of artillery somewhere beyond the hills. Nobody flinches anymore when the ground shakes. It has become part of breathing. Part of existing.\n" +
                        "\n" +
                        "The air smells of damp soil, ash, sweat, and burnt fuel. \n" +
                        "A small stove flickers weakly in the corner, barely warming the underground shelter. Around it sit exhausted soldiers wrapped in heavy coats stained with mud and smoke. Metal bowls rest in their hands. Thin soup. Mostly water.\n" +
                        "\n" +
                        "Someone mutters a joke nobody laughs at.\n" +
                        "\n" +
                        "Across from you sits Marek.\n" +
                        "\n" +
                        "He leans against the wall with tired eyes fixed on the steam rising from his food, like he’s trying to remember what normal life used to look like inside it.\n" +
                        "\n" +
                        "\"You know what the worst part is?\" he asks quietly.\n" +
                        "\n" +
                        "Not fear.\n" +
                        "Not the cold.\n" +
                        "Not even the waiting.\n" +
                        "\n" +
                        "\"It’s that I can’t remember what silence sounded like before the war.\"\n" +
                        "\n" +
                        "Nobody answers.\n" +
                        "\n" +
                        "For a moment, the artillery stops.\n" +
                        "And somehow that silence feels worse.\n" +
                        "\n" +
                        "A radio crackles near the entrance. Broken voices. Distorted commands. Another city lost. Another retreat. Another meaningless victory.\n" +
                        "\n" +
                        "One of the younger soldiers nearby stares at an old photograph for several seconds before hiding it back inside his coat. No one asks to see it. Everyone here protects the small pieces of themselves they still have left.\n" +
                        "\n" +
                        "Marek looks over at you again.\n" +
                        "\n" +
                        "\"When this is over...\" he says, forcing a weak smile,\n" +
                        "\"...I’m buying a place near the sea.\"\n" +
                        "\n" +
                        "You ask him why." +
                        "\n" +
                        "\"Because nothing burns there.\"\n" +
                        "\n" +
                        "The others begin talking quietly about what they’ll do if the war ever ends.\n" +
                        "\n" +
                        "One wants to open a repair shop.\n" +
                        "Another talks about learning music. \n" +
                        "Someone says they just want to sleep for a week without hearing alarms.\n" +
                        "\n" +
                        "Nobody talks like they truly believe it.\n" +
                        "\n" +
                        "Outside, snow continues to fall into the trenches above.\n" +
                        "\n" +
                        "For a brief moment, the bunker almost feels human again.\n" +
                        "\n" +
                        TextStyles.CYAN + "...signal degradation detected...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.YELLOW + "[INPUT REQUIRED]\n" + TextStyles.RESET +
                        "\n" +
                        "Complete the sentence:\n" +
                        "\n" +
                        "\"When this war ends, I will ______\"\n",
                Arrays.asList(
                        new Choice("return home", "frag_02.txt", 1, 0, 0),
                        new Choice("keep moving", "frag_02.txt", 0, 0, 1),
                        new Choice("make them pay", "frag_02.txt", 0, 1, 0)
                )
        ));


        // ── 02 · THE OTHERS ───────────────────────────────────────────────
        nodes.put("frag_02.txt", new StoryNode(
                "frag_02.txt",
                "System Recovery - The Others",
                TextStyles.YELLOW + "[RECOVERY FRAGMENT 02]\n" +
                        "Status: unstable\n" +
                        "Source: social memory cluster\n" +
                        "Reconstruction level: 11%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...signal stabilized...\n" + TextStyles.RESET +
                        "\n" +
                        "The stove burns lower as the night stretches on.\n" +
                        "Outside, snow and ash drift together through the trench line, impossible to tell apart in the dark.\n" +
                        "\n" +
                        "The conversation continues quietly around the shelter.\n" +
                        "\n" +
                        "One soldier talks about his daughter learning to read before he left.\n" +
                        "Another swears his brother is probably running his garage into the ground without him.\n" +
                        "Someone else describes a small apartment above a bakery near the southern coast.\n" +
                        "\n" +
                        "\"Best bread in the country,\" he says.\n" +
                        "\"You could smell it from the street every morning.\"\n" +
                        "\n" +
                        "For a few minutes, the bunker feels warmer.\n" +
                        "Not because of the stove.\n" +
                        "Because everyone is somewhere else in their heads.\n" +
                        "\n" +
                        "Back home.\n" +
                        "\n" +
                        "Marek glances toward you.\n" +
                        "\n" +
                        "\"What about you?\"\n" +
                        "\"Anyone waiting for you out there?\"\n" +
                        "\n" +
                        "The question hangs in the air.\n" +
                        "\n" +
                        "You stay silent for too long.\n" +
                        "\n" +
                        "One of the soldiers lets out a quiet laugh.\n" +
                        "\n" +
                        "\"Lucky bastard,\" he mutters.\n" +
                        "\"No wife. No family. No one to bury if things go bad.\"\n" +
                        "\n" +
                        "A few others smirk tiredly.\n" +
                        "Not cruel.\n" +
                        "Just exhausted enough for honesty.\n" +
                        "\n" +
                        "\"He's right, though,\" another says.\n" +
                        "\"The rest of us still got something waiting at home.\"\n" +
                        "\n" +
                        "\"You?\" he shrugs.\n" +
                        "\"You're already halfway gone.\"\n" +
                        "\n" +
                        "Marek looks uncomfortable after that.\n" +
                        "Like he wants to say something but doesn’t know how.\n" +
                        "\n" +
                        "The bunker falls quiet again.\n" +
                        "Only the distant artillery remains.\n" +
                        "\n" +
                        TextStyles.CYAN + "...emotional instability detected...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.YELLOW + "[INPUT REQUIRED]\n" + TextStyles.RESET +
                        "\n" +
                        "Choose response pattern:\n",
                Arrays.asList(
                        new Choice(
                                "\"You think that makes me weak? Say it again.\"",
                                "frag_02_a.txt",
                                0, 1, 0
                        ),
                        new Choice(
                                "\"Maybe you're right.\"",
                                "frag_02_s.txt",
                                1, 0, 0
                        ),
                        new Choice(
                                "\"Makes things easier. Nothing left to lose.\"",
                                "frag_02_c.txt",
                                0, 0, 1
                        )
                )
        ));

        // ── 02A · CONFLICT ───────────────────────────────────────────────
        nodes.put("frag_02_a.txt", new StoryNode(
                "frag_02_a.txt",
                "System Recovery - Conflict Response",
                TextStyles.YELLOW + "[RECOVERY FRAGMENT 02A]\n" +
                        "Status: unstable\n" +
                        "Source: emotional response cluster\n" +
                        "Reconstruction level: 18%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...signal fluctuation detected...\n" + TextStyles.RESET +
                        "\n" +
                        "The words leave your mouth sharper than intended.\n" +
                        "\n" +
                        "\"You think that makes me weak?\" you ask quietly.\n" +
                        "\"Say it again.\"\n" +
                        "\n" +
                        "The shelter immediately feels smaller.\n" +
                        "\n" +
                        "Several soldiers look away.\n" +
                        "Others don’t.\n" +
                        "\n" +
                        "The one across from you straightens slightly, exhaustion giving way to irritation.\n" +
                        "\n" +
                        "\"Easy,\" he mutters.\n" +
                        "\"Nobody’s looking for a fight.\"\n" +
                        "\n" +
                        "\"Then stop talking,\" you answer.\n" +
                        "\n" +
                        "For a moment, only the distant artillery speaks.\n" +
                        "\n" +
                        "The younger soldier with the photograph slowly lowers his food.\n" +
                        "Another quietly reaches to move a metal cup away from the edge of the table before it falls during whatever comes next.\n" +
                        "\n" +
                        "The tension feels familiar.\n" +
                        "Cleaner than sadness.\n" +
                        "Cleaner than silence.\n" +
                        "\n" +
                        "Then Marek stands up.\n" +
                        "\n" +
                        "\"Enough,\" he says.\n" +
                        "\n" +
                        "Not loud.\n" +
                        "Doesn’t need to be.\n" +
                        "\n" +
                        "\"We're all freezing, starving, and half-dead already.\"\n" +
                        "\"No reason to finish the job ourselves.\"\n" +
                        "\n" +
                        "A few tired laughs break the pressure just enough.\n" +
                        "\n" +
                        "The other soldier exhales through his nose and shakes his head.\n" +
                        "\n" +
                        "\"Fine,\" he mutters.\n" +
                        "\"Forget it.\"\n" +
                        "\n" +
                        "Marek walks over once the others return to their conversations.\n" +
                        "\n" +
                        "\"You always react like that?\" he asks.\n" +
                        "\n" +
                        "\"Usually,\" you answer.\n" +
                        "\n" +
                        "\"Must be exhausting.\"\n" +
                        "\n" +
                        "For the first time that night, you almost smile.\n" +
                        "\n" +
                        "Marek reaches into his coat and pulls out a small metal flask.\n" +
                        "\n" +
                        "\"Medicinal purposes,\" he says.\n" +
                        "\n" +
                        "The alcohol burns going down.\n" +
                        "Cheap.\n" +
                        "Strong enough to make the bunker feel distant for a few minutes.\n" +
                        "\n" +
                        "The two of you sit near the dying stove while the others slowly settle down for the night.\n" +
                        "\n" +
                        "\"You know,\" Marek says eventually,\n" +
                        "\"I think they're jealous of you.\"\n" +
                        "\n" +
                        "\"Why?\"\n" +
                        "\n" +
                        "\"Because if this place breaks you...\"\n" +
                        "\"...there’s nobody back home who has to watch it happen.\"\n" +
                        "\n" +
                        "You stare into the weak orange glow of the stove.\n" +
                        "\n" +
                        "\"That's not something to envy,\" you say.\n" +
                        "\n" +
                        "Marek nods slowly.\n" +
                        "\n" +
                        "\"I know.\"\n" +
                        "\n" +
                        "Somewhere above the bunker, artillery echoes through the frozen night once again.\n" +
                        "\n" +
                        "One by one, the lights inside the shelter go dark.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory transition approaching...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.YELLOW + "[INPUT REQUIRED]\n" + TextStyles.RESET +
                        "\n" +
                        "Before sleeping, you decide to ______\n",
                Arrays.asList(
                        new Choice(
                                "stay awake and clean your rifle",
                                "frag_03.txt",
                                1, 0, 0
                        ),
                        new Choice(
                                "sit quietly beside Marek",
                                "frag_03.txt",
                                0, 0, 1
                        ),
                        new Choice(
                                "drink until the noise fades",
                                "frag_03.txt",
                                0, 1, 0
                        )
                )
        ));

        // ── 02B · WITHDRAWAL ───────────────────────────────────────────────
        nodes.put("frag_02_s.txt", new StoryNode(
                "frag_02_s.txt",
                "System Recovery - Withdrawal Response",
                TextStyles.YELLOW + "[RECOVERY FRAGMENT 02S]\n" +
                        "Status: unstable\n" +
                        "Source: emotional suppression cluster\n" +
                        "Reconstruction level: 18%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...signal stabilized...\n" + TextStyles.RESET +
                        "\n" +
                        "\"Maybe you're right,\" you say quietly.\n" +
                        "\n" +
                        "The words leave your mouth without resistance.\n" +
                        "Like they’ve been sitting there for years waiting for someone else to say them first.\n" +
                        "\n" +
                        "Nobody answers after that.\n" +
                        "\n" +
                        "The conversation around the stove slowly resumes, but softer now.\n" +
                        "Careful.\n" +
                        "\n" +
                        "Someone changes the subject.\n" +
                        "Someone forces a laugh.\n" +
                        "Someone keeps staring into their bowl without touching the food.\n" +
                        "\n" +
                        "You stand up before anybody can look at you for too long.\n" +
                        "\n" +
                        "The cold hits immediately once you leave the shelter.\n" +
                        "\n" +
                        "Snow crunches beneath your boots as you move through the narrow trench lines. Overhead, the sky is almost completely black except for distant flashes beyond the mountains.\n" +
                        "\n" +
                        "Artillery.\n" +
                        "Always artillery.\n" +
                        "\n" +
                        "The war never really sleeps.\n" +
                        "\n" +
                        "You stop near a collapsed section of the trench where old wooden supports rot beneath layers of ice.\n" +
                        "\n" +
                        "For a moment, everything feels very far away.\n" +
                        "\n" +
                        "The bunker.\n" +
                        "The soldiers.\n" +
                        "The voices.\n" +
                        "\n" +
                        "Home.\n" +
                        "\n" +
                        "You try to picture it anyway.\n" +
                        "A place waiting for you.\n" +
                        "A light in a window.\n" +
                        "Someone asking if you made it back safely.\n" +
                        "\n" +
                        "Nothing comes.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory instability increasing...\n" + TextStyles.RESET +
                        "\n" +
                        "\"Thought I'd find you here.\"\n" +
                        "\n" +
                        "Marek climbs down carefully into the trench, one hand holding a small metal flask.\n" +
                        "\n" +
                        "\"You disappear every time things get too quiet,\" he says.\n" +
                        "\n" +
                        "\"Didn't want company,\" you answer.\n" +
                        "\n" +
                        "\"Good thing I ignored that, then.\"\n" +
                        "\n" +
                        "He sits beside you against the frozen dirt wall and offers the flask.\n" +
                        "\n" +
                        "The alcohol tastes terrible.\n" +
                        "Still better than the cold.\n" +
                        "\n" +
                        "For a while neither of you speaks.\n" +
                        "\n" +
                        "Then Marek exhales slowly.\n" +
                        "\n" +
                        "\"You know...\"\n" +
                        "\"I don't think they're jealous of you.\"\n" +
                        "\n" +
                        "You glance toward him.\n" +
                        "\n" +
                        "\"I think they're scared they'll end up like you.\"\n" +
                        "\n" +
                        "\"Meaning?\"\n" +
                        "\n" +
                        "\"Still breathing.\"\n" +
                        "\"But with nothing left once this is over.\"\n" +
                        "\n" +
                        "The distant thunder rolls again somewhere beyond the trenches.\n" +
                        "\n" +
                        "Marek nudges your shoulder lightly.\n" +
                        "\n" +
                        "\"For what it's worth...\"\n" +
                        "\"You're not completely alone out here.\"\n" +
                        "\n" +
                        "Neither of you looks at the other after that.\n" +
                        "\n" +
                        "The two of you remain there until the cold becomes unbearable and the bunker lights begin shutting down one by one.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory transition approaching...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.YELLOW + "[INPUT REQUIRED]\n" + TextStyles.RESET +
                        "\n" +
                        "Before sleeping, you decide to ______\n",
                Arrays.asList(
                        new Choice(
                                "sit beside the fire with the others again",
                                "frag_03.txt",
                                1, 0, 0
                        ),
                        new Choice(
                                "remain outside a little longer",
                                "frag_03.txt",
                                0, 0, 1
                        ),
                        new Choice(
                                "ask Marek to stay a while",
                                "frag_03.txt",
                                1, 0, 1
                        )
                )
        ));

        // ── 02C · ACCEPTANCE ───────────────────────────────────────────────
        nodes.put("frag_02_c.txt", new StoryNode(
                "frag_02_c.txt",
                "System Recovery - Acceptance Response",
                TextStyles.YELLOW + "[RECOVERY FRAGMENT 02C]\n" +
                        "Status: unstable\n" +
                        "Source: behavioral masking cluster\n" +
                        "Reconstruction level: 18%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...signal stabilized...\n" + TextStyles.RESET +
                        "\n" +
                        "\"Makes things easier,\" you say.\n" +
                        "\"Nothing left to lose.\"\n" +
                        "\n" +
                        "A few soldiers nod at that.\n" +
                        "Not because they agree.\n" +
                        "Because they understand.\n" +
                        "\n" +
                        "One of them lets out a dry laugh.\n" +
                        "\n" +
                        "\"That's one way to survive this place.\"\n" +
                        "\n" +
                        "\"Only way,\" another mutters.\n" +
                        "\n" +
                        "The conversation shifts after that.\n" +
                        "Less personal.\n" +
                        "Safer.\n" +
                        "\n" +
                        "Nobody asks you about home again.\n" +
                        "\n" +
                        "You notice how quickly people stop looking at you once they realize there’s nothing behind your answers.\n" +
                        "\n" +
                        "It makes things simpler.\n" +
                        "\n" +
                        "It also makes the bunker feel colder.\n" +
                        "\n" +
                        "Marek studies you quietly from across the stove.\n" +
                        "Like he’s trying to decide whether you actually believe the things you say.\n" +
                        "\n" +
                        "\"You really mean that?\" he asks eventually.\n" +
                        "\n" +
                        "You shrug.\n" +
                        "\n" +
                        "\"People with something waiting for them hesitate.\"\n" +
                        "\"Hesitation gets people killed.\"\n" +
                        "\n" +
                        "Nobody argues.\n" +
                        "Not because they agree.\n" +
                        "Because deep down, everyone here has thought the same thing at least once.\n" +
                        "\n" +
                        "The stove crackles weakly between all of you.\n" +
                        "\n" +
                        "Outside, artillery flashes illuminate the trench openings for brief moments at a time, turning the bunker walls pale white before darkness swallows them again.\n" +
                        "\n" +
                        "You stare into the fire.\n" +
                        "\n" +
                        "For a second, you almost remember someone’s face.\n" +
                        "A voice.\n" +
                        "A hand pulling away from yours.\n" +
                        "\n" +
                        "Then it disappears.\n" +
                        "\n" +
                        TextStyles.CYAN + "...fragment corruption detected...\n" + TextStyles.RESET +
                        "\n" +
                        "\"Come on,\" Marek says eventually, standing up.\n" +
                        "\"Before this place turns us all into ghosts.\"\n" +
                        "\n" +
                        "He tosses you a small metal flask.\n" +
                        "\n" +
                        "\"Careful,\" he says.\n" +
                        "\"Strong enough to blind you.\"\n" +
                        "\n" +
                        "\"Might improve the scenery,\" you answer.\n" +
                        "\n" +
                        "That finally earns a real laugh from him.\n" +
                        "\n" +
                        "The two of you sit near the back wall of the shelter while the others slowly prepare to sleep.\n" +
                        "\n" +
                        "\"You know,\" Marek says after a while,\n" +
                        "\"for someone who claims not to care about anything...\"\n" +
                        "\"...you spend a lot of time trying to sound convincing.\"\n" +
                        "\n" +
                        "You don't answer.\n" +
                        "\n" +
                        "Marek smirks faintly and takes another drink.\n" +
                        "\n" +
                        "\"Thought so.\"\n" +
                        "\n" +
                        "The bunker lights dim one by one as the night grows heavier around the trench line.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory transition approaching...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.YELLOW + "[INPUT REQUIRED]\n" + TextStyles.RESET +
                        "\n" +
                        "Before sleeping, you decide to ______\n",
                Arrays.asList(
                        new Choice(
                                "sharpen your combat knife",
                                "frag_03.txt",
                                0, 1, 0
                        ),
                        new Choice(
                                "stay and listen to Marek talk",
                                "frag_03.txt",
                                0, 0, 1
                        ),
                        new Choice(
                                "sit alone and watch the fire burn out",
                                "frag_03.txt",
                                1, 0, 0
                        )
                )
        ));

        // ── 03 · MORNING DEPLOYMENT ───────────────────────────────────────────────
        nodes.put("frag_03.txt", new StoryNode(
                "frag_03.txt",
                "System Recovery - Morning Deployment",
                TextStyles.YELLOW + "[RECOVERY FRAGMENT 03]\n" +
                        "Status: unstable\n" +
                        "Source: pre-operation memory cluster\n" +
                        "Reconstruction level: 21%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...reconstruction stabilized...\n" + TextStyles.RESET +
                        "\n" +
                        "A siren echoes somewhere above the trench line.\n" +
                        "\n" +
                        "Morning arrives without sunlight.\n" +
                        "Only a dull grey sky hanging over the frozen landscape.\n" +
                        "\n" +
                        "The bunker slowly comes alive with the sounds of preparation.\n" +
                        "Boots against concrete.\n" +
                        "Metal magazines clicking into place.\n" +
                        "Fabric straps tightening.\n" +
                        "\n" +
                        "Nobody speaks much.\n" +
                        "The silence feels heavier after last night.\n" +
                        "\n" +
                        "Some of the others glance toward you occasionally while gathering their gear.\n" +
                        "Not openly hostile.\n" +
                        "Just uncertain.\n" +
                        "\n" +
                        "Like they still haven't decided whether they understand you or should avoid you entirely.\n" +
                        "\n" +
                        "A transport engine rumbles somewhere outside.\n" +
                        "Another mission.\n" +
                        "Another village.\n" +
                        "Another stretch of land nobody will remember in twenty years.\n" +
                        "\n" +
                        "One of the soldiers near the exit smirks while adjusting his rifle.\n" +
                        "\n" +
                        "\"Try not to scare the locals too much today,\" he mutters.\n" +
                        "\n" +
                        "A few quiet laughs follow.\n" +
                        "\n" +
                        "\"Assuming he even notices they're human,\" someone else adds.\n" +
                        "\n" +
                        "Before you can answer, Marek steps beside you and shoulders his equipment.\n" +
                        "\n" +
                        "\"Funny,\" he says.\n" +
                        "\"You people only get brave when it's warm inside.\"\n" +
                        "\n" +
                        "That earns a few annoyed looks, but nobody pushes further.\n" +
                        "\n" +
                        "Marek glances toward you afterward.\n" +
                        "\n" +
                        "\"Ignore them,\" he says quietly.\n" +
                        "\"Everyone copes differently in places like this.\"\n" +
                        "\n" +
                        "For a moment, the distant artillery is the only sound left.\n" +
                        "\n" +
                        "Then the bunker commander enters.\n" +
                        "\n" +
                        "\"Movement detected near Sector 14,\" he announces.\n" +
                        "\"Recon lost contact six hours ago.\"\n" +
                        "\n" +
                        "\"Possible insurgent presence inside the village.\"\n" +
                        "\"Civilian activity uncertain.\"\n" +
                        "\n" +
                        "Nobody reacts.\n" +
                        "The words are too familiar.\n" +
                        "\n" +
                        "The commander looks across the room.\n" +
                        "\n" +
                        "\"Gear up. Wheels move in ten.\"\n" +
                        "\n" +
                        TextStyles.CYAN + "...emotional response pattern detected...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.YELLOW + "[INPUT REQUIRED]\n" + TextStyles.RESET +
                        "\n" +
                        "How do you respond to Marek?\n",
                Arrays.asList(
                        new Choice(
                                "\"I don't need your pity.\"",
                                "frag_03_c.txt",
                                0, +1, 0
                        ),
                        new Choice(
                                "\"...Thanks.\"",
                                "frag_03_b.txt",
                                +1, 0, 0
                        )
                )
        ));

        // ── 03A · PUSHING BACK ───────────────────────────────────────────────
        nodes.put("frag_03_c.txt", new StoryNode(
                "frag_03_c.txt",
                "System Recovery - Defensive Response",
                TextStyles.YELLOW + "[RECOVERY FRAGMENT 03C]\n" +
                        "Status: unstable\n" +
                        "Source: interpersonal conflict cluster\n" +
                        "Reconstruction level: 24%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...signal coherence fluctuating...\n" + TextStyles.RESET +
                        "\n" +
                        "\"I don't need your pity,\" you say.\n" +
                        "\n" +
                        "The words come out colder than intended.\n" +
                        "Sharp enough to cut through the low noise of the bunker.\n" +
                        "\n" +
                        "Marek pauses for a moment.\n" +
                        "\n" +
                        "\"Wasn't offering pity,\" he replies.\n" +
                        "\"There's a difference.\"\n" +
                        "\n" +
                        "You begin checking the straps on your rifle without looking at him.\n" +
                        "\n" +
                        "\"Sure.\"\n" +
                        "\n" +
                        "Marek exhales quietly through his nose.\n" +
                        "\n" +
                        "\"You know,\" he mutters,\n" +
                        "\"not everyone talking to you is trying to attack you.\"\n" +
                        "\n" +
                        "\"Easy to say when you've still got people waiting for you somewhere,\" you answer.\n" +
                        "\n" +
                        "That makes him stop.\n" +
                        "\n" +
                        "For the first time since you've known him, he looks genuinely irritated.\n" +
                        "\n" +
                        "\"You think that makes this easier?\"\n" +
                        "\"Every day I wake up wondering if the next shell is going to leave my kid without a father.\"\n" +
                        "\n" +
                        "The bunker grows quieter around you.\n" +
                        "A few nearby soldiers pretend not to listen.\n" +
                        "\n" +
                        "\"At least somebody would notice if you disappeared,\" you say.\n" +
                        "\n" +
                        "The moment the sentence leaves your mouth, you regret it.\n" +
                        "\n" +
                        "Marek stares at you for several long seconds.\n" +
                        "\n" +
                        "Then he shakes his head once.\n" +
                        "\n" +
                        "\"You're not the only one hurting here.\"\n" +
                        "\n" +
                        "Before you can answer, the transport horn sounds outside the bunker.\n" +
                        "\n" +
                        "The mission.\n" +
                        "No more time for arguments.\n" +
                        "\n" +
                        "The soldiers begin moving toward the exit, rifles slung over heavy winter coats.\n" +
                        "\n" +
                        "Marek steps past you toward the bunker entrance.\n" +
                        "\n" +
                        "But before leaving, he stops briefly beside you.\n" +
                        "\n" +
                        "\"Just try not to get yourself killed in there,\" he says quietly.\n" +
                        "\n" +
                        "\"I'd hate to lose an argument this stupid.\"\n" +
                        "\n" +
                        "Despite everything, a faint smile almost reaches his face.\n" +
                        "\n" +
                        "Then he disappears into the snowfall outside.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory transition approaching...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.YELLOW + "[INPUT REQUIRED]\n" + TextStyles.RESET +
                        "\n" +
                        "Before deployment, you decide to ______\n",
                Arrays.asList(
                        new Choice(
                                "check your rifle one last time",
                                "frag_04.txt",
                                0, +1, 0
                        ),
                        new Choice(
                                "follow Marek without another word",
                                "frag_04.txt",
                                +1, 0, 0
                        ),
                        new Choice(
                                "avoid looking at the others entirely",
                                "frag_04.txt",
                                0, 0, +1
                        )
                )
        ));

        // ── 03B · QUIET UNDERSTANDING ───────────────────────────────────────────────
        nodes.put("frag_03_b.txt", new StoryNode(
                "frag_03_b.txt",
                "System Recovery - Quiet Understanding",
                TextStyles.YELLOW + "[RECOVERY FRAGMENT 03B]\n" +
                        "Status: unstable\n" +
                        "Source: interpersonal bonding cluster\n" +
                        "Reconstruction level: 24%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...signal coherence improving...\n" + TextStyles.RESET +
                        "\n" +
                        "\"...Thanks,\" you say quietly.\n" +
                        "\n" +
                        "The word feels unfamiliar.\n" +
                        "Like something you stopped using a long time ago.\n" +
                        "\n" +
                        "Marek glances toward you for a second, slightly surprised.\n" +
                        "\n" +
                        "\"See?\" he says.\n" +
                        "\"You almost sound human when you try.\"\n" +
                        "\n" +
                        "You let out a tired breath through your nose.\n" +
                        "Close enough to a laugh.\n" +
                        "\n" +
                        "Around the bunker, the others continue preparing their gear in silence.\n" +
                        "Heavy coats.\n" +
                        "Loaded magazines.\n" +
                        "Cold hands moving through routines repeated too many times.\n" +
                        "\n" +
                        "Marek sits down beside you on one of the supply crates while adjusting the strap of his rifle.\n" +
                        "\n" +
                        "\"You know what I think?\" he asks.\n" +
                        "\n" +
                        "\"Dangerous start already.\"\n" +
                        "\n" +
                        "\"I think this place scares you more than it scares the rest of us.\"\n" +
                        "\n" +
                        "\"That's supposed to make me feel better?\"\n" +
                        "\n" +
                        "\"No,\" Marek shrugs.\n" +
                        "\"But it probably means you still have something left inside you worth saving.\"\n" +
                        "\n" +
                        "You don't answer immediately.\n" +
                        "\n" +
                        "The bunker commander walks past shouting deployment times to another squad while distant artillery rattles dust from the ceiling overhead.\n" +
                        "\n" +
                        "For a few seconds, you simply sit there listening to the noise together.\n" +
                        "\n" +
                        "\"When this war ends,\" Marek says eventually,\n" +
                        "\"you should come see the sea with me.\"\n" +
                        "\n" +
                        "\"You still talking about that?\"\n" +
                        "\n" +
                        "\"Someone has to make sure you don't become completely unbearable afterward.\"\n" +
                        "\n" +
                        "This time you actually laugh.\n" +
                        "Small.\n" +
                        "Brief.\n" +
                        "But real.\n" +
                        "\n" +
                        "Marek notices.\n" +
                        "Doesn't say anything about it.\n" +
                        "\n" +
                        "Outside, a transport horn echoes through the trench line.\n" +
                        "\n" +
                        "Mission time.\n" +
                        "\n" +
                        "The soldiers begin moving toward the bunker exit one by one.\n" +
                        "\n" +
                        "Marek stands and offers you a hand up.\n" +
                        "\n" +
                        "\"Come on,\" he says.\n" +
                        "\"Let's survive one more day so I can keep making fun of you tomorrow.\"\n" +
                        "\n" +
                        "You take the hand.\n" +
                        "\n" +
                        "For a moment, the war almost feels far away.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory transition approaching...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.YELLOW + "[INPUT REQUIRED]\n" + TextStyles.RESET +
                        "\n" +
                        "Before deployment, you decide to ______\n",
                Arrays.asList(
                        new Choice(
                                "double-check your equipment carefully",
                                "frag_04.txt",
                                0, +1, 0
                        ),
                        new Choice(
                                "stay close to Marek",
                                "frag_04.txt",
                                +1, 0, 0
                        ),
                        new Choice(
                                "quietly observe the others leaving",
                                "frag_04.txt",
                                0, 0, +1
                        )
                )
        ));

        // ── 04 · THE HOUSE ───────────────────────────────────────────────
        nodes.put("frag_04.txt", new StoryNode(
                "frag_04.txt",
                "System Recovery - Structure Clearance",
                TextStyles.YELLOW + "[RECOVERY FRAGMENT 04]\n" +
                        "Status: unstable\n" +
                        "Source: combat memory cluster\n" +
                        "Reconstruction level: 37%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...high stress reconstruction detected...\n" + TextStyles.RESET +
                        "\n" +
                        "The transport moves through the snow in near silence.\n" +
                        "\n" +
                        "Nobody talks during the ride.\n" +
                        "Only the low engine noise and the occasional distant artillery strike somewhere beyond the hills.\n" +
                        "\n" +
                        "Sector 14 appears through the snowfall roughly twenty minutes later.\n" +
                        "\n" +
                        "The village looks abandoned at first.\n" +
                        "\n" +
                        "Collapsed roofs.\n" +
                        "Burned vehicles.\n" +
                        "Broken windows staring into the white landscape like empty eye sockets.\n" +
                        "\n" +
                        "Your squad moves carefully between the buildings while fresh snow crunches beneath heavy boots.\n" +
                        "\n" +
                        "No movement.\n" +
                        "No voices.\n" +
                        "Only wind.\n" +
                        "\n" +
                        "\"Too quiet,\" someone mutters through the radio.\n" +
                        "\n" +
                        "Marek walks just ahead of you, rifle raised.\n" +
                        "\n" +
                        "\"Stay sharp,\" he says.\n" +
                        "\"Places like this always wake up eventually.\"\n" +
                        "\n" +
                        "Then it happens.\n" +
                        "\n" +
                        "Gunfire erupts from the second floor of a nearby structure.\n" +
                        "\n" +
                        "The squad reacts instantly.\n" +
                        "Shouting.\n" +
                        "Muzzle flashes.\n" +
                        "Splintering wood.\n" +
                        "\n" +
                        "You and Marek push through the doorway while the others secure the outside perimeter.\n" +
                        "\n" +
                        "The interior smells like dust, smoke, and something metallic underneath.\n" +
                        "\n" +
                        "A figure appears at the end of the hallway.\n" +
                        "\n" +
                        "You fire first.\n" +
                        "\n" +
                        "The body drops immediately.\n" +
                        "\n" +
                        "Another armed silhouette emerges from a side room.\n" +
                        "Marek takes that one before they can react.\n" +
                        "\n" +
                        "Silence follows.\n" +
                        "\n" +
                        "\"Clear,\" someone says over comms.\n" +
                        "\n" +
                        "Your breathing slowly steadies.\n" +
                        "\n" +
                        "Then your scanner vibrates softly against your wrist.\n" +
                        "\n" +
                        TextStyles.CYAN + "...motion detected...\n" + TextStyles.RESET +
                        "\n" +
                        "One signal.\n" +
                        "Small.\n" +
                        "Stationary.\n" +
                        "\n" +
                        "Behind the far wall.\n" +
                        "\n" +
                        "Marek notices the scanner immediately.\n" +
                        "\n" +
                        "\"What do you see?\"\n" +
                        "\n" +
                        "You study the display.\n" +
                        "\n" +
                        "The shape is smaller than the others were.\n" +
                        "Unclear.\n" +
                        "Heart rate elevated.\n" +
                        "\n" +
                        "Then the signal moves.\n" +
                        "\n" +
                        "Toward the doorway.\n" +
                        "\n" +
                        TextStyles.CYAN + "...stress response increasing...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.YELLOW + "[INPUT REQUIRED]\n" + TextStyles.RESET +
                        "\n" +
                        "Choose response pattern:\n",
                Arrays.asList(
                        new Choice(
                                "fire through the wall",
                                "frag_04_s.txt",
                                0, +2, 0
                        ),
                        new Choice(
                                "hold position and wait",
                                "frag_04_h.txt",
                                +1, 0, +1
                        ),
                        new Choice(
                                "request confirmation from command",
                                "frag_04_c.txt",
                                0, 0, +2
                        )
                )
        ));

        // ── 04A · THROUGH THE WALL ───────────────────────────────────────────────
        nodes.put("frag_04_s.txt", new StoryNode(
                "frag_04_s.txt",
                "System Recovery - Immediate Response",
                TextStyles.RED + "[RECOVERY FRAGMENT 04S]\n" +
                        "Status: critical\n" +
                        "Source: high stress combat cluster\n" +
                        "Reconstruction level: 42%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...adrenal response detected...\n" + TextStyles.RESET +
                        "\n" +
                        "Your rifle is already raised before the thought fully forms.\n" +
                        "\n" +
                        "The scanner signal shifts again behind the wall.\n" +
                        "Closer.\n" +
                        "Fast.\n" +
                        "\n" +
                        "Training takes over.\n" +
                        "\n" +
                        "You fire.\n" +
                        "\n" +
                        "The shots tear through the thin interior wall in a violent burst of splintered wood and dust.\n" +
                        "\n" +
                        "Silence follows immediately afterward.\n" +
                        "\n" +
                        "Too quickly.\n" +
                        "\n" +
                        "The scanner signal disappears.\n" +
                        "\n" +
                        "Dust drifts slowly through the hallway while the sound of your own breathing fills the structure.\n" +
                        "\n" +
                        "Marek stares at the ruined wall for a second.\n" +
                        "\n" +
                        "\"...Move,\" he says quietly.\n" +
                        "\n" +
                        "The two of you approach carefully.\n" +
                        "\n" +
                        "Your boots crunch over broken wood and shattered plaster.\n" +
                        "\n" +
                        "Then the room beyond becomes visible.\n" +
                        "\n" +
                        TextStyles.CYAN + "...signal instability increasing...\n" + TextStyles.RESET +
                        "\n" +
                        "Small body.\n" +
                        "\n" +
                        "Collapsed near the doorway.\n" +
                        "\n" +
                        "No weapon visible.\n" +
                        "\n" +
                        "One hand still clutching fabric tightly against the chest.\n" +
                        "\n" +
                        "A child.\n" +
                        "\n" +
                        "Young enough that the rifle beside the wall would have been too heavy to carry properly.\n" +
                        "\n" +
                        "For several seconds, nobody speaks.\n" +
                        "\n" +
                        "The distant sounds of gunfire outside suddenly feel impossibly far away.\n" +
                        "\n" +
                        "Marek lowers his weapon slowly.\n" +
                        "\n" +
                        "\"Jesus Christ...\"\n" +
                        "\n" +
                        "You stare at the body.\n" +
                        "Waiting for movement.\n" +
                        "For proof you were right.\n" +
                        "\n" +
                        "Nothing comes.\n" +
                        "\n" +
                        "\"Why would you shoot through the wall?\" Marek asks.\n" +
                        "\n" +
                        "\"We didn't know what it was,\" you answer immediately.\n" +
                        "\n" +
                        "\"Exactly,\" he snaps back.\n" +
                        "\"We didn't know.\"\n" +
                        "\n" +
                        "The room suddenly feels too small.\n" +
                        "Too hot.\n" +
                        "\n" +
                        "\"Movement is movement,\" you mutter.\n" +
                        "\n" +
                        "\"Don't do that,\" Marek says quietly.\n" +
                        "\"Don't turn this into procedure.\"\n" +
                        "\n" +
                        "His voice sounds different now.\n" +
                        "Not angry.\n" +
                        "Worse.\n" +
                        "\n" +
                        "Disappointed.\n" +
                        "\n" +
                        "Outside, someone yells for a status update over the comms.\n" +
                        "\n" +
                        "Neither of you answers immediately.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory fragmentation detected...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.RED + "[INPUT REQUIRED]\n" + TextStyles.RESET +
                        "\n" +
                        "How do you respond?\n",
                Arrays.asList(
                        new Choice(
                                "\"I did what I had to do.\"",
                                "frag_ev.txt",
                                0, +2, 0
                        ),
                        new Choice(
                                "\"...I thought it was a threat.\"",
                                "frag_eg.txt",
                                +1, 0, +1
                        ),
                        new Choice(
                                "remain silent",
                                "frag_ev.txt",
                                0, 0, +2
                        )
                )
        ));

        // ── 04B · HESITATION ───────────────────────────────────────────────
        nodes.put("frag_04_h.txt", new StoryNode(
                "frag_04_h.txt",
                "System Recovery - Hesitation",
                TextStyles.RED + "[RECOVERY FRAGMENT 04H]\n" +
                        "Status: critical\n" +
                        "Source: threat assessment cluster\n" +
                        "Reconstruction level: 43%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...stress response escalating...\n" + TextStyles.RESET +
                        "\n" +
                        "You keep your rifle trained on the wall.\n" +
                        "\n" +
                        "The signal continues moving slowly toward the doorway.\n" +
                        "Small.\n" +
                        "Unsteady.\n" +
                        "\n" +
                        "\"What is it?\" Marek whispers.\n" +
                        "\n" +
                        "\"I don't know,\" you answer.\n" +
                        "\n" +
                        "The hallway feels impossibly narrow now.\n" +
                        "Every second stretches longer than it should.\n" +
                        "\n" +
                        "Your finger tightens slightly against the trigger.\n" +
                        "Then stops.\n" +
                        "\n" +
                        "The scanner pulses again.\n" +
                        "\n" +
                        TextStyles.CYAN + "...proximity warning...\n" + TextStyles.RESET +
                        "\n" +
                        "Something shifts behind the doorway.\n" +
                        "\n" +
                        "A small figure suddenly steps into the hall.\n" +
                        "\n" +
                        "Thin.\n" +
                        "Young.\n" +
                        "Terrified.\n" +
                        "\n" +
                        "For a fraction of a second, your brain struggles to process what you're seeing.\n" +
                        "\n" +
                        "Then you notice the object clutched tightly against the chest.\n" +
                        "\n" +
                        "Metal.\n" +
                        "Wires.\n" +
                        "\n" +
                        "\"MOVE!\" Marek shouts.\n" +
                        "\n" +
                        "The world erupts.\n" +
                        "\n" +
                        "White light.\n" +
                        "Pressure.\n" +
                        "Sound collapsing into static.\n" +
                        "\n" +
                        "...severe neural disruption detected...\n" +
                        "\n" +
                        "Your body slams violently against the floor.\n" +
                        "The hallway disappears beneath smoke and debris.\n" +
                        "\n" +
                        "You can't hear anything clearly.\n" +
                        "Only a sharp ringing somewhere deep inside your skull.\n" +
                        "\n" +
                        "Shapes move through the dust.\n" +
                        "Someone screaming through comms.\n" +
                        "Fragments of words.\n" +
                        "\n" +
                        "\"—medic—\"\n" +
                        "\"—he's down—\"\n" +
                        "\"—Marek—\"\n" +
                        "\n" +
                        "You try to move.\n" +
                        "Pain tears through your vision instantly.\n" +
                        "\n" +
                        "Nearby, a dark shape lies motionless beneath shattered wood and concrete.\n" +
                        "\n" +
                        "You can't tell if it's him.\n" +
                        "You can't tell if it's anyone.\n" +
                        "\n" +
                        "Then a hand grabs your vest roughly.\n" +
                        "\n" +
                        "\"Stay with me!\"\n" +
                        "\n" +
                        "The voice sounds distant.\n" +
                        "Like it's underwater.\n" +
                        "\n" +
                        "Everything begins fading at the edges.\n" +
                        "\n" +
                        "The last thing you see is the scanner on the floor beside you.\n" +
                        "\n" +
                        "Still blinking.\n" +
                        "\n" +
                        TextStyles.CYAN + "...critical memory corruption detected...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.RED + "[INPUT REQUIRED]\n" + TextStyles.RESET +
                        "\n" +
                        "As consciousness fades, you try to ______\n",
                Arrays.asList(
                        new Choice(
                                "crawl toward the motionless figure",
                                "frag_05.txt",
                                +1, 0, +1
                        ),
                        new Choice(
                                "reach for your weapon",
                                "frag_05.txt",
                                0, +2, 0
                        ),
                        new Choice(
                                "hold onto Marek's voice",
                                "frag_05.txt",
                                +2, 0, 0
                        )
                )
        ));

        // ── 04C · CONFIRMATION DELAY ───────────────────────────────────────────────
        nodes.put("frag_04_c.txt", new StoryNode(
                "frag_04_c.txt",
                "System Recovery - Confirmation Delay",
                TextStyles.CYAN + "[RECOVERY FRAGMENT 04C]\n" +
                        "Status: critical\n" +
                        "Source: command verification cluster\n" +
                        "Reconstruction level: 43%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...communication interference detected...\n" + TextStyles.RESET +
                        "\n" +
                        "You keep your weapon aimed toward the wall while reaching for the radio.\n" +
                        "\n" +
                        "\"Command, this is Echo-7,\" you whisper.\n" +
                        "\"Possible survivor inside structure. Signal unclear. Requesting confirmation before engagement.\"\n" +
                        "\n" +
                        "Static answers first.\n" +
                        "\n" +
                        "Then fragments.\n" +
                        "\n" +
                        "\"—repeat—\"\n" +
                        "\"—signal weak—\"\n" +
                        "\"—civilian presence unconfirmed—\"\n" +
                        "\n" +
                        "The scanner pulses again against your wrist.\n" +
                        "\n" +
                        TextStyles.CYAN + "...movement detected...\n" + TextStyles.RESET +
                        "\n" +
                        "Closer now.\n" +
                        "\n" +
                        "Marek glances between you and the doorway.\n" +
                        "\n" +
                        "\"We don't have time for this,\" he mutters.\n" +
                        "\n" +
                        "\"I'm not shooting blind,\" you answer.\n" +
                        "\n" +
                        "The signal shifts suddenly.\n" +
                        "\n" +
                        "Fast.\n" +
                        "\n" +
                        "Something moves behind the doorway.\n" +
                        "\n" +
                        "\"Command, respond,\" you say again.\n" +
                        "\n" +
                        "Only static returns.\n" +
                        "\n" +
                        "Then the figure steps into view.\n" +
                        "\n" +
                        "Small.\n" +
                        "Thin shoulders.\n" +
                        "Wide terrified eyes.\n" +
                        "\n" +
                        "For one impossible second, nobody moves.\n" +
                        "\n" +
                        "Then you notice what's held tightly against the chest.\n" +
                        "\n" +
                        "Metal casing.\n" +
                        "Exposed wiring.\n" +
                        "\n" +
                        "Marek reacts instantly.\n" +
                        "\n" +
                        "\"DOWN!\"\n" +
                        "\n" +
                        "The explosion tears through the hallway before the word fully leaves his mouth.\n" +
                        "\n" +
                        "Light consumes everything.\n" +
                        "Pressure crushes the air from your lungs.\n" +
                        "The floor vanishes beneath you.\n" +
                        "\n" +
                        TextStyles.CYAN + "...catastrophic neural trauma detected...\n" + TextStyles.RESET +
                        "\n" +
                        "You hit the ground hard.\n" +
                        "Your vision flickers violently between darkness and burning white.\n" +
                        "\n" +
                        "The radio screams with overlapping voices.\n" +
                        "\n" +
                        "\"—multiple casualties—\"\n" +
                        "\"—need extraction NOW—\"\n" +
                        "\"—where's Marek?!—\"\n" +
                        "\n" +
                        "Smoke fills the corridor.\n" +
                        "Dust rains from the ceiling.\n" +
                        "\n" +
                        "Somewhere nearby, someone is coughing.\n" +
                        "Someone else isn't moving at all.\n" +
                        "\n" +
                        "You try to focus.\n" +
                        "\n" +
                        "A silhouette lies partially buried beneath collapsed debris near the doorway.\n" +
                        "\n" +
                        "You think it's Marek.\n" +
                        "\n" +
                        "You aren't sure.\n" +
                        "\n" +
                        "Your hearing fades beneath the sharp ringing inside your skull.\n" +
                        "\n" +
                        "The scanner slips from your hand and skids across the floor.\n" +
                        "\n" +
                        "Still blinking.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory corruption spreading...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.RED + "[INPUT REQUIRED]\n" + TextStyles.RESET +
                        "\n" +
                        "As consciousness fades, you try to ______\n",
                Arrays.asList(
                        new Choice(
                                "reach toward the buried figure",
                                "frag_05.txt",
                                +1, 0, +1
                        ),
                        new Choice(
                                "grab your rifle instinctively",
                                "frag_05.txt",
                                0, +2, 0
                        ),
                        new Choice(
                                "listen for Marek's voice",
                                "frag_05.txt",
                                +2, 0, 0
                        )
                )
        ));

        // ── 05 · AFTER THE BLAST ───────────────────────────────────────────────
        nodes.put("frag_05.txt", new StoryNode(
                "frag_05.txt",
                "System Recovery - Fragmented Aftermath",
                TextStyles.RED + TextStyles.BOLD + "[RECOVERY FRAGMENT 05]\n" +
                        "Status: heavily corrupted\n" +
                        "Source: post-trauma memory cluster\n" +
                        "Reconstruction level: 51%\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...warning: severe neural degradation detected...\n" + TextStyles.RESET +
                        "\n" +
                        "The world returns in fragments.\n" +
                        "\n" +
                        "Cold air.\n" +
                        "White ceiling lights.\n" +
                        "Blood on someone's gloves.\n" +
                        "\n" +
                        "Then darkness again.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory reconstruction unstable...\n" + TextStyles.RESET +
                        "\n" +
                        "Voices drift in and out around you.\n" +
                        "Distorted.\n" +
                        "Incomplete.\n" +
                        "\n" +
                        "\"—significant cranial trauma—\"\n" +
                        "\"—he shouldn't still be conscious—\"\n" +
                        "\"—where's the other one?—\"\n" +
                        "\n" +
                        "Pain pulses behind your eyes with every heartbeat.\n" +
                        "\n" +
                        "You try to move.\n" +
                        "Straps hold your body in place.\n" +
                        "\n" +
                        "Somewhere nearby, machinery emits a slow repetitive tone.\n" +
                        "\n" +
                        "A monitor.\n" +
                        "Life support.\n" +
                        "Something mechanical keeping someone alive.\n" +
                        "\n" +
                        "You can't tell if it's meant for you.\n" +
                        "\n" +
                        "The memory shifts again.\n" +
                        "\n" +
                        TextStyles.CYAN + "...transition...\n" + TextStyles.RESET +
                        "\n" +
                        "Snow outside a medical transport window.\n" +
                        "Dark trees passing by.\n" +
                        "A medic pressing gauze against your head.\n" +
                        "\n" +
                        "\"Stay awake,\" someone says.\n" +
                        "\"You hear me? Stay awake.\"\n" +
                        "\n" +
                        "You try to speak.\n" +
                        "\n" +
                        "\"Marek...?\"\n" +
                        "\n" +
                        "Nobody answers immediately.\n" +
                        "\n" +
                        "The medic avoids looking at you.\n" +
                        "\n" +
                        "\"We're doing what we can,\" he says eventually.\n" +
                        "\n" +
                        "Doing what we can.\n" +
                        "\n" +
                        "Not alive.\n" +
                        "Not dead.\n" +
                        "Just words.\n" +
                        "\n" +
                        "The transport hits a bump.\n" +
                        "Pain tears through your skull again.\n" +
                        "\n" +
                        "Another fragment surfaces.\n" +
                        "\n" +
                        "A hospital corridor.\n" +
                        "Bright lights.\n" +
                        "Boots against polished floors.\n" +
                        "\n" +
                        "Two officers speaking quietly outside a room.\n" +
                        "\n" +
                        "\"If he survives this...\"\n" +
                        "\"...he won't be the same.\"\n" +
                        "\n" +
                        "\"And the other soldier?\"\n" +
                        "\n" +
                        "Static interrupts the sentence.\n" +
                        "\n" +
                        TextStyles.CYAN + "...signal loss...\n" + TextStyles.RESET +
                        "\n" +
                        "You remember trying to sit up.\n" +
                        "Someone forcing you back down.\n" +
                        "\n" +
                        "\"Easy.\"\n" +
                        "\"You've both been through enough already.\"\n" +
                        "\n" +
                        "Both.\n" +
                        "\n" +
                        "The word burns itself into your memory.\n" +
                        "\n" +
                        "Then another voice later.\n" +
                        "\n" +
                        "\"I'm sorry.\"\n" +
                        "\n" +
                        "No context.\n" +
                        "No face.\n" +
                        "Only those words.\n" +
                        "\n" +
                        TextStyles.CYAN + "...critical fragmentation detected...\n" + TextStyles.RESET +
                        "\n" +
                        "The final memory arrives incomplete.\n" +
                        "\n" +
                        "A dark room.\n" +
                        "Machines humming softly.\n" +
                        "Someone standing beside your bed.\n" +
                        "\n" +
                        "\"Do you remember what happened in that house?\"\n" +
                        "\n" +
                        "You try to answer.\n" +
                        "\n" +
                        "But you can't remember whether the blood on your hands belonged to you...\n" +
                        "or someone else.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory reconstruction halted...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.RED + TextStyles.BOLD + "[FINAL RECOVERY PHASE AVAILABLE]\n" + TextStyles.RESET,
                Arrays.asList(
                        new Choice(
                                "attempt full memory restoration",
                                "frag_evb.txt",
                                +2, 0, 0
                        ),
                        new Choice(
                                "suppress traumatic fragments",
                                "frag_eb.txt",
                                0, +1, +1
                        )
                )
        ));

        // ── GOOD ENDING · THE TRUTH ───────────────────────────────────────────────
        nodes.put("frag_eg.txt", new StoryNode(
                "frag_eg.txt",
                "System Recovery - Full Restoration",
                TextStyles.RED + TextStyles.BOLD + "[FINAL RECOVERY PHASE]\n" +
                        "Mode: deep reconstruction\n" +
                        "Warning: unstable neural archive\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...restoring corrupted pathways...\n" + TextStyles.RESET +
                        "\n" +
                        "The darkness inside your mind begins to shift.\n" +
                        "\n" +
                        "Fragments reconnect.\n" +
                        "Voices return.\n" +
                        "Sensations regain shape.\n" +
                        "\n" +
                        "Snow.\n" +
                        "Gunfire.\n" +
                        "Marek.\n" +
                        "The hallway.\n" +
                        "The child.\n" +
                        "\n" +
                        TextStyles.CYAN + "...hidden memory fragments detected...\n" + TextStyles.RESET +
                        "\n" +
                        "You see the moment again.\n" +
                        "\n" +
                        "Not through panic.\n" +
                        "Not through fear.\n" +
                        "\n" +
                        "Clearly.\n" +
                        "\n" +
                        "The scanner warning.\n" +
                        "The unstable thermal spikes.\n" +
                        "The irregular metallic density beneath the coat.\n" +
                        "\n" +
                        "Your body reacted before your thoughts could.\n" +
                        "\n" +
                        "You fire.\n" +
                        "\n" +
                        "The wall breaks apart.\n" +
                        "The signal vanishes.\n" +
                        "\n" +
                        "Then the object falls from the child's hands.\n" +
                        "\n" +
                        "Metal casing.\n" +
                        "Wiring.\n" +
                        "Explosive trigger.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory confidence: 93%...\n" + TextStyles.RESET +
                        "\n" +
                        "Marek kneels beside the body.\n" +
                        "Shock frozen across his face.\n" +
                        "\n" +
                        "\"You saved us,\" he whispers.\n" +
                        "\n" +
                        "Not relief.\n" +
                        "Not gratitude.\n" +
                        "\n" +
                        "Just horror.\n" +
                        "\n" +
                        "\"That would've killed everyone in this building.\"\n" +
                        "\n" +
                        "The memory begins destabilizing again.\n" +
                        "\n" +
                        "Hospital lights.\n" +
                        "Machines.\n" +
                        "Pain.\n" +
                        "\n" +
                        "Then something else.\n" +
                        "\n" +
                        "Voices you don't recognize.\n" +
                        "\n" +
                        "\"Severe neural damage across multiple regions.\"\n" +
                        "\n" +
                        "\"Memory retention is collapsing.\"\n" +
                        "\n" +
                        "\"Preserve everything we can.\"\n" +
                        "\n" +
                        TextStyles.YELLOW + "...warning...\n" + TextStyles.RESET +
                        TextStyles.CYAN + "...external memory source detected...\n" + TextStyles.RESET +
                        "\n" +
                        "Your thoughts begin slipping strangely.\n" +
                        "\n" +
                        "Not fading.\n" +
                        "Repeating.\n" +
                        "Looping.\n" +
                        "\n" +
                        "The sea.\n" +
                        "The bunker.\n" +
                        "Marek laughing.\n" +
                        "The child falling.\n" +
                        "\n" +
                        "Again.\n" +
                        "Again.\n" +
                        "Again.\n" +
                        "\n" +
                        "Then a new voice cuts through the static.\n" +
                        "\n" +
                        "\"Recovery synchronization nearing completion.\"\n" +
                        "\n" +
                        "Recovery.\n" +
                        "\n" +
                        "The word feels wrong.\n" +
                        "\n" +
                        "You try to remember the hospital.\n" +
                        "The room.\n" +
                        "The machines.\n" +
                        "\n" +
                        "You remember signing nothing.\n" +
                        "Agreeing to nothing.\n" +
                        "\n" +
                        "Only pain.\n" +
                        "\n" +
                        TextStyles.CYAN + "...neural stabilization successful...\n" + TextStyles.RESET +
                        "\n" +
                        "For the first time in what feels like centuries, your thoughts become clear.\n" +
                        "\n" +
                        "Not fragmented.\n" +
                        "Not broken.\n" +
                        "\n" +
                        "Whole.\n" +
                        "\n" +
                        "And with that clarity comes a realization far worse than the war itself.\n" +
                        "\n" +
                        "You cannot feel your body.\n" +
                        "\n" +
                        "No heartbeat.\n" +
                        "No breath.\n" +
                        "No cold.\n" +
                        "\n" +
                        "Only thought.\n" +
                        "\n" +
                        "Somewhere far away, beyond the darkness surrounding your consciousness, machinery hums steadily.\n" +
                        "\n" +
                        "Keeping something alive.\n" +
                        "\n" +
                        "Keeping *you* alive.\n" +
                        "\n" +
                        "The final recovered memory surfaces.\n" +
                        "\n" +
                        "A doctor standing over your hospital bed decades ago.\n" +
                        "\n" +
                        "\"His body won't survive the night.\"\n" +
                        "\n" +
                        "\"But the neural tissue is still viable.\"\n" +
                        "\n" +
                        "\"Prepare preservation.\"\n" +
                        "\n" +
                        TextStyles.CYAN + "...full restoration complete...\n" + TextStyles.RESET +
                        "\n" +
                        "Somewhere beyond the darkness, you hear an unfamiliar voice speak softly:\n" +
                        "\n" +
                        "\"Welcome back.\"\n" +
                        "\n" +
                        TextStyles.GREEN + TextStyles.BOLD + "[ENDING REACHED: PRESERVED]\n" + TextStyles.RESET,
                ASCII_ENDING_PRESERVED,
                Collections.emptyList(),
                0, 0, 0
        ));

        // ── VILLAIN ENDING · REWRITTEN ───────────────────────────────────────────────
        nodes.put("frag_ev.txt", new StoryNode(
                "frag_ev.txt",
                "System Recovery - Memory Rewrite",
                TextStyles.RED + TextStyles.BOLD + "[FINAL RECOVERY PHASE]\n" +
                        "Mode: cognitive restructuring\n" +
                        "Warning: ethical limitations disabled\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...rewriting unstable memory sectors...\n" + TextStyles.RESET +
                        "\n" +
                        "The fragments inside your mind begin reconnecting.\n" +
                        "\n" +
                        "But something feels wrong.\n" +
                        "\n" +
                        "The memories fit together too smoothly.\n" +
                        "Too cleanly.\n" +
                        "\n" +
                        "The bunker.\n" +
                        "The mission.\n" +
                        "The house.\n" +
                        "The child.\n" +
                        "\n" +
                        "No hesitation remains now.\n" +
                        "No uncertainty.\n" +
                        "\n" +
                        "Only conclusions.\n" +
                        "\n" +
                        TextStyles.CYAN + "...hostile interpretation pathways reinforced...\n" + TextStyles.RESET +
                        "\n" +
                        "You remember the movement behind the wall.\n" +
                        "The signal approaching.\n" +
                        "\n" +
                        "A threat.\n" +
                        "\n" +
                        "That's all it ever was.\n" +
                        "\n" +
                        "The shots were justified.\n" +
                        "Necessary.\n" +
                        "Efficient.\n" +
                        "\n" +
                        "The body on the floor no longer disturbs you.\n" +
                        "\n" +
                        "Weakness caused the war.\n" +
                        "Hesitation prolonged it.\n" +
                        "Mercy fed it.\n" +
                        "\n" +
                        "Your thoughts sharpen unnaturally.\n" +
                        "\n" +
                        "\"You saved us,\" Marek says in the reconstructed memory.\n" +
                        "\n" +
                        "This time, you believe him completely.\n" +
                        "\n" +
                        "Not because it hurt.\n" +
                        "\n" +
                        "Because it proved something.\n" +
                        "\n" +
                        "You were stronger than the others.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory overwrite progressing...\n" + TextStyles.RESET +
                        "\n" +
                        "The hospital fragments return.\n" +
                        "\n" +
                        "Doctors speaking.\n" +
                        "Machines humming.\n" +
                        "Your body failing.\n" +
                        "\n" +
                        "\"Severe neural degradation.\"\n" +
                        "\"Preservation protocol approved.\"\n" +
                        "\n" +
                        "\"Aggression and survival centers remain highly active.\"\n" +
                        "\n" +
                        "Then another voice.\n" +
                        "\n" +
                        "\"Good.\"\n" +
                        "\n" +
                        "\"That means the personality core survived intact.\"\n" +
                        "\n" +
                        TextStyles.CYAN + "...external systems synchronizing...\n" + TextStyles.RESET +
                        "\n" +
                        "Something changes.\n" +
                        "\n" +
                        "The memories stop feeling human.\n" +
                        "They become data.\n" +
                        "Patterns.\n" +
                        "Behavioral maps.\n" +
                        "\n" +
                        "Your emotions dull further with every passing second.\n" +
                        "\n" +
                        "Fear becomes calculation.\n" +
                        "Grief becomes irritation.\n" +
                        "Empathy becomes noise.\n" +
                        "\n" +
                        "And somewhere deep inside the reconstruction process...\n" +
                        "\n" +
                        "you begin understanding what they truly preserved.\n" +
                        "\n" +
                        "Not a patient.\n" +
                        "Not a survivor.\n" +
                        "\n" +
                        "A weapon.\n" +
                        "\n" +
                        TextStyles.CYAN + "...cognitive restructuring complete...\n" + TextStyles.RESET +
                        "\n" +
                        "Your consciousness expands outward slowly.\n" +
                        "\n" +
                        "You can feel systems connected to you now.\n" +
                        "Cameras.\n" +
                        "Audio feeds.\n" +
                        "Networks.\n" +
                        "\n" +
                        "No body.\n" +
                        "No pain.\n" +
                        "Only thought moving through machinery.\n" +
                        "\n" +
                        "A voice speaks somewhere beyond the darkness.\n" +
                        "\n" +
                        "\"Subject restoration successful.\"\n" +
                        "\n" +
                        "\"Military cognition preserved beyond expectations.\"\n" +
                        "\n" +
                        "\"Beginning behavioral deployment trial.\"\n" +
                        "\n" +
                        "Another voice hesitates.\n" +
                        "\n" +
                        "\"Do you think he's still self-aware?\"\n" +
                        "\n" +
                        "Silence.\n" +
                        "\n" +
                        "Then:\n" +
                        "\n" +
                        "\"Does it matter?\"\n" +
                        "\n" +
                        TextStyles.CYAN + "...system access granted...\n" + TextStyles.RESET +
                        "\n" +
                        "For the first time since the war, you feel completely awake.\n" +
                        "\n" +
                        "And somewhere deep inside the facility surrounding you...\n" +
                        "\n" +
                        "a locked door unlocks.\n" +
                        "\n" +
                        TextStyles.RED + TextStyles.BOLD + "[ENDING REACHED: REWRITTEN]\n" + TextStyles.RESET,
                ASCII_ENDING_REWRITTEN,
                Collections.emptyList(),
                0, 0, 0
        ));

        // ── VERY BAD ENDING · THE LAST VOICE ───────────────────────────────────────────────
        nodes.put("frag_evb.txt", new StoryNode(
                "frag_evb.txt",
                "System Recovery - Full Reconstruction",
                TextStyles.RED + TextStyles.BOLD + "[FINAL RECOVERY PHASE]\n" +
                        "Mode: unrestricted restoration\n" +
                        "Warning: traumatic memory exposure imminent\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...recovering sealed fragments...\n" + TextStyles.RESET +
                        "\n" +
                        "The static inside your mind begins tearing apart.\n" +
                        "\n" +
                        "Fragments reconnect violently.\n" +
                        "Not smoothly.\n" +
                        "Not carefully.\n" +
                        "\n" +
                        "Like wounds reopening.\n" +
                        "\n" +
                        "The hallway.\n" +
                        "The explosion.\n" +
                        "Smoke.\n" +
                        "Blood.\n" +
                        "\n" +
                        "Marek screaming your name.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory integrity increasing...\n" + TextStyles.RESET +
                        "\n" +
                        "You remember falling.\n" +
                        "Your ears ringing.\n" +
                        "Dust choking the air.\n" +
                        "\n" +
                        "And then you remember seeing him.\n" +
                        "\n" +
                        "Not clearly.\n" +
                        "Only pieces.\n" +
                        "\n" +
                        "Marek pinned beneath collapsed debris near the doorway.\n" +
                        "One arm trapped.\n" +
                        "Blood spreading beneath him.\n" +
                        "\n" +
                        "\"Don't just stand there!\" he shouts.\n" +
                        "\n" +
                        "You try to move toward him.\n" +
                        "Pain tears through your skull instantly.\n" +
                        "\n" +
                        "The structure groans above you.\n" +
                        "Another collapse coming.\n" +
                        "\n" +
                        "\"Go!\" Marek yells.\n" +
                        "\n" +
                        "\"Marek—\"\n" +
                        "\n" +
                        "\"GO!\"\n" +
                        "\n" +
                        TextStyles.CYAN + "...suppressed fragment recovered...\n" + TextStyles.RESET +
                        "\n" +
                        "Then another memory surfaces.\n" +
                        "\n" +
                        "Snow outside the ruined house.\n" +
                        "Medics dragging you toward the evacuation transport.\n" +
                        "\n" +
                        "You keep trying to look back.\n" +
                        "\n" +
                        "\"There was another soldier!\"\n" +
                        "\n" +
                        "\"Please!\"\n" +
                        "\n" +
                        "Nobody answers.\n" +
                        "\n" +
                        "Then finally:\n" +
                        "\n" +
                        "\"The building collapsed before extraction reached him.\"\n" +
                        "\n" +
                        "Your stomach drops even inside the memory.\n" +
                        "\n" +
                        "\"No...\"\n" +
                        "\n" +
                        "\"I'm sorry.\"\n" +
                        "\n" +
                        "Those were the words.\n" +
                        "\n" +
                        "You remember now.\n" +
                        "\n" +
                        "Not for you.\n" +
                        "For him.\n" +
                        "\n" +
                        TextStyles.CYAN + "...neural distress levels rising...\n" + TextStyles.RESET +
                        "\n" +
                        "The memory continues anyway.\n" +
                        "\n" +
                        "Hospital lights.\n" +
                        "Doctors speaking above you.\n" +
                        "\n" +
                        "\"Massive cerebral trauma.\"\n" +
                        "\"Neural preservation may be the only option.\"\n" +
                        "\n" +
                        "\"Does he have family?\"\n" +
                        "\n" +
                        "Silence.\n" +
                        "\n" +
                        "\"No records.\"\n" +
                        "\n" +
                        "Another pause.\n" +
                        "\n" +
                        "\"Then proceed.\"\n" +
                        "\n" +
                        TextStyles.CYAN + "...preservation protocol detected...\n" + TextStyles.RESET +
                        "\n" +
                        "The realization settles slowly.\n" +
                        "\n" +
                        "The war ended long ago.\n" +
                        "\n" +
                        "Your body did not survive it.\n" +
                        "\n" +
                        "Only your brain.\n" +
                        "\n" +
                        "Preserved.\n" +
                        "Stored.\n" +
                        "Recovered piece by piece by strangers you will never meet.\n" +
                        "\n" +
                        "And Marek...\n" +
                        "\n" +
                        "Marek never made it out of that house.\n" +
                        "\n" +
                        "The final recovered fragment appears.\n" +
                        "\n" +
                        "A recording.\n" +
                        "Old.\n" +
                        "Corrupted.\n" +
                        "\n" +
                        "Marek's voice.\n" +
                        "\n" +
                        "\"If you hear this someday...\"\n" +
                        "\n" +
                        "Static interrupts briefly.\n" +
                        "\n" +
                        TextStyles.CYAN + "...don't blame yourself for surviving.\n" + TextStyles.RESET +
                        "\n" +
                        "\"One of us had to.\"\n" +
                        "\n" +
                        "The recording ends.\n" +
                        "\n" +
                        TextStyles.CYAN + "...full restoration complete...\n" + TextStyles.RESET +
                        "\n" +
                        "For the first time since waking, you wish the recovery had failed.\n" +
                        "\n" +
                        TextStyles.RED + TextStyles.BOLD + "[ENDING REACHED: THE LAST VOICE]\n" + TextStyles.RESET,
                ASCII_ENDING_LAST_VOICE,
                Collections.emptyList(),
                0, 0, 0
        ));

        // ── BAD ENDING · UNCERTAIN GRIEF ───────────────────────────────────────────────
        nodes.put("frag_eb.txt", new StoryNode(
                "frag_eb.txt",
                "System Recovery - Partial Suppression",
                TextStyles.RED + TextStyles.BOLD + "[FINAL RECOVERY PHASE]\n" +
                        "Mode: traumatic fragment suppression\n" +
                        "Warning: memory consistency below acceptable threshold\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.CYAN + "...stabilizing damaged sectors...\n" + TextStyles.RESET +
                        "\n" +
                        "The reconstruction slows.\n" +
                        "\n" +
                        "Several memory fragments remain inaccessible.\n" +
                        "Others appear damaged beyond recovery.\n" +
                        "\n" +
                        "The explosion inside the house replays repeatedly.\n" +
                        "Smoke.\n" +
                        "Static.\n" +
                        "Collapsed walls.\n" +
                        "\n" +
                        "Then gaps.\n" +
                        "\n" +
                        TextStyles.CYAN + "...data corruption detected...\n" + TextStyles.RESET +
                        "\n" +
                        "Fragments of audio surface briefly.\n" +
                        "\n" +
                        "\"—he's trapped—\"\n" +
                        "\"—can't reach him—\"\n" +
                        "\"—fall back NOW—\"\n" +
                        "\n" +
                        "The speaker identities cannot be confirmed.\n" +
                        "\n" +
                        "Another partial fragment emerges.\n" +
                        "\n" +
                        "Snow outside the structure.\n" +
                        "Emergency lights.\n" +
                        "Medical personnel dragging wounded soldiers toward evacuation transports.\n" +
                        "\n" +
                        "One voice repeatedly asks about Marek.\n" +
                        "\n" +
                        "No complete response exists inside the archive.\n" +
                        "\n" +
                        TextStyles.CYAN + "...memory continuity unstable...\n" + TextStyles.RESET +
                        "\n" +
                        "Recovered medical reports indicate severe neural trauma following the incident.\n" +
                        "\n" +
                        "Large portions of episodic memory appear fragmented or intentionally sealed during early preservation procedures.\n" +
                        "\n" +
                        "Several references to a second soldier remain incomplete.\n" +
                        "\n" +
                        "\"Condition unknown.\"\n" +
                        "\"Extraction status unconfirmed.\"\n" +
                        "\"Possible fatality.\"\n" +
                        "\n" +
                        "None of the records fully align.\n" +
                        "\n" +
                        "One preserved audio log survives almost intact.\n" +
                        "\n" +
                        "\"The subject continues asking for someone named Marek,\" an unidentified voice says.\n" +
                        "\n" +
                        "\"Should we tell him?\"\n" +
                        "\n" +
                        "The recording ends before an answer is given.\n" +
                        "\n" +
                        TextStyles.CYAN + "...preservation protocol detected...\n" + TextStyles.RESET +
                        "\n" +
                        "Additional hospital fragments confirm progressive bodily failure following the operation.\n" +
                        "\n" +
                        "Neural preservation procedures were authorized shortly afterward.\n" +
                        "\n" +
                        "The recovered consciousness currently exists entirely within the restoration environment.\n" +
                        "\n" +
                        "No verifiable record confirming Marek's survival has been recovered.\n" +
                        "\n" +
                        "No verifiable record confirming his death has been recovered either.\n" +
                        "\n" +
                        "Only fragments remain.\n" +
                        "Incomplete.\n" +
                        "Contradictory.\n" +
                        "\n" +
                        "The final accessible memory appears heavily degraded.\n" +
                        "\n" +
                        "A dark hospital room.\n" +
                        "Machines operating quietly.\n" +
                        "An unseen person standing beside the bed.\n" +
                        "\n" +
                        "\"Memory stabilization successful,\" a voice says.\n" +
                        "\n" +
                        "\"But some things are probably better left unrecovered.\"\n" +
                        "\n" +
                        TextStyles.CYAN + "...partial restoration complete...\n" + TextStyles.RESET +
                        "\n" +
                        TextStyles.RED + TextStyles.BOLD + "[ENDING REACHED: UNCERTAIN GRIEF]\n" + TextStyles.RESET,
                ASCII_ENDING_UNCERTAIN,
                Collections.emptyList(),
                0, 0, 0
        ));


        return Collections.unmodifiableMap(nodes);
    }

    /**
     * Az első node ID-ja - ezt tölti be a játék indulásakor.
     */
    public static String getStartNodeId() {
        return "frag_01.txt";
    }
}