from year_2023.day_2.cube_game import CubeGameBag, CubeGameRound, CubeGame


def test_a_game_never_revealing_too_many_cubes_is_possible():
    bag = CubeGameBag(blue=1, red=1, green=1)
    game = CubeGame(
        [CubeGameRound(blue=1, red=1, green=1)]
    )
    is_possible = bag.game_is_possible(game)
    assert is_possible


def test_a_game_that_does_reveal_too_many_cubes_is_not_possible():
    bag = CubeGameBag(blue=1, red=1, green=1)
    game = CubeGame(
        [CubeGameRound(blue=2, red=1, green=1)]
    )
    is_possible = bag.game_is_possible(game)
    assert not is_possible
