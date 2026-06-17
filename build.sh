#!/bin/bash
set -e

# Вказуємо шлях до Java
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk

echo "🏗️ 1. Збірка C++ бібліотеки..."
mkdir -p cpp/build
cd cpp/build

# Передаємо шлях до Java в CMake, щоб він знайшов jni.h
cmake -DJAVA_HOME=$JAVA_HOME ..
make

cd ../..

echo "📂 2. Копіювання бібліотеки..."
mkdir -p ~/.lyatsclient/natives
cp cpp/build/liblyatsclient.so ~/.lyatsclient/natives/

echo "☕ 3. Збірка Java мода..."
./gradlew clean build

echo "🚚 4. Копіювання в папку модів..."
cp build/libs/lyatsclient-1.0.0.jar ~/.minecraft/mods/ || echo "Папка mods не знайдена."

echo "✅ ВСЕ ГОТОВО!"