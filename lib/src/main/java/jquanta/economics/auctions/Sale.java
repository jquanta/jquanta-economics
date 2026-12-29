package jquanta.economics.auctions;

import jquanta.economics.money.Money;

/// How an auction ended.
///
/// @param winner who gets it
/// @param price  what the winner pays
public record Sale(String winner, Money price) {
}
