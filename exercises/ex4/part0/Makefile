MATCH_ROOT=../../..
PKG=exercises.ex4.part0
MAIN=Simple_translator

run:
	javac -sourcepath $(MATCH_ROOT) $(MAIN).java
	java -cp $(MATCH_ROOT) $(PKG).$(MAIN)

clean:
	rm -f *.class
	rm -f $(MATCH_ROOT)/exercises/common/lex/*.class
	rm -f $(MATCH_ROOT)/exercises/common/backend/*.class
	if [ -f Output.j ]; then rm Output.j; fi
