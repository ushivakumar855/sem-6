#include "symtab.h"
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

Symbol *hash_table[HASH_SIZE];

unsigned int hash(const char *str) {
    unsigned int hash = 5381;
    int c;
    while ((c = *str++))
        hash = ((hash << 5) + hash) + c; 
    return hash % HASH_SIZE;
}

void init_symtab() {
    for (int i = 0; i < HASH_SIZE; i++) {
        hash_table[i] = NULL;
    }
}

void insert_symbol(const char *name, const char *kind, const char *type, const char *storage_class,
                   int size, const char *scope_ref, int line, int col, const char *initializer) {
    if (lookup_symbol(name, scope_ref) != NULL) {
        printf("Warning: Symbol '%s' already declared in scope '%s'\n", name, scope_ref);
        return;
    }

    Symbol *new_sym = (Symbol*)malloc(sizeof(Symbol));
    strcpy(new_sym->name, name);
    strcpy(new_sym->kind, kind);
    strcpy(new_sym->type, type);
    strcpy(new_sym->storage_class, storage_class);
    new_sym->size = size;
    strcpy(new_sym->scope, scope_ref);
    new_sym->line = line;
    new_sym->col = col;
    if (initializer && strlen(initializer) > 0) {
        strncpy(new_sym->initializer, initializer, 99);
        new_sym->initializer[99] = '\0';
    } else {
        strcpy(new_sym->initializer, "null");
    }

    unsigned int idx = hash(name);
    new_sym->next = hash_table[idx];
    hash_table[idx] = new_sym;
}

Symbol* lookup_symbol(const char *name, const char *scope_ref) {
    unsigned int idx = hash(name);
    Symbol *sym = hash_table[idx];
    while (sym != NULL) {
        if (strcmp(sym->name, name) == 0 && strcmp(sym->scope, scope_ref) == 0) {
            return sym;
        }
        sym = sym->next;
    }
    return NULL;
}

void display_symtab() {
    FILE *fout = fopen("symbol_table.txt", "w");
    
    const char* sep = "+----------------------+----------------+----------------------+---------------+------+-----------------+-------------+-------------+\n";
    const char* cols = "| Name                 | Kind           | Type                 | Storage Class | Size | Scope           | Location    | Initializer |\n";
    
    printf("\n%s%s%s", sep, cols, sep);
    if(fout) fprintf(fout, "%s%s%s", sep, cols, sep);

    for (int i = 0; i < HASH_SIZE; i++) {
        Symbol *sym = hash_table[i];
        while (sym != NULL) {
            char location[30];
            sprintf(location, "L:%d C:%d", sym->line, sym->col);
            
            char buffer[500];
            sprintf(buffer, "| %-20s | %-14s | %-20s | %-13s | %-4d | %-15s | %-11s | %-11s |\n",
                    sym->name, sym->kind, sym->type, sym->storage_class, sym->size, sym->scope, location, sym->initializer);
            
            printf("%s", buffer);
            if(fout) fprintf(fout, "%s", buffer);
            
            sym = sym->next;
        }
    }
    
    char footer[500] = "+----------------------+----------------+----------------------+---------------+------+-----------------+-------------+-------------+\n";
    printf("%s", footer);
    if(fout) {
        fprintf(fout, "%s", footer);
        fclose(fout);
    }
}
