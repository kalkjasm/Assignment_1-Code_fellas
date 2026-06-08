/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author jasmi
 */
public class WarGame {
    private Deck deck;
    private WarPlayer p1;
    private WarPlayer p2;

    public WarGame(){
        deck=new Deck();    
    }
    public void addPlayers(WarPlayer a, WarPlayer b){
        p1=a;
        p2=b;
    }
    public void dealCards(){
        for(int i=0; i<deck.getCards().size(); i++){
            if(i%2 == 0){
                p1.storeCard(deck.getCards().get(i));
            }
            else{
                p2.storeCard(deck.getCards().get(i));
            }
        }
       
    }
    
}
