# LibraryNet

LibraryNet is a Java console project for a DSA-based intelligent digital library and knowledge retrieval system.

## Implemented DSA Modules

- `librarynet.trees`: BST operations, traversals, complexity, AVL rotations, AVL insertion/deletion, BST vs AVL comparison, B-Tree, B+ Tree, segment tree, lazy propagation, Fenwick tree, tree comparison
- `librarynet.graph`: graph representations, BFS, DFS, connected components, union-find, Kruskal MST, Prim MST, Dijkstra, Bellman-Ford, Floyd-Warshall, topological sort, strongly connected components
- `librarynet.sorting`: divide and conquer, merge sort, quick sort, heap sort, counting sort, radix sort, sorting performance summary
- `librarynet.greedy`: greedy strategy, activity selection, fractional knapsack, Huffman coding, greedy coin change
- `librarynet.dp`: DP concepts, memoization, tabulation, 0/1 knapsack, LCS, LIS, matrix chain multiplication, edit distance, DP coin change, greedy vs DP decision making
- `librarynet.model` and `librarynet.data`: LibraryNet books, members, and demo academic-library dataset

## Database Configuration

This application connects to a PostgreSQL database. By default, it expects:
- **Database Name**: `librarynet`
- **Host**: `localhost:5432`
- **User**: `postgres`
- **Password**: `root`

### Environment Variables

You can customize the database connection by setting the following environment variables:
- `DB_URL` (default: `jdbc:postgresql://localhost:5432/librarynet`)
- `DB_USER` (default: `postgres`)
- `DB_PASSWORD` (default: `root`)

## Run In Eclipse

1. Open Eclipse.
2. Choose `File > Import > Existing Projects into Workspace`.
3. Select `C:\Users\kamal\eclipse-workspace` (or the folder where you cloned this repository).
4. Choose `LibraryNet`.
5. Ensure PostgreSQL is running and the database `librarynet` exists.
6. Run `librarynet.LibraryNetApp`.
