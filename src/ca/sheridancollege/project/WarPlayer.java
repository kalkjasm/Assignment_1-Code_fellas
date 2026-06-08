/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;
import java.util.ArrayList;
/**
 *
 * @author jasmi
 */
public class WarPlayer extends Player{
    private ArrayList<Card> hand;
    private int score;
    
    public WarPlayer(String name){
        super(name);
        hand=new ArrayList<>();
        score=0;
    }
    public void storeCard(Card card){
        hand.add(card);
    }
    @Override
    public Card play(){
        return hand.remove(0);
    }
    public void awardPoint(){
        score++;
    }
    public int getScore(){
        return score;
    }
}