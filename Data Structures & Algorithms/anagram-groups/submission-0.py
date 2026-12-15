class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        sMap = defaultdict(list)

        for item in strs:
            lettersorted = "".join(sorted(item))
            sMap[lettersorted].append(item)
        return list(sMap.values())