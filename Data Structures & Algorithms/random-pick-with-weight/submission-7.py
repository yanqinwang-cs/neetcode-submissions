class Solution:

    def __init__(self, w: List[int]):
        prefix = [w[0]]
        for i in range(1, len(w)):
            prefix.append(prefix[- 1] + w[i])
        self.prefix = prefix

    def pickIndex(self) -> int:
        
        pick = random.randint(0, self.prefix[-1])
        print(pick)
        print(self.prefix)
        left, right = 0, len(self.prefix) - 1
        while left < right:
            mid = (left + right) // 2
            if self.prefix[mid] <= pick:
                left = mid + 1
            else:
                right = mid - 1
        return left 
        


# Your Solution object will be instantiated and called as such:
# obj = Solution(w)
# param_1 = obj.pickIndex()