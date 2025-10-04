cmake_minimum_required(VERSION 3.4.1)

add_library(inputmonitor SHARED inputmonitor.cpp)

find_library(log-lib log)

target_link_libraries(inputmonitor ${log-lib})
