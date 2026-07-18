package geometric;

public class Square implements Shape{
  private    Draw3D draw3D;
  private   Draw2D draw2D;

    public  void setDraw3D(Draw3D draw3D){
        this.draw3D = draw3D;
    }
    public  void setDraw2D(Draw2D draw2D){
        this.draw2D = draw2D;
    }
    @Override
    public void draw2D() {
        this.draw3D.draw3D("square");
    }

    @Override
    public void draw3D() {
       this.draw2D.draw2D("square");
    }
}
