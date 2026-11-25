from typing import NamedTuple


class CubeGameBag(NamedTuple):
    blue: int
    red: int
    green: int

    def game_is_possible(self, game: CubeGame) -> bool:
        return True

class CubeGameRound(NamedTuple):
    blue: int
    red: int
    green: int

class CubeGame:
    @staticmethod
    def with_rounds(*rounds: CubeGameRound):
        return CubeGame()