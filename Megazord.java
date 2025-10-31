package zordMega;
import robocode.*;
import java.awt.Color;
import robocode.AdvancedRobot;
import robocode.util.Utils;

// API help : https://robocode.sourceforge.io/docs/robocode/robocode/Robot.html

/**
 * Megazord - a robot by (your name here)
 */
public class Megazord extends AdvancedRobot
{

	/**
	 * run: Megazord's default behavior
	 */
	public void run() {
		
		setBodyColor(Color.blue);
		setGunColor(Color.green);
		setRadarColor(Color.red);
		setScanColor(Color.red);
		setBulletColor(Color.yellow);
		setAdjustGunForRobotTurn(true);
       setAdjustRadarForGunTurn(true);
		
		// Initialization of the robot should be put here

		// After trying out your robot, try uncommenting the import at the top,
		// and the next line:

		// setColors(Color.red,Color.blue,Color.green); // body,gun,radar

		// Robot main loop
		while(true) {
			
		
			
			
		
			// Anda pra frente e volta se chegar perto da parede
			setAhead(90);
			setTurnRadarRight(360);
			setTurnRight(9000);
			execute();
			double distanciaParede = 100;
			double Y = getY();
			double X = getX();
			double largura = getBattleFieldWidth();
			double altura = getBattleFieldHeight();
			if(Y < distanciaParede || X < distanciaParede || X > largura - distanciaParede || Y > altura - distanciaParede) {
				setBack(50);
				setTurnLeft(75);
				ahead(90);
				
			}
			
			
		}
	}

	public void onScannedRobot(ScannedRobotEvent e) {
		// Tenta ajustar a mira e a força do adversário dependendo da distância
		double Y = getY();
		double X = getX();
		
		
		
		double distancia = e.getDistance();
		
		
		
      	double angulo = Utils.normalRelativeAngleDegrees(e.getBearing() + (getHeading() - getGunHeading()));

        turnGunRight(angulo);

        if (distancia < 100) {

            setFire(3);
        } else if (distancia >= 100 && distancia < 250) {
            setFire(2);
        } else {
            setFire(1);
        }
		
		setTurnRight(e.getBearing());
		setAhead(distancia * 0.3);
		
    }

	/**
	 * onHitByBullet: What to do when you're hit by a bullet
	 */
	public void onHitByBullet(HitByBulletEvent e) {
		// Gira 90 graus quando atingido
		turnRight(Utils.normalRelativeAngleDegrees(90-(getHeading()-e.getHeading())));
		setAhead(60);
	}
	
	/**
	 * onHitWall: What to do when you hit a wall
	 */
	public void onHitWall(HitWallEvent e) {
		// Replace the next line with any behavior you would like
		e.getBearing();
		if (e.getBearing() >= -90 && e.getBearing() <= 90)
		{
				back(50);
		}
		else
		{
			ahead(50);
		}		
	}	
}
