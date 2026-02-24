MAIN_CLASS = App

SRC_DIR = src
BIN_DIR = bin
LIB_DIR = lib

SOURCES := $(shell find $(SRC_DIR) -name "*.java")

CLASSPATH = $(BIN_DIR):$(LIB_DIR)/*

build:
	mkdir -p $(BIN_DIR)
	javac -cp "$(LIB_DIR)/*" -d $(BIN_DIR) $(SOURCES)

run: build
	java -cp "$(CLASSPATH)" $(MAIN_CLASS)

clean:
	rm -rf $(BIN_DIR)