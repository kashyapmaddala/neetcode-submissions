class Solution:
    def canFinish(self, numCourses: int, prerequisites: List[List[int]]) -> bool:
        # topological sort
        indeg = [0] * numCourses
        outgoing = [[] for i in range(numCourses)]

        for a, b in prerequisites:
            indeg[b] += 1
            outgoing[a].append(b)            

        q = deque()
        for i in range(numCourses):
            if indeg[i] == 0:
                q.append(i)
        
        completed = 0
        while q:
            curr = q.popleft()
            completed += 1
            for neigh in outgoing[curr]:
                indeg[neigh] -= 1
                if indeg[neigh] == 0:
                    q.append(neigh)


        return completed == numCourses