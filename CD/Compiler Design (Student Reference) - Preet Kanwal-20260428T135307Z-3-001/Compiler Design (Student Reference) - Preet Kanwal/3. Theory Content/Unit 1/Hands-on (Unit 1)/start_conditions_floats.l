%{
#include <stdio.h>
int n = 0;
%}

%x decimal

%%

[0-9]+\.   BEGIN(decimal);
<decimal>[0-9]+ { n += yyleng; }
<decimal>[^0-9] { printf("Precision = %d\n", n); n = 0; BEGIN(INITIAL); }

%%

int yywrap()
{
    return 1;
}

int main()
{
    yyin = fopen("input.txt", "r");
    yylex();
    fclose(yyin);
    return 0;
}
