class Solution:
    def pacificAtlantic(self, heights: List[List[int]]) -> List[List[int]]:
        ROWS = len(heights)
        COLS = len(heights[0])
        DIRS = [(1,0),(-1,0),(0,1),(0,-1)]
        atl = [[False] * COLS for _ in range(ROWS)]
        pac = [[False] * COLS for _ in range(ROWS)]
        
        def bfs(src, ocean):
            q = deque(src)
            while q:
                r,c = q.popleft()
                ocean[r][c] = True
                for x,y in DIRS:
                    rr,cc = r+x,c+y
                    if 0 <= rr < ROWS and 0 <= cc < COLS and not ocean[rr][cc] and heights[r][c] <= heights[rr][cc]:
                        q.append((rr,cc))
                        
        pacific = []
        atlantic = []
        for c in range(COLS):
            pacific.append((0,c))
            atlantic.append((ROWS-1,c))
        
        for r in range(ROWS):
            pacific.append((r,0))
            atlantic.append((r,COLS-1))

        bfs(atlantic, atl)
        bfs(pacific, pac)

        res = []
        for r in range(ROWS):
            for c in range(COLS):
                if pac[r][c] == True and atl[r][c] == True:
                    res.append([r,c])

        return res