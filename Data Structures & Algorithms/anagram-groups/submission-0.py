class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        letter_maps = {}
        
        for word in strs:
            temp_map = {}
            for letter in word:
                if letter not in temp_map:
                    temp_map[letter] = 1
                else:
                    temp_map[letter] += 1
            add_to_dict = frozenset(temp_map.items())


            if add_to_dict not in letter_maps:
                letter_maps[add_to_dict] = [word]
            else:
                letter_maps[add_to_dict].append(word)
        
        return list(letter_maps.values())