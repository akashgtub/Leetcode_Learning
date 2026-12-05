class Solution:
    def resultingString(self, s: str) -> str:
        stack=[]
        for i in range(len(s)):
            f=True
            while stack and (abs(ord(s[i])-ord(stack[-1]))==1 or ((s[i]=='a'and stack[-1]=='z') or s[i]=='z' and stack[-1]=='a')):
                stack.pop()
                f=False
                break
            if f:
                stack.append(s[i])
        return "".join(stack)