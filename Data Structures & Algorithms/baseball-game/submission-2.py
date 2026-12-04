class Solution:
    def calPoints(self, operations: List[str]) -> int:
        stack, res = [], 0
        for c in operations:
            if c == "C":
                res -= stack.pop()
                
            elif c == "D":
                res += stack[-1] * 2
                stack.append(stack[-1] * 2)
                
            elif c == "+":
                res += stack[-1] + stack[-2]
                stack.append(stack[-1] + stack[-2])
                
            else:
                res += int(c)
                stack.append(int(c))
                
        return res
        