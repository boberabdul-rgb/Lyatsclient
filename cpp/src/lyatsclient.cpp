#include <jni.h>

extern "C" {
    // Назва методу МАЄ точно збігатися зі структурою пакетів у Java:
    // Java_пакет_клас_метод
    JNIEXPORT jint JNICALL Java_com_lyats_lyatsclient_NativeLibraryLoader_getNativeStatus(JNIEnv* env, jclass clazz) {
        // Повертаємо код 200 (як статус ОК).
        // Пізніше тут буде математика, вирахування FPS або обробка пакетів.
        return 200;
    }
}