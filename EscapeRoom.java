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

    //grid size and size of move
    int m = 60; 
    int px = 0;
    int py = 0; 
    
    // score and point values
    int score = 0;
    int turns = 0;
    int moveScore = 5;
    int jumpScore = 10;
    int invalidPenalty = 5;

    boolean play = true;
    while (play)
    {
      px = 0;
      py = 0;

      // get command and count turn
      System.out.print("\nEnter command: ");
      String input = UserInput.getLine().trim().toLowerCase();
      turns++;

      // help
      if (input.equals("help") || input.equals("?"))
      {
        System.out.println("\nValid Commands:");
        System.out.println("Move: right (r), left (l), up (u), down (d)");
        System.out.println("Jump: jump (jr), jumpleft (jl), jumpup (ju), jumpdown (jd)");
        System.out.println("Other: pickup (p), replay, quit (q), help (?)\n");
      }
      // 1 space moves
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
      // 2 space jumps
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
      // pick up prize
      else if (input.equals("pickup") || input.equals("p"))
      {
        score += game.pickupPrize();
      }
      // replay
      else if (input.equals("replay"))
      {
        System.out.println("Replay triggered! Score before reset: " + score + " | Steps: " + game.getSteps());
        score += game.replay();
        System.out.println("Board reset! Score after replay check: " + score);
      }
      // quit
      else if (input.equals("quit") || input.equals("q"))
      {
        play = false;
      }
      // bad command penalty
      else
      {
        System.out.println("Unrecognized command ('" + input + "'). -" + invalidPenalty + " points.");
        score -= invalidPenalty;
      }

      // check traps and move player
      if (play && (px != 0 || py != 0))
      {
        if (game.isTrap(px, py))
        {
          score += game.springTrap(px, py);
        }

        // returns 0 if moved or penalty if hit wall or off grid
        int movePenalty = game.movePlayer(px, py);
        score += movePenalty;

        // add move points if no penalty
        if (movePenalty == 0 && (Math.abs(px) == 2 * m || Math.abs(py) == 2 * m))
        {
          score += jumpScore;
        }
        else if (movePenalty == 0)
        {
          score += moveScore;
        }
      }

      if (play)
      {
        System.out.println("Score: " + score + " | Steps: " + game.getSteps() + " | Turn: " + turns);
      }
    }

    // end game and check final score
    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}