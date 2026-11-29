import math

pi = math.pi

class shape:
    def area(self):
        pass

class square(shape):
    def __init__(self,side):
        self.side=side

    def area(self):
        return self.side * self.side
    
    def display(self):
         print(f"area = {self.area()}")

class circle(shape):
    def __init__(self,rad):
        self.rad=rad
    
    def area(self):
        return pi * ( self.rad * self.rad )

    def display(self):
        print(f"area = {self.area()}")


side=int(input("Enter the lenght of a side of the square "))
rad=int(input("Enter the radius of circle "))
sq=square(side)
sq.display()
cir=circle(rad)
cir.display()



    
