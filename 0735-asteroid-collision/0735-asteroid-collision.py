class Solution:
    def asteroidCollision(self, a: list[int]) -> list[int]:
        stack=[]
        for i in range(0,len(a)):
            f=True
            while stack and (stack[-1]>0 and a[i]<0) and f:
                if stack[-1]>=-1*a[i]:
                    if(stack[-1]==-1*a[i]):
                        stack.pop()
                    f=False
                else:
                    stack.pop()
            if f:
                stack.append(a[i])
        return stack
                    
            