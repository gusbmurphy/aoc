from typing import NamedTuple


class NumberString(NamedTuple):
    string: str
    value: int

    def index_in(self, target: str) -> int | None:
        try:
            return target.index(self.string)
        except ValueError:
            return None


_NUMBER_STRINGS = (
    NumberString("one", 1),
    NumberString("two", 2),
    NumberString("three", 3),
    NumberString("four", 4),
    NumberString("five", 5),
    NumberString("six", 6),
    NumberString("seven", 7),
    NumberString("eight", 8),
    NumberString("nine", 9),
)


class FoundValueAndIndex(NamedTuple):
    value: str | int
    index: int


class FirstAndLastFoundNumbers:
    _first: FoundValueAndIndex | None = None
    _last: FoundValueAndIndex | None = None


    def find_digits_in(self, target: str):
        for i in range(len(target)):
            character = target[i]
            if character.isdigit():
                self.register_found(FoundValueAndIndex(character, i))

    def register_found(self, found: FoundValueAndIndex):
        if not self._first:
            self._first = found
        elif found.index < self._first.index:
            self._first = found

        if not self._last:
            self._last = found
        elif found.index > self._last.index:
            self._last = found

    def full_value(self) -> int:
        if self._first is None or self._last is None:
            raise Exception(f'Could not find digits')

        return int(str(self._first.value) + str(self._last.value))


def parse(calibration_string: str) -> int:
    found = FirstAndLastFoundNumbers()
    found.find_digits_in(calibration_string)

    for number_string in _NUMBER_STRINGS:
        index_of_string = number_string.index_in(calibration_string)

        if index_of_string is not None:
            found.register_found(
                FoundValueAndIndex(number_string.value, index_of_string)
            )

    return found.full_value()
