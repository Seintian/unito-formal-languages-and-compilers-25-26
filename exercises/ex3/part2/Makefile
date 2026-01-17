MATCH_ROOT=../../..
PKG=exercises.ex3.part2
MAIN=Parser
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
