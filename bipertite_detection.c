#include <stdio.h>

#define MAX 100
int adj[MAX][MAX];
int color[MAX];
int queue[MAX];
int front = 0, rear = -1;
int n;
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


void detect_bipertite()
{
	int v=0;
	
	enqueue(v);
	color[v]=0;
	while(front<=rear)
	{
		if((v=dequeue())==-999)
		{
			return 0;
		}
		
		
		for(int u=0;u<n;u++)
		{
			if(adj[v][u]==1 && color[u]==-1)
			{
				color[u]=1-color[v];
				enqueue(u);
			}
		}
	}
	
	int flag=0;
	for(int i=0;i<n;i++)
	{
		if(color[i]!=0 || color[i]!=1)
		{
			printf("\n This is not bipertite graph...\n");
			flag=1;
			break;
		}
	}
	
	if(flag==0)
		printf("\nThis is a Bipertite graph///\n");
		
}


int main()
{
    int u,v,i,j,d,e=0,s,count=0;
	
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
	
      
      
      i=0;
      while(i<n)
      {
      	color[i]=-1;
      	queue[i]=-999;
      	i++;
      }
      
      detect_bipertite();      
}
