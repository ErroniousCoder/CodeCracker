#include<stdio.h>
#define size 10

void swap(int *a,int *b)
{
    int temp=*a;
    *a=*b;
    *b=temp;

}

int partition(int arr[size],int low,int high)
{
    int pivot,i,j;
    int middle_indx=low+(high-low)/2;
    swap(&arr[middle_indx],&arr[low]);

    pivot=arr[low];
    i=low;
    j=high;

    while(i<j)
    {
            do
            {
                i++;
            }while(arr[i]<=pivot);

            do
            {
                j--;
            }while(arr[j]>pivot);

            if(i<j)
            {
                swap(&arr[i],&arr[j]);
            }

    }
    swap(&arr[low],&arr[j]);
    return j;
}

void Quick_sort(int arr[size],int low,int high)
{
    int j;
    if(low<high)
       {
            j=partition(arr,low,high);
            Quick_sort(arr,low,j);
            Quick_sort(arr,j+1,high);
       }
}

int main()
{
    int i;
    int a[]={4,1,9,5,3,7,2,8,0,16};
    printf("......The Original Array........\n");
    for(i=0;i<size;i++)
    {
        printf(" %d\n",a[i]);

    }
    Quick_sort(a,0,size);
    printf("\n....The Sorted Array........\n");
     for(i=0;i<size;i++)
    {
        printf(" %d\n",a[i]);

    }
}
