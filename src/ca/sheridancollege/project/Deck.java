/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *This class creates, stores and shuffles a set of 52 playing cards that 
 * will have their own rank, value and suit.
 * @author Jasmine Kaur Kalkat
 * Student I'd: 991847387
 */
public class Deck extends GroupOfCards{
    public Deck(){
        super(52);  //to create a set of 52 cards
        String[] suits={"Hearts","Diamonds","Clubs","Spades"};
        String[] ranks={"2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};

        for(String suit: suits){
            for(int i=0; i<ranks.length; i++){
                int value=i+2; //as values in numbers strat from 2 and end at 14.
                cards.add(new PlayingCard(suit, ranks[i], value));  //Assignning each card with a rank, value and suit
            }
        }
        shuffle();  //Shuffles the cards
    }
}
