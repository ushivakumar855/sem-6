#include<stdio.h>
#include<malloc.h>

typedef struct node 
{
    int data;
    struct node *next;
}Node;

Node createNode(int data)
{
    Node newNode = (*Node)malloc(sizeof(Node));
    newNode->data = data;
    return newNode;
};


int main(){
    createNode(10);
    return 0;
}