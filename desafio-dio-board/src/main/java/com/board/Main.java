package com.board;

import com.board.ui.MainMenu;

public class Main {
    public static void main(String[] args) {
        try{
            new MainMenu().execute();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }


    }
}
