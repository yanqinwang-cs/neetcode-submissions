class StockSpanner:

    def __init__(self):
        self.stack = []
        

    def next(self, price: int) -> int:
        out = []
        res = 1
        while self.stack and self.stack[-1] <= price:
            out.append(self.stack.pop())
            res+=1
        self.stack = self.stack + out
        self.stack.append(price)
        return res

            
        


# Your StockSpanner object will be instantiated and called as such:
# obj = StockSpanner()
# param_1 = obj.next(price)