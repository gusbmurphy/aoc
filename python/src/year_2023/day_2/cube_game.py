from typing import NamedTuple


class CubeGameBag(NamedTuple):
    blue: int
    red: int
    green: int

    def game_is_possible(self, game: CubeGame) -> bool:
        for r in game.rounds:
            if r.blue > self.blue or r.red > self.red or r.green > self.green:
                return False

        return True


class CubeGameRound(NamedTuple):
    blue: int
    red: int
    green: int


class CubeGame(NamedTuple):
    rounds: list[CubeGameRound]
