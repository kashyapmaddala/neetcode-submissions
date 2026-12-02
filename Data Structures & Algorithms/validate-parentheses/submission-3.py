class Solution:
    def isValid(self, s: str) -> bool:
        temp_stack = []

        pairs = {
            "}":"{",
            ")":"(",
            "]":"["
        }

        if len(s) % 2 == 1:
            return False

        for character in s:
            if character in "{[(":
                temp_stack.append(character)
            elif character in "}])":
                if len(temp_stack) == 0:
                    return False
                elif temp_stack[-1] == pairs[character]:
                    temp_stack.pop()
                else:
                    temp_stack.append(character)

        return len(temp_stack) == 0

