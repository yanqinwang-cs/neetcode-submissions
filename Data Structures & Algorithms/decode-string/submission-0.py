class Solution:
    def decodeString(self, s: str) -> str:
        num_stack = []
        alpha_stack = []
        i = 0
        curr = ""

        for c in s:
            if c.isdigit():
                i = i * 10 + int(c)
            elif c == "[":
                alpha_stack.append(curr)
                num_stack.append(i)
                curr = ""
                i = 0
            elif c == "]":
                tmp = curr
                curr = alpha_stack.pop()
                count = num_stack.pop()
                curr += tmp * count
            else:
                curr += c
        return curr