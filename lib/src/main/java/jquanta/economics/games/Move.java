package jquanta.economics.games;

/// The two choices in the prisoner's dilemma.
public enum Move {

    /// Work together.
    COOPERATE,
    /// Think only of yourself.
    DEFECT;

    /// The points that you get with this move. Together is good for both (3 points each), but you get even more if you defect while
    /// the other one cooperates (5 and 0). If both defect, both get only 1.
    public int pointsAgainst(Move other) {
        if (this == COOPERATE) {
            return other == COOPERATE ? 3 : 0;
        }
        return other == COOPERATE ? 5 : 1;
    }

    /// The other choice.
    public Move opposite() {
        return this == COOPERATE ? DEFECT : COOPERATE;
    }
}
