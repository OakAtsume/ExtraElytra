package net.oak.extraelytra;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KittyInitializer implements ClientModInitializer {

    private static boolean initialized;
    public static final Logger LOGGER = LoggerFactory.getLogger("meow");

//    @Override
//    public void () {
//        if (initialized) {
//            throw new RuntimeException("Already Running!!");
//        }
//        ExtraElytra.INSTANCE.initialize();
//        initialized = true;
//        LOGGER.info("Starting Main Client...!");
//
//    }


    @Override
    public void onInitializeClient() {
        LOGGER.info("I'm Here!");
        if (initialized) {
            throw new RuntimeException("Already Running!!");
        }
        ExtraElytra.INSTANCE.initialize();
        initialized = true;
        LOGGER.info("Starting Main Client...!");

    }
}
