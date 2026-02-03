package com.example.rockpaperscissors;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import android.view.View;


import com.example.rockpaperscissors.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private int playerScore = 0, compScore = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        binding.rockButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                playGame(Weapon.ROCK);
            }
        });
        binding.paperButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                playGame(Weapon.PAPER);
            }
        });
        binding.scissorsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                playGame(Weapon.SCISSORS);
            }
        });
        

    }
            private void playGame(Weapon playerWeapon){
                Weapon[] weapons = Weapon.values();
                Weapon compWeapon = weapons[(int) (Math.random() * weapons.length)];
                String result = "";

                if (playerWeapon == compWeapon){
                    result = "DRAW! Both chose " + playerWeapon;
                } else if ((playerWeapon == Weapon.ROCK && compWeapon == Weapon.SCISSORS) || (playerWeapon == Weapon.SCISSORS && compWeapon == Weapon.PAPER) || (playerWeapon == Weapon.PAPER && compWeapon == Weapon.ROCK)){
                    result = "Player Wins! " + playerWeapon + " beats " + compWeapon;
                    playerScore ++;
                }
                else{
                    result = " Computer Wins! " + compWeapon + " beats " + playerWeapon;
                    compScore ++;
                }
                binding.playerChoice.setText("Player Choice: " + playerWeapon.toString());
                binding.compChoice.setText("Computer Choice: " + compWeapon.toString());
                binding.gameResult.setText(result);
                binding.bothScore.setText("Player Score: " + playerScore + ", Computer Score: " + compScore);
            }

}