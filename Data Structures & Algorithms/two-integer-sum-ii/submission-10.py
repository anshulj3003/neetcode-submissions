class Solution:
    def twoSum(self, numbers: List[int], target: int) -> List[int]:
        numidx = {}

        for i,num in enumerate(numbers):
            complement = target - num

            if complement in numidx:
                return [numidx[complement]+1,i+1]
            numidx[num]=i