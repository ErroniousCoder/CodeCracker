#include <stdio.h>

#define MAX 100
int adj[MAX][MAX];
int status[MAX];
int queue[MAX];
int front = 0, rear = -1;

void enqueue(int s)
{
    if(rear<MAX)
    {
      queue[++rear] = s;
      //status[s] = 2;
    }
    else
      printf("\n Q is full..\n");
}

int dequeue()
{
    if(rear==-1)
    {
      printf("\n Q is empty\n");
      return -999;
    }
      int s = queue[front++];
      
    //status[s] = 3;
    return s;
}

void bfs(int n,int start)
{
  int u,v;
  enqueue(start);
  status[start]=1;
  //printf("%d->",start);
  
  while(front<=rear)
  {
    if((v=dequeue())==-999)
      return 0;
    
    status[v]=2;
    printf("%d->",v);
    
    for(u=0;u<n;u++)
    {
      if(adj[v][u]==1 && status[u]==0)
      {
        enqueue(u);
        status[u]=1;
      }
    }
  }
}
  

int main()
{
    int n,u,v,i,j,d,e=0,s,count=0;
	
	printf("\nEnter the number of vertex : ");
	scanf("%d",&n);
	
	printf("\nIs it directed(1) or undirected(0) ? : ");
	scanf("%d",&d);
	
	for(i=0;i<n;i++)
	{
		for(j=0;j<n;j++)
		{
			adj[i][j]=0;
		}
	}
	
	while(1)
	{
		printf("\nEnter starting vertex and ending vertex for edge %d : ",e);
		scanf("%d %d",&u,&v);
		e++;
		if(u==-999 || v==-999)
		{
			break;
		}
		else
		{
			if(d==1)
			{
				adj[u][v]=1;
			}
			if(d==0)
			{
				adj[u][v]=1;
				adj[v][u]=1;
			}
		}
	}
	
	printf("\nThe corresponding adjacency matrix is :------\n");
	for(i=0;i<n;i++)
	{
		for(j=0;j<n;j++)
		{
			printf("%d  ",adj[i][j]);
		}
		printf("\n");
	}
	
      for(i=0;i<n;i++)
      {
        status[i]=0;
        queue[i]=-999;
      }
      printf("]nENter the starting vertex : ");
      scanf("%d",&s);
     i=0;
     while(i<n && status[i]!=2)
     {
     	bfs(n,i);
     	count++;
     	i++;
     }
     if(count==1)
     {
     	printf("The graph is completely connected...\n");
     }
     else
     {
     	printf("\n Number of connected components : %d\n",count);
     }
     return 0;
}

