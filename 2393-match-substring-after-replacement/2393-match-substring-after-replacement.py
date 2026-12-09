class Solution:
    def matchReplacement(self, s: str, sub: str, mappings: list[list[str]]) -> bool:
        graph={}
        for x,y in mappings:
            if x not in graph:
                graph[x]=set()
            graph[x].add(y)
        for i in range(0,len(s)-len(sub)+1):
            flag=True
            for j in range(0,len(sub)):
                if s[i+j]==sub[j]:
                    continue
                if s[i+j] not in graph.get(sub[j],set()):
                    flag=False
                    break
            if flag==True:
                return True
        return False