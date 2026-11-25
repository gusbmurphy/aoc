import pytest

from year_2023.day_2 import CubeGameBag, CubeGame, CubeGameRound


def test_a_game_never_revealing_too_many_cubes_is_possible():
    bag = CubeGameBag(blue=1, red=1, green=1)
    game = CubeGame.with_rounds(
        CubeGameRound(blue=1, red=1, green=1)
    )
    is_possible = bag.game_is_possible(game)
    assert is_possible
