package com.recmode.scripts;

import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;

import com.recmode.services.ExitService;
import com.recmode.services.HelpService;
import com.recmode.services.ListService;
import com.recmode.services.OpenService;
import com.recmode.services.WhoAmIService;

public class ScriptManager {
    private final Map<String, Script> commands = new HashMap<>();

    public ScriptManager(ExitService exitService, HelpService helpService, WhoAmIService whoAmIService, ListService listService, OpenService openService) {
        commands.put("help", new Help(helpService));
        commands.put("list", new List(listService));
        commands.put("whoami", new WhoAmI(whoAmIService));
        commands.put("open", new Open(openService));
        commands.put("exit", new Exit(exitService));
    }

    public boolean hasCommand(String command) {
        return commands.containsKey(command);
    }

    public void executeCommand(String command, String[] args) {
        Script script = commands.get(command);
        if (script != null) {
            script.execute(args);
        }
    }

    public Set<String> getAvailableCommands() {
        return Collections.unmodifiableSet(commands.keySet());
    }
}
