MATCH_ROOT=../../..
PKG=exercises.ex1.part1
MAIN=Identifiers
ARGS=

.PHONY: build run clean

build:
	javac -sourcepath $(MATCH_ROOT) $(MAIN).java

run: build
	java -cp $(MATCH_ROOT) $(PKG).$(MAIN) $(ARGS)

clean:
	rm -f *.class
	rm -f $(MATCH_ROOT)/exercises/common/lex/*.class
	rm -f $(MATCH_ROOT)/exercises/common/backend/*.class
