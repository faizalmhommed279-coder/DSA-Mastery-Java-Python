class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        seen = {}

        for i in range(len(nums)):
            current = nums[i]
            missing = target - current

            if missing in seen:
                return [seen[missing], i]

            seen[current] = i