class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        freqcount = {}

        for letter in s:
            freqcount[letter] = freqcount.get(letter,0)+1
        for letter in t:
            freqcount[letter] = freqcount.get(letter,0)-1
        for item in freqcount.values():
            if item!=0:
                return False
        return True
