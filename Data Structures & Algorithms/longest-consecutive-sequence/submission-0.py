class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        
        # hashmap(?)
        # loop through array
            # compare first index to the next number if next number is higher, place it at the right,
            # if lower, at the left
        # place it in new hashmap
        # how do I stop when it is not in sequence tho haha, e.g. it shou;dn't place, 4, 5, 10. 
        # 10 should be removed.
        # my best bet is to compare the number is +1 to the index number, if not, we don't add it
        # loops until all numbers in the array are checked
        # print new array
        
        # notes before code block are brainstorming lol
    
        num_set = set(nums)
        longest = 0

        for num in num_set:
            if num - 1 not in num_set:

                current_num = num
                count = 1

                while current_num + 1 in num_set:
                    current_num += 1
                    count += 1

                longest = max(longest, count)

        return longest

