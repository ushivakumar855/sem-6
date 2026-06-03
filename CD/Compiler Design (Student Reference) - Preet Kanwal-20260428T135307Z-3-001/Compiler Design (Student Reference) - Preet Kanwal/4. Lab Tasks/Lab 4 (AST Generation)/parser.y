%{
	#include "abstract_syntax_tree.c"
	#include <stdio.h>
	#include <stdlib.h>
	#include <string.h>
	void yyerror(char* s); 		// error handling function
	int yylex(); 			// declare the function performing lexical analysis
	extern int yylineno; 		// track the line number
%}

%union	// union to allow nodes to store return different datatypes
{
	char* text;
	expression_node* exp_node;
}

%token <text> T_ID T_NUM

%type <exp_node> E T F ASSGN START

/* specify start symbol */
%start START


%%
START : ASSGN	{ display_exp_tree($1); printf("Valid syntax\n"); YYACCEPT;

/* Grammar for assignment */
ASSGN : T_ID '=' E	
	;

/* Expression Grammar */
E : E '+' T 	
  | E '-' T 
  | T 	
  ;
	
	
T : T '*' F 
  | T '/' F 	
  | F 
  ;

F : '(' E ')' 
  | T_ID
  | T_NUM
  ;

%%


/* error handling function */
void yyerror(char* s)
{
	printf("Error :%s at %d \n",s,yylineno);
}


/* main function - calls the yyparse() function which will in turn drive yylex() as well */
int main(int argc, char* argv[])
{
	yyparse();
	return 0;
}