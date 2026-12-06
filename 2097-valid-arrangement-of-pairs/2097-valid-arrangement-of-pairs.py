from collections import defaultdict
class Solution:
    def validArrangement(self, pairs: list[list[int]]) -> list[list[int]]:
        graph=defaultdict(list)
        indeg=defaultdict(int)
        outdeg=defaultdict(int)
        for a,b in pairs:
            graph[a].append(b)
            indeg[b]+=1
            outdeg[a]+=1
        start=pairs[0][0]
        for node in graph:
            if outdeg[node]>indeg[node]:
                start=node
                break
        stack=[start]
        ans=[]
        while stack:
            node=stack[-1]
            if graph[node]:
                next_node=graph[node].pop()
                stack.append(next_node)
            else:
                ans.append(stack.pop())
        ans.reverse()
        result=[]
        for i in range(len(ans)-1):
            result.append([ans[i],ans[i+1]])
        return result

        