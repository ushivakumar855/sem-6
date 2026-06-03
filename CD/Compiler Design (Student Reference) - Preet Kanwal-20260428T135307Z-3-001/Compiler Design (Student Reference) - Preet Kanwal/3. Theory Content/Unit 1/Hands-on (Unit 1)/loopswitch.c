#include <stdio.h>
#include <string.h>
#include <stdlib.h>

// Note that the input code should end with a "#".

int letter(char);
int digit(char);

//Assuming program size to be < 80 and token size to be < 8
char prog[80];
char token[8];

char ch;
int syn; //id values of tokens
int p_index = 0; //iterate through the program
int t_index = 0; //iterate through the token
int n; 
int sum; //value of a number token

//keywords that this program can identify
char *keywords_list[7] = {
  "int", "char", "float", "if", "while", "else", "for"
};

int main(int argc, char const *argv[])
{
    //enter input program code, append with #
    //input is stored in prog
    printf("Please input string: \n");
    p_index = 0;
	do
	{
		ch = getchar();
		prog[p_index++] = ch;
	} while(ch!='#');
	
    p_index = 0;
    //iterates through the input, detects tokens
	do
	{	 
        ch = prog[p_index++];
        //it ignores all whitespaces and moves to the first symbol of the next token
        while(ch == ' ' || ch=='\n')
            ch = prog[p_index++];
        
        //identify whether the token is a keyword by comparing with the list of keywords - keywords_list
        //if the token starts with a letter, it is an identifier
        if(letter(ch))
        {
            t_index = 0;
            //if the following symbols of the token are either alphabets or numbers, it is an identifier
            while(letter(ch) || digit(ch))
            {
                token[t_index] = ch;
                t_index++;
                ch = prog[p_index++];
            }
            token[t_index++] = '\0';
            p_index--; //to go back one step because of extra character that was read
            syn = 10;
            //checking if the identified token is a part of the keywords list
            for (n = 0; n < 7; n++)
            {
                if (strcmp(token, keywords_list[n]) == 0)
                    {
                        syn = n + 1;
                        break;
                    }	
            }
        }
        //identify whether the token is a number
        else if(digit(ch))
        {
            sum = 0;
            //go through all the digits and get the actual number
            while(digit(ch))
            {
                sum = sum * 10 + ch - '0';
                ch = prog[p_index++];
            }
            p_index--;
            syn = 11;
        }
        //identify symbols - >,>=,<,<=,=,:,:=,+,-,*,/,(,),;
        else
            switch(ch)
            {
                // <, <=, <>
                case'<':
                            t_index = 0;
                            token[t_index++] = ch;
                            ch = prog[p_index++];
                            //checking for "<>"
                            if (ch == '>')
                            {
                                syn = 21;
                                token[t_index++] = ch;
                            }
                            //checking for "<="
                            else if(ch == '=')
                            {
                                syn = 22;
                                token[t_index++] = ch;
                            }
                            // "<"
                            else
                            {
                                syn = 20;
                                p_index--;
                            }
                            break;
                // >, >=, >>
                case'>':
                            t_index = 0;
                            token[t_index++] = ch;
                            ch = prog[p_index++];
                            // checking for ">="
                            if (ch == '=')
                            {
                                syn = 24;
                                token[t_index++] = ch;
                            }
                            //checking for ">"
                            else
                            {
                                syn = 23;
                                p_index--;
                            }
                            break;
                // : , :=
                case':':
                            t_index = 0;
                            token[t_index++] = ch;
                            ch = prog[p_index++];
                            //checking for ":="
                            if (ch == '=')
                            {
                                syn = 18;
                                token[t_index++] = ch;
                            }
                            //checking for ":"
                            else
                            {
                                syn = 17;
                                p_index--;
                            }
                            break;
                
                case'+':    syn = 13; token[0] = ch; break;
                case'-':    syn = 14; token[0] = ch; break;
                case'*':    syn = 15; token[0] = ch; break;
                case'/':    syn = 16; token[0] = ch; break;
                case'=':    syn = 20; token[0] = ch; break;
                case';':    syn = 26; token[0] = ch; break;
                case'(':    syn = 27; token[0] = ch; break;
                case')':    syn = 28; token[0] = ch; break;
                case'#':    syn = 0;  token[0] = ch; break;
                default:
                    syn = -1;
            }
        
        //print token type and token or input error if any
        switch(syn)
        {
            case 11:    printf("(Number, %8d)\n",sum); break;
            case -1:    printf("input error\n"); break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:     printf("(Keyword, %s)\n", token); break;
            case 10:    printf("(Identifier, %s)\n", token); break;
            default:    printf("(%2d, %8s)\n", syn, token);
        }
	} while(syn != 0);
	return 0;
}

//function to check if the character is an alphabet
int letter(char cha)
{
	if(cha >= 'a' && cha <= 'z')
		return 1;
	else
		return 0;
}

//function to check if the character is a number
int digit(char cha)
{
	if(cha >= '0' && cha <= '9')
		return 1;
	else
		return 0;
}


/*
Sample input - 
int a = 10;#

Sample output 1-
(Keyword, int)
(Identifier, a)
(25,        =)
(Number,       10)
(26,        ;)
( 0,        #)

Sample input 2-
float x = 5;
float y = 10;
float z = x + y;#

Sample output -
(Keyword, float)
(Identifier, x)
(20,        =)
(Number,        5)
(26,        ;)
(Keyword, float)
(Identifier, y)
(20,        =)
(Number,       10)
(26,        ;)
(Keyword, float)
(Identifier, z)
(20,        =)
(Identifier, x)
(13,        +)
(Identifier, y)
(26,        ;)
( 0,        #)

*/