package geometric;

public class Circle implements Shape{
    Draw2D draw2D;
    Draw3D draw3D;

  Circle(Draw2D draw2D,Draw3D draw3D){
      this.draw3D = draw3D;
      this.draw2D = draw2D;
  }
  Circle(Draw2D draw2D){
      this.draw2D = draw2D;
  }

    @Override
    public void draw2D() {
         this.draw2D.draw2D("circle");
    }

    @Override
    public void draw3D() {
          this.draw3D.draw3D("circle");
    }
}
