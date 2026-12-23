#include <stdio.h>

#define MAX 100

int status[MAX];
int queue[MAX];
int front = 0, rear = 0;

void enqueue(int s)
{
    queue[rear++] = s;
    status[s] = 2;
}

int dequeue()
{
    int s = queue[front++];
    status[s] = 3;
    return s;
}

void bfs(int adj[MAX][MAX], int vertices, int startNode)
{
    // Initialize all vertices to Ready state
    for (int i = 0; i < vertices; i++)
    {
        status[i] = 1;
    }

    // Enqueue the starting node
    enqueue(startNode);

    printf("\nBFS Traversal : ");

    while (front < rear)
    {
        // Dequeue and process a vertex
        int current = dequeue();
        printf("%d ", current);

        // Explore all adjacent vertices
        for (int i = 0; i < vertices; i++)
        {
            if (adj[current][i] == 1 && status[i] == 1)
            {
                enqueue(i);
            }
        }
    }
}

int main()
{
    int n,u,v,i,j,d,e=0,s;
	
	printf("\nEnter the number of vertex : ");
	scanf("%d",&n);
	int adj[MAX][MAX];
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
	
     bfs(adj, n,  0);
     return 0;
}

