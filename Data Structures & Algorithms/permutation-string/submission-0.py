from collections import Counter


class Solution:
    def checkInclusion(self, s1: str, s2: str) -> bool:

        if len(s1) > len(s2):
            return False

        s1Count = Counter(s1)
        winSize = len(s1)
        winCount = Counter(s2[:winSize])

        if s1Count == winCount:
            return True

        for i in range(winSize, len(s2)):
            winCount[s2[i]] += 1

            winCount[s2[i - winSize]] -= 1

            if winCount[s2[i - winSize]] == 0:
                del winCount[s2[i - winSize]]

            if s1Count == winCount:
                return True

        return False

