package edu.hitsz.aircraft;

import edu.hitsz.aircraft.shootStrategy.Direct;
import edu.hitsz.aircraft.shootStrategy.No;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;

/**
 *云，遮挡玩家视线
 * @author hitsz
 */
public class Cloud extends AbstractAircraft {

    private static Cloud instance = null;

    public static synchronized Cloud getInstance(){
        if(instance == null){
            instance =new Cloud(0,
                    -200,
                    0, 2, 50);
        }
        return instance;
    }


    public Cloud(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.setShootStrategy(new No());
        this.direction = -1;
    }

    @Override
    public void forward() {
        if (locationY < Main.WINDOW_HEIGHT) {
            // 向下移动
            locationY += speedY;
        } else {
            // 停止垂直移动
            speedY = 0;
        }

        // 判定 y 轴向下飞行出界
        if (locationY >= Main.WINDOW_HEIGHT) {
            vanish();
        }
    }


}
