#include<stdio.h>
#include<string.h>
#include<ctype.h>
#include<stdlib.h>
 
char input[10];
int i,error;

void E();
void Edash();
void T();
void Tdash();
void F();

void fail()
{
    printf("Error\n");
    exit(0);
}

int main()
{
    i=0;
    error=0;
    printf("Enter an arithmetic expression:  "); // Eg: a+a*a$
    scanf("%s",input);
    E();
    if(input[i]=='$' && error==0)
        printf("\nAccepted..!!!\n");
    else
        printf("\nRejected..!!!\n");
}

//E -> TE'
void E()
{
    T();
    Edash();
}

//E' -> +TE' | epsilon
void Edash()
{
    if(input[i]=='+')
    {
        i++;
        T();
        Edash();
    }
}

//T -> FT'
void T()
{
     F();
     Tdash();
}

//T' -> *FT' | epsilon
void Tdash()
{
    if(input[i]=='*')
    {
        i++;
        F();
        Tdash();
    }
}

//F -> id|num|(E)
void F()
{
    if(isalnum(input[i]))
        i++;
    else if(input[i]=='(')
    {
        i++;
        E();
        if(input[i]==')')
            i++;
        else
            fail();
    }
    else
        fail();
}
