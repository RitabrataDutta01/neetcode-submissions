class Solution:
    def characterReplacement(self, s: str, k: int) -> int:

        freq = {}
        left = 0
        lmax = 0
        fmax = 0

        for right in range(len(s)):
            freq[s[right]] = freq.get(s[right], 0) + 1
            currWind = right - left + 1
            fmax = max(fmax, freq[s[right]])

            if (currWind - fmax) > k:
                freq[s[left]] -= 1
                left += 1

            currWind = right - left + 1
            lmax = max(lmax, currWind)

        return lmax

