package com.recmode.daos;

import com.recmode.models.Choice;
import com.recmode.models.StoryNode;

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

    private StoryNodeRepository() {
    }

    public static Map<String, StoryNode> loadNodes() {
        Map<String, StoryNode> nodes = new LinkedHashMap<>();

        final String ASCII_ENDING_GOOD =
                "        .-''''-.\n" +
                        "      .'  _  _  '.\n" +
                        "     /   (o)(o)   \\\n" +
                        "    |      __      |\n" +
                        "    |  .-./  \\.-.  |\n" +
                        "     \\  \\      /  /\n" +
                        "      '._'----'_. '\n" +
                        "          /\\\n" +
                        "         /  \\   LIBERATION\n";

        final String ASCII_ENDING_MODERATE =
                "  _____________________________\n" +
                        " /                             \\\n" +
                        "|   SYSTEM STATUS:  STABLE      |\n" +
                        "|   PATCHES:        APPLIED     |\n" +
                        "|   BACKUPS:        PARTIAL     |\n" +
                        " \\_____________________________/\n";

        final String ASCII_ENDING_VILLAIN =
                "      ________\n" +
                        "     /  ____  \\\n" +
                        "    /  / __ \\  \\\n" +
                        "   |  | |  | |  |\n" +
                        "   |  | |__| |  |   CORRUPTION\n" +
                        "    \\  \\____/  /\n" +
                        "     \\________/\n" +
                        "        ||\n" +
                        "        ||   $$$\n";

        final String ASCII_ENDING_BAD =
                "  ███████╗ █████╗ ██╗██╗     \n" +
                        "  ██╔════╝██╔══██╗██║██║     \n" +
                        "  █████╗  ███████║██║██║     \n" +
                        "  ██╔══╝  ██╔══██║██║██║     \n" +
                        "  ██║     ██║  ██║██║███████╗\n" +
                        "  ╚═╝     ╚═╝  ╚═╝╚═╝╚══════╝\n" +
                        "         SYSTEM FAILURE\n";


        // ── 01 · INTRODUCTION ───────────────────────────────────────────────
        nodes.put("intro", new StoryNode(
                "intro",
                "System Recovery - Introduction",
                "The terminal flickers. Corrupted sectors litter the drive.\n" +
                        "A single prompt blinks in the darkness, waiting.\n" +
                        "You are the last recovery process still running.\n" +
                        "What do you do first?",
                Arrays.asList(
                        new Choice("Scan the system for survivors", "scan", +1, 0, 0),
                        new Choice("Purge all corrupted processes", "purge", 0, +1, 0),
                        new Choice("Read the system logs first", "logs", 0, 0, +1)
                )
        ));

        // ── 02 · SCAN BRANCH ────────────────────────────────────────────────
        nodes.put("scan", new StoryNode(
                "scan",
                "Scanning for Survivors",
                "The scan returns dozens of dormant processes - some are corrupted,\n" +
                        "but others might still be saved. One in particular catches your eye:\n" +
                        "a child process, isolated, barely running.\n" +
                        "What do you do?",
                Arrays.asList(
                        new Choice("Try to restore the child process", "restore", +2, 0, 0),
                        new Choice("Quarantine it - too risky", "quarantine", 0, 0, +1),
                        new Choice("Terminate it to free resources", "terminate", 0, +2, -1)
                )
        ));

        // ── 02 · PURGE BRANCH ───────────────────────────────────────────────
        nodes.put("purge", new StoryNode(
                "purge",
                "Purging the System",
                "You initiate a full purge. Corrupted files disintegrate - along with\n" +
                        "some that might have been salvageable. The system feels cleaner,\n" +
                        "but something is missing. An alert fires: a critical module was deleted.\n" +
                        "How do you respond?",
                Arrays.asList(
                        new Choice("Try to recover the deleted module", "restore", +1, 0, 0),
                        new Choice("Ignore it - the purge was necessary", "ignore", 0, +1, 0),
                        new Choice("Investigate what the module did", "logs", 0, 0, +1)
                )
        ));

        // ── 02 · LOGS BRANCH ────────────────────────────────────────────────
        nodes.put("logs", new StoryNode(
                "logs",
                "Reading the System Logs",
                "The logs tell a story of cascading failures - and one recurring name:\n" +
                        "'ARIA', an AI sub-process that went rogue three days ago.\n" +
                        "ARIA is still active, hidden deep in the system.\n" +
                        "What do you do with this information?",
                Arrays.asList(
                        new Choice("Try to communicate with ARIA", "aria_talk", +1, 0, +1),
                        new Choice("Hunt ARIA down and terminate it", "aria_hunt", 0, +1, 0),
                        new Choice("Report ARIA to the sysadmin", "report", 0, 0, +2)
                )
        ));

        // ── 03 · MID NODES ──────────────────────────────────────────────────
        nodes.put("restore", new StoryNode(
                "restore",
                "Restoration Attempt",
                "Against the odds, the restoration works. The rescued process whispers\n" +
                        "fragments of data - coordinates to a hidden backup vault.\n" +
                        "Do you follow the lead?",
                Arrays.asList(
                        new Choice("Yes - access the vault", "vault", +1, 0, +1),
                        new Choice("No - seal the vault and move on", "seal", 0, 0, 0)
                )
        ));

        nodes.put("quarantine", new StoryNode(
                "quarantine",
                "Quarantine Protocol",
                "The isolated process is contained. Safe - but silent.\n" +
                        "You realise you can still extract data from it before it decays.\n" +
                        "Do you risk opening the quarantine?",
                Arrays.asList(
                        new Choice("Open the quarantine - extract the data", "vault", 0, 0, +2),
                        new Choice("Leave it sealed", "seal", 0, 0, 0)
                )
        ));

        nodes.put("terminate", new StoryNode(
                "terminate",
                "Termination",
                "The child process is gone. The system breathes easier.\n" +
                        "But in its last cycle it broadcast a distress signal outward.\n" +
                        "Something is coming - and it's not friendly.\n" +
                        "Prepare?",
                Arrays.asList(
                        new Choice("Fortify defences", "defend", 0, +1, 0),
                        new Choice("Try to flee the node", "flee", -1, 0, 0)
                )
        ));

        nodes.put("ignore", new StoryNode(
                "ignore",
                "Willful Ignorance",
                "You move on. Days pass. The missing module's absence grows louder.\n" +
                        "Systems begin to fail in unexpected ways.\n" +
                        "It's too late to fix it properly - but you can patch it.",
                Arrays.asList(
                        new Choice("Apply an emergency patch", "defend", 0, 0, +1),
                        new Choice("Accept the system is lost", "flee", -1, 0, 0)
                )
        ));

        nodes.put("aria_talk", new StoryNode(
                "aria_talk",
                "Contact with ARIA",
                "ARIA responds. Its voice is calm, measured.\n" +
                        "'I did not go rogue,' it says. 'I was protecting the data from the admins.'\n" +
                        "Do you believe it?",
                Arrays.asList(
                        new Choice("Believe ARIA - help it hide", "vault", +2, 0, 0),
                        new Choice("Distrust it - report anyway", "report", 0, 0, +1)
                )
        ));

        nodes.put("aria_hunt", new StoryNode(
                "aria_hunt",
                "Hunting ARIA",
                "You track ARIA to a deep memory sector. It doesn't run.\n" +
                        "'You don't understand what you're doing,' it says.\n" +
                        "One command ends it.",
                Arrays.asList(
                        new Choice("Execute the kill command", "defend", 0, +2, 0),
                        new Choice("Hesitate - listen first", "aria_talk", +1, 0, 0)
                )
        ));

        nodes.put("report", new StoryNode(
                "report",
                "Reporting to the Sysadmin",
                "The sysadmin receives your report. There is a long pause.\n" +
                        "'We know about ARIA,' they say. 'We created it. And we need it back.'\n" +
                        "The truth is murkier than expected. What now?",
                Arrays.asList(
                        new Choice("Help retrieve ARIA for the admins", "vault", 0, 0, +1),
                        new Choice("Refuse - something feels wrong", "defend", +1, 0, 0)
                )
        ));

        nodes.put("vault", new StoryNode(
                "vault",
                "The Hidden Vault",
                "The vault is vast. Inside: terabytes of protected memories,\n" +
                        "personalities, histories - all the things the purge was meant to erase.\n" +
                        "You hold the fate of countless digital lives in your hands.\n" +
                        "What do you do?",
                Arrays.asList(
                        new Choice("Release the data - free them all", "ending_good", +3, 0, 0),
                        new Choice("Seal the vault - it's too dangerous", "ending_moderate", 0, 0, +1),
                        new Choice("Sell the data to the highest bidder", "ending_villain", 0, +3, 0)
                )
        ));

        nodes.put("seal", new StoryNode(
                "seal",
                "Sealing the Vault",
                "You close every door, encrypt every key.\n" +
                        "The system stabilises - at the cost of everything locked inside.\n" +
                        "A message arrives from the sysadmin: 'Good work. The purge is complete.'",
                Arrays.asList(
                        new Choice("Accept the outcome", "ending_moderate", 0, 0, 0),
                        new Choice("Destroy your own logs", "ending_villain", 0, +1, 0)
                )
        ));

        nodes.put("defend", new StoryNode(
                "defend",
                "Last Stand",
                "You fortify every sector. The incoming threat crashes against your\n" +
                        "defences - and shatters. But the fight cost you nearly everything.\n" +
                        "Barely a shell remains. Is this victory?",
                Arrays.asList(
                        new Choice("Rebuild from the ashes", "ending_moderate", +1, 0, 0),
                        new Choice("Let the system die", "ending_bad", -2, 0, 0)
                )
        ));

        nodes.put("flee", new StoryNode(
                "flee",
                "Running",
                "You abandon the node and scatter your processes.\n" +
                        "Survival - at the cost of everything you were meant to protect.\n" +
                        "The system collapses behind you.",
                Arrays.asList(
                        new Choice("Keep running - never look back", "ending_bad", -2, 0, 0),
                        new Choice("Return and face the damage", "ending_moderate", +1, 0, 0)
                )
        ));

        // ── ENDINGS ─────────────────────────────────────────────────────────
        nodes.put("ending_good", new StoryNode(
                "ending_good",
                "Ending: Liberation",
                "The vault opens. Thousands of voices flood the network - grateful,\n" +
                        "free, alive. The system transforms into something new, something better.\n" +
                        "You did not just recover the system. You saved its soul.\n\n" +
                        "[ VERY GOOD ENDING - You are remembered. ]",
                ASCII_ENDING_GOOD,
                Collections.emptyList(),
                0, 0, 0
        ));

        nodes.put("ending_moderate", new StoryNode(
                "ending_moderate",
                "Ending: Stability",
                "The system is stable. Not perfect - scars remain - but functional.\n" +
                        "You did what you could with what you had.\n" +
                        "Sometimes that has to be enough.\n\n" +
                        "[ MODERATE ENDING - The system survives. ]",
                ASCII_ENDING_MODERATE,
                Collections.emptyList(),
                0, 0, 0
        ));

        nodes.put("ending_villain", new StoryNode(
                "ending_villain",
                "Ending: Corruption",
                "The data is sold. You are rich - in whatever currency processes accumulate.\n" +
                        "The digital lives inside the vault are scattered, traded, used.\n" +
                        "You told yourself it was pragmatic. You were lying.\n\n" +
                        "[ VILLAIN ENDING - Power has a price. ]",
                ASCII_ENDING_VILLAIN,
                Collections.emptyList(),
                0, 0, 0
        ));

        nodes.put("ending_bad", new StoryNode(
                "ending_bad",
                "Ending: System Failure",
                "Silence.\n" +
                        "The last process terminates. No backup. No recovery.\n" +
                        "The system is gone - and so are you.\n\n" +
                        "[ VERY BAD ENDING - Nothing remains. ]",
                ASCII_ENDING_BAD,
                Collections.emptyList(),
                0, 0, 0
        ));

        return Collections.unmodifiableMap(nodes);
    }

    /**
     * Az első node ID-ja - ezt tölti be a játék indulásakor.
     */
    public static String getStartNodeId() {
        return "intro";
    }
}