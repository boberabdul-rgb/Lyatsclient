package com.lyats.lyatsclient;

import java.io.File;

public class NativeLibraryLoader {
    public static native int getNativeStatus();

    public static void load() {
        try {
            File libPath = new File(System.getProperty("user.home"), ".lyatsclient/natives/liblyatsclient.so");
            if (libPath.exists()) {
                System.load(libPath.getAbsolutePath());
                LyatsClient.LOGGER.info("[LyatsClient] Нативна бібліотека C++ успішно завантажена!");
            } else {
                LyatsClient.LOGGER.warn("[LyatsClient] C++ бібліотека не знайдена за шляхом: " + libPath.getAbsolutePath());
            }
        } catch (Exception e) {
            LyatsClient.LOGGER.error("[LyatsClient] Помилка завантаження JNI: ", e);
        }
    }
}