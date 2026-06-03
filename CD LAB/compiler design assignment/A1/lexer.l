%{
#include "parser.tab.h"
#include <stdio.h>

int yylineno=1;
%}

DIGIT   [0-9]
LETTER  [a-zA-Z_]
ID      {LETTER}({LETTER}|{DIGIT})*

%%

[ \t]+ ;
\n { yylineno++; }

"//".* ;
"/*"([^*]|\*+[^*/])*\*+"/" ;

"int"|"float"|"char"|"double" { return TYPE; }

"if" { return IF; }
"else" { return ELSE; }
"do" { return DO; }
"while" { return WHILE; }

"for"    { return FOR; }
"switch" { return SWITCH; }
"case"   { return CASE; }
"default" { return DEFAULT; }
"break"  { return BREAK; }
"&&"     { return AND; }
"||"     { return OR; }
"++"     { return INC; }
"--"     { return DEC; }
":"      { return ':'; }
"["      { return '['; }
"]"      { return ']'; }




{ID} { return ID; }

{DIGIT}+ { return NUM; }

"+" { return PLUS; }
"-" { return MINUS; }
"*" { return MUL; }
"/" { return DIV; }

"=" { return ASSIGN; }

">"|"<"|">="|"<="|"=="|"!=" { return RELOP; }

";" return ';';
"," return ',';
"(" return '(';
")" return ')';
"{" return '{';
"}" return '}';

. { printf("Illegal character %s\n", yytext); }

%%
int yywrap(){ return 1; }