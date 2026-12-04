class Solution:
    def shipWithinDays(self, weights: List[int], days: int) -> int:
        low, high = max(weights), sum(weights)
        res = high

        def daysNeeded(capacity):
            ships, currCap = 1, capacity
            for w in weights:
                if currCap - w < 0:
                    ships += 1
                    if ships > days:
                        return False
                    currCap = capacity

                currCap -= w
            return True

        while low <= high:
            mid = (low + high) // 2
            if daysNeeded(mid):
                res = min(res, mid)
                high = mid - 1
            else:
                low = mid + 1
        return res

    


        