from abc import ABC, abstractmethod
import math
pi = math.pi

class shape:
    @abstractmethod
    def area(self):
        pass
    def peri(self):
        pass

class circle(shape):
    def __init__(self,radius):
        self.radius=radius
    def area(self):
        return pi * (self.radius * self.radius)
    def peri(self):
        return 2 * pi * self.radius
    def display_cir(self):
        print(f"area of the circle is : {self.area()}")
        print(f"perimeter of the circle is : {self.peri()}")
        print("-------------------")
    
class triangle(shape):
    def __init__(self,base,height,hypotenuse):
        self.base=base
        self.height=height
        self.hypotenuse=hypotenuse
    def area(self):
        return (self.base * self.height)/2
    def peri(self):
        return self.base + self.height + self.hypotenuse
    def display_tri(self):
        print(f"area of the triangle is : {self.area()}")
        print(f"perimeter of the triangle is : {self.peri()}")

c1=circle(3)
c1.display_cir()

t1=triangle(2,3,4)
t1.display_tri()