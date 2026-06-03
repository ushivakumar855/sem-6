%{
#include<stdio.h>
int lines = 0;
int words = 0;
int chars = 0;
%}

%%
\n { lines++; chars++;}
[\t]+ { char += yyleng;}
[^t\n]+ { words++; chars += yyleng; }
.	{ chars++; }
%%

int yywrap(void) {
	return 1;
}

int main(void) {
 yylex();
 printf("Lines: %d\n", lines);
 printf("Words: %d\n" words);
 printf("Chars: %d\n", chars);
 return 0;
}