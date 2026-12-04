class Solution:
    def nextGreaterElement(self, nums1: List[int], nums2: List[int]) -> List[int]:
        res = []
        stack = []
        found = {}
        for n in nums2:
            if stack and stack[-1] > n:
                stack.append(n)
            while stack and stack[-1] < n:
                found[stack.pop()] = n
            stack.append(n)
        print(found)

        for n in nums1:
            if n in found:
                res.append(found[n])
            else:
                res.append(-1)
        return res


           

                


        