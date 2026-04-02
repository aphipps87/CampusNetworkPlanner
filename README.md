## PROJECT REQUIREMENTS:

Your job is to connect all public university campuses in a given state with the lowest possible cost,
while ensuring no campus is connected by more than one path (i.e., no cycles are allowed).

Each state will have its own input file (e.g., Florida.txt, Texas.txt, California.txt, etc.)
containing potential direct cable connections between universities. Each connection includes the
names of the two campuses and the cost of installation.

To build a complete network for a state:
- Select the cheapest possible connections
- Avoid creating cycles or redundant connections
- Ensure that all campuses are reachable in the final network

Each input file will contain multiple lines, each in the following format:

- CampusA CampusB Cost

**Example:**
- UF UCF 120
- UCF FSU 300
- FSU FIU 200

Each line represents a possible cable connection between two universities and the
associated cost.
- Names may include abbreviations or full university names.
- No duplicate connections will appear.
