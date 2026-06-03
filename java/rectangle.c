#include<stdio.h>
#include<stdlib.h>

typedef struct Node
{
    int width;
    int height;
}Node;

/*shiva */

int main()
{
    printf("Hola shiva!\n");
    Node *rectangle = malloc(sizeof(Node));
    (*rectangle).width = 10;
    printf("%d",rectangle->width);
    int a = 10;
    printf("size : %d",sizeof(a));
    return 0;
}