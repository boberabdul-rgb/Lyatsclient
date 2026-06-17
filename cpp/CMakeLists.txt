cmake_minimum_required(VERSION 3.10)
project(lyatsclient)

# Знаходимо JNI автоматично
find_package(JNI REQUIRED)

add_library(lyatsclient SHARED src/lyatsclient.cpp)

# Додаємо шлях до заголовків JNI
target_include_directories(lyatsclient PRIVATE ${JNI_INCLUDE_DIRS})