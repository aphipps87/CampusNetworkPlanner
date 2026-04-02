// Alexander Phipps
// COP3203 - Section 0002
// 4/20/2025

import java.io.*;
import java.util.*;

public class CampusNetworkPlanner {
    
    private int connectionCount;
    private String filename;

    public CampusNetworkPlanner(int connectionCount, String filename)
    {
        this.connectionCount = connectionCount;
        this.filename = filename;
    }

    // edge represents potential connection between two campuses
    private class Edge implements Comparable<Edge>
    {
        String campusA;
        String campusB;
        int cost;

        Edge(String a, String b, int cost) 
        {
            this.campusA = a;
            this.campusB = b;
            this.cost = cost;
        }

        @Override
        public int compareTo(Edge other) 
        {
            return Integer.compare(this.cost, other.cost);
        }
    }

    // disjoint set structures
    private Map<String, String> parent = new HashMap<>();
    private Map<String, Integer> rank = new HashMap<>();

    private String find(String campus) 
    {
        if (!parent.get(campus).equals(campus)) 
        {
            parent.put(campus, find(parent.get(campus)));
        }

        return parent.get(campus);
    }

    private void union(String a, String b) 
    {
        String rootA = find(a);
        String rootB = find(b);
        if (rootA.equals(rootB)) return;

        int rankA = rank.get(rootA);
        int rankB = rank.get(rootB);

        if (rankA < rankB) 
        {
            parent.put(rootA, rootB);
        } 
        
        else if (rankA > rankB) 
        {
            parent.put(rootB, rootA);
        } 
        
        else 
        {
            parent.put(rootB, rootA);
            rank.put(rootA, rankA + 1);
        }
    }

     // builds minimum spanning tree connecting all campuses using kruskal's
    public String buildNetwork() throws FileNotFoundException 
    {
        List<Edge> edges = new ArrayList<>();
        Set<String> campuses = new HashSet<>();

        // read all connections from the input file
        Scanner sc = new Scanner(new File(filename));
        for (int i = 0; i < connectionCount && sc.hasNext(); i++) 
        {
            String a = sc.next();
            String b = sc.next();
            int cost = sc.nextInt();
            edges.add(new Edge(a, b, cost));
            campuses.add(a);
            campuses.add(b);
        }
        sc.close();

        // initialize disjoint-set for each campus
        for (String campus : campuses) 
        {
            parent.put(campus, campus);
            rank.put(campus, 0);
        }

        // sort edges by cost in ascending order
        Collections.sort(edges);

        List<Edge> selected = new ArrayList<>();
        int totalCost = 0;

        // kruskal's algorithm - cheapest edges with no cycles
        for (Edge e : edges) 
        {
            if (!find(e.campusA).equals(find(e.campusB))) 
            {
                union(e.campusA, e.campusB);
                // Ensure lexicographic order for output
                String a = (e.campusA.compareTo(e.campusB) <= 0) ? e.campusA : e.campusB;
                String b = (e.campusA.compareTo(e.campusB) <= 0) ? e.campusB : e.campusA;
                selected.add(new Edge(a, b, e.cost));
                totalCost += e.cost;
            }
        }

        // sort selected connections by campus names
        selected.sort(Comparator.comparing((Edge e) -> e.campusA)
                                .thenComparing(e -> e.campusB));

        // build output string
        StringBuilder sb = new StringBuilder();
        sb.append("Selected Connections:\n");
        
        for (Edge e : selected) 
        {
            sb.append(String.format("%s---%s $%d\n", e.campusA, e.campusB, e.cost));
        }

        sb.append(String.format("\nTotal Cost: $%d", totalCost));

        return sb.toString();
    }
}
