class Solution:
    def resultingString(self, s: str) -> str:
        stack=[]
        for i in range(len(s)):
            f=True
            while stack and (abs(ord(s[i])-ord(stack[-1]))==1 or abs(ord(s[i])-ord(stack[-1])) == 25):
                stack.pop()
                f=False
                break
            if f:
                stack.append(s[i])
        return "".join(stack)