class Solution:
    def findOrder(self, numCourses: int, prerequisites: List[List[int]]) -> List[int]:
        # topological sort
        indeg = [0] * numCourses
        outgoing = [[] for i in range(numCourses)]

        for a, b in prerequisites:
            indeg[a] += 1
            outgoing[b].append(a)            

        q = deque()
        for i in range(numCourses):
            if indeg[i] == 0:
                q.append(i)
        
        completed = 0
        li = []
        while q:
            curr = q.popleft()
            completed += 1
            li.append(curr)
            for neigh in outgoing[curr]:
                indeg[neigh] -= 1
                if indeg[neigh] == 0:
                    q.append(neigh)


        return li if completed == numCourses else []