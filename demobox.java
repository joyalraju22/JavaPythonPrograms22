class box
{
       double length;
       double height;
       double breadth;

       String color;
void volume()
{
       double v= length*breadth*height;
       System.out.println(v);
}


void getcolor()
        {
          System.out.println("color of the box=" +color);
        }
}

class demobox
        {
        public static void main(String args[])
               {
                       box redbox= new box();
                       redbox.length=12.5;
                       redbox.height=16.5;
                       redbox.breadth=13.5;
                       redbox.color="red";
                       redbox.volume();
                       redbox.getcolor();
               }
        }