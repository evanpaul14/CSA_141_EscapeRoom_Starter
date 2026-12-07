/*
* Problem 1: Escape Room
* Authors: Evan & Raghuveer
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;
    int turns = 0;
    int moveScore = 5;
    int jumpScore = 10;
    int invalidPenalty = 5;

    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play)
    {
      px = 0;
      py = 0;

      // get user command
      System.out.print("Enter command: ");
      String input = UserInput.getLine().trim().toLowerCase();
      turns++;

      if (input.equals("help") || input.equals("?"))
      {
        System.out.println("\nValid Commands:");
        System.out.println("Move: right (r), left (l), up (u), down (d)");
        System.out.println("Jump: jump (jr), jumpleft (jl), jumpup (ju), jumpdown (jd)");
        System.out.println("Other: pickup (p), replay, quit (q), help (?)\n");
      }
      else if (input.equals("right") || input.equals("r"))
      {
        px = m;
      }
      else if (input.equals("left") || input.equals("l"))
      {
        px = -m;
      }
      else if (input.equals("up") || input.equals("u"))
      {
        py = -m;
      }
      else if (input.equals("down") || input.equals("d"))
      {
        py = m;
      }
      else if (input.equals("jump") || input.equals("jr"))
      {
        px = 2 * m;
      }
      else if (input.equals("jumpleft") || input.equals("jl"))
      {
        px = -2 * m;
      }
      else if (input.equals("jumpup") || input.equals("ju"))
      {
        py = -2 * m;
      }
      else if (input.equals("jumpdown") || input.equals("jd"))
      {
        py = 2 * m;
      }
      else if (input.equals("pickup") || input.equals("p"))
      {
        score += game.pickupPrize();
      }
      else if (input.equals("replay"))
      {
        System.out.println("Replay triggered! Score before reset: " + score + " | Steps: " + game.getSteps());
        score += game.replay();
        System.out.println("Board reset! Score after replay check: " + score);
      }
      else if (input.equals("quit") || input.equals("q"))
      {
        play = false;
      }
      else
      {
        System.out.println("Invalid command! -" + invalidPenalty + " points. Type 'help' for commands.");
        score -= invalidPenalty;
      }

      // check traps move player and update score
      if (play && (px != 0 || py != 0))
      {
        if (game.isTrap(px, py))
        {
          score += game.springTrap(px, py);
        }

        int moveResult = game.movePlayer(px, py);
        score += moveResult;

        if (Math.abs(px) == 2 * m || Math.abs(py) == 2 * m)
        {
          score += jumpScore;
        }
        else
        {
          score += moveScore;
        }
      }

      if (play)
      {
        System.out.println("Score: " + score + " | Steps: " + game.getSteps() + " | Turn: " + turns);
      }
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}