package com.example.mytama;

public class P2HappyUpdater extends HappyUpdater {
  public static void update(){
    if (Tama.happy == 0) {
       Tama.timeSinceBored++;
      if (Tama.timeSinceBored == 900) {
         P2Tama.careMisses++;
      }
      if ( Tama.timeSinceBored == 24*3600) {
        MainActivity.state = "dead";
         Tama.isAlive = false;
        Utils.notifyUser(Tama.name + " left because of boredom", R.raw.call);
      }
    }
     Tama.timeSinceHappyChanged++;
    if ( Tama.timeSinceHappyChanged ==  Tama.hphlp) {
       Tama.happy = Math.max(Tama.happy - 1,0);
       if (Tama.happy > 0) {
          Tama.timeSinceHappyChanged = 0;
       } else {
         Tama.isCalling = true;
        Utils.notifyUser(Tama.name + " is bored", R.raw.call);
      }
    }
  }
}
