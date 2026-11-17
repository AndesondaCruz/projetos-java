#include<stdio.h>
#include<locale.h>
#include<stdlib.h>
int main (int argc, char *argv[]){
    
    int vet[10] = {1,2,3,4,5,6,7,8,9,10};
    int i = 10;

    for(i=9; i>=0; i--){
        printf("%d", vet[i]);
    }
     printf("\n");
    system("pause");
    return 0;

}

