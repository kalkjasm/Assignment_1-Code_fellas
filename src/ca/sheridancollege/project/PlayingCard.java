/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author Jasmine Kaur Kalkat
 * Student I's 991847387
 * This card is storing information about cards.
 */
public class PlayingCard extends Card{
    private String suit;
     private String rank;
    private int value;
    public PlayingCard(String suit, String rank, int value){    //Creating a new Card object
        this.suit=suit;
        this.rank=rank;
        this.value=value;
    }
    public int getValue(){
        return value;   //to return the numeric stringth of the card
    }
    @Override
    public String toString(){
        return rank+" of "+suit;    //To display which card is it.
    }
   
    
}
