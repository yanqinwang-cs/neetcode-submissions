class Solution:
    def searchRange(self, nums: List[int], target: int) -> List[int]:
        if len(nums) == 0:
            return [-1, -1]
        low, high = 0, len(nums) - 1
        while (nums[low] != target or nums[high] != target) and low < high:
            medium = (low + high) // 2
            if nums[medium] > target:
                high = medium - 1
            elif nums[medium] < target:
                low = medium + 1
            else:
                while nums[high] > target:
                    high-=1
                while nums[low] < target:
                    low+=1
        if nums[low] == target:
            return [low, high]
        else:
            return [-1, -1]


