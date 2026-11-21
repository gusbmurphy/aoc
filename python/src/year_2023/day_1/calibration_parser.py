from typing import NamedTuple


def parse(calibration_string: str) -> int:
    found = _FirstAndLastFoundNumbers()
    found.find_digits_in(calibration_string)
    found.find_number_strings_in(calibration_string)
    return found.full_value()


class _FirstAndLastFoundNumbers:
    _first: _FoundValueAndIndex | None = None
    _last: _FoundValueAndIndex | None = None

    def find_digits_in(self, target: str):
        for i in range(len(target)):
            character = target[i]
            if character.isdigit():
                self._register_found(_FoundValueAndIndex(character, i))

    def find_number_strings_in(self, target: str):
        for i in range(len(target)):
            for number_string in _NUMBER_STRINGS:
                index_of_string = number_string.index_in(target, i)

                if index_of_string is not None:
                    self._register_found(
                        _FoundValueAndIndex(number_string.value, index_of_string)
                    )

    def full_value(self) -> int:
        if self._first is None or self._last is None:
            raise Exception(f'Could not find digits')

        return int(str(self._first.value) + str(self._last.value))

    def _register_found(self, found: _FoundValueAndIndex):
        if not self._first:
            self._first = found
        elif found.index < self._first.index:
            self._first = found

        if not self._last:
            self._last = found
        elif found.index > self._last.index:
            self._last = found


class _FoundValueAndIndex(NamedTuple):
    value: str | int
    index: int


class _NumberString(NamedTuple):
    string: str
    value: int

    def index_in(self, target: str, from_index: int) -> int | None:
        try:
            return target.index(self.string, from_index)
        except ValueError:
            return None


_NUMBER_STRINGS = (
    _NumberString("one", 1),
    _NumberString("two", 2),
    _NumberString("three", 3),
    _NumberString("four", 4),
    _NumberString("five", 5),
    _NumberString("six", 6),
    _NumberString("seven", 7),
    _NumberString("eight", 8),
    _NumberString("nine", 9),
)
