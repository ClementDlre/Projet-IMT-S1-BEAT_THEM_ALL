package fr.imt.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.LogManager;

public class CustomLogger {
    public static java.util.logging.Logger createLogger() {
        LogManager logManager = LogManager.getLogManager();
        java.util.logging.Logger l = java.util.logging.Logger.getLogger("fr.imt.Game");

        try {
            logManager.readConfiguration( new FileInputStream("src/main/resources/logging.properties") );
        } catch ( IOException exception ) {
            l.log( Level.SEVERE, "Cannot read configuration file", exception );
        }


        FileHandler fh = null;
        try {
            fh = new FileHandler("src/main/resources/game.log");
        } catch (SecurityException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        l.addHandler(fh);
        l.setUseParentHandlers(false);
        return l;
    }
}
