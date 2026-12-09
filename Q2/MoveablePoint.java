public class MoveablePoint implements Movable{
private int x;
private int y;
private int xSpeed;
private int ySpeed;


public MoveablePoint(int x , int y , int xSpeed , int ySpeed){
    this.x=x;
    this.y=y;
    this.xSpeed=xSpeed;
    this.ySpeed=ySpeed;
}

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setxSpeed(int xSpeed) {
        this.xSpeed = xSpeed;
    }

    public void setySpeed(int ySpeed) {
        this.ySpeed = ySpeed;
    }


    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getxSpeed() {
        return xSpeed;
    }

    public int getySpeed() {
        return ySpeed;
    }

    @Override
    public void moveUP() {
     System.out.println(y+=ySpeed);
    }

    @Override
    public void moveDown() {
        System.out.println(y-=ySpeed);
    }

    @Override
    public void moveLeft() {
        System.out.println(x-=xSpeed);
    }

    @Override
    public void moveRight() {
        System.out.println(x+=xSpeed);
    }
}
