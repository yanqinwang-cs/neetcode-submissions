class Solution:

    def __init__(self, w: List[int]):
        self.w = w

    def pickIndex(self) -> int:
        prefix = [self.w[0] / sum(self.w)]
        for i in range(1, len(self.w)):
            prefix.append(prefix[i - 1] + self.w[i] / sum(self.w))
        pick = random.randint(0, 100) * 0.01
        print(pick)
        print(prefix)
        left, right = 0, len(self.w) - 1
        while left < right:
            mid = (left + right) // 2
            if prefix[mid] <= pick:
                left = mid + 1
            else:
                right = mid - 1
        return left 
        


# Your Solution object will be instantiated and called as such:
# obj = Solution(w)
# param_1 = obj.pickIndex()