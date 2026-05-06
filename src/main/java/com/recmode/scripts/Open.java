package scripts;

import services.OpenService;

public class Open implements Script {
    private final OpenService openService;

    public Open(OpenService openService) {
        this.openService = openService;
    }

    @Override
    public void execute(String[] args) {
        String fileName = args.length > 0 ? args[0] : "";
        openService.openFile(fileName);
    }
}
