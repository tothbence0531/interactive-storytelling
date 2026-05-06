package services;

import views.HelpView;

public class HelpService {
    private final HelpView helpView;

    public HelpService(HelpView hV) {
        helpView=hV;
    }

    public void printHelp() {
        helpView.showAvailableCommands();
    }
}
