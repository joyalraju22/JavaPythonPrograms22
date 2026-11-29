import math

pi = math.pi

class shape:
    def area(self):
        pass

class square(shape):
    def __init__(self, side):
        self.side = side

    def area(self):
        return self.side * self.side

    def display(self):
        print(f"Side : {self.side}")
        print(f"Area = {self.area()}")

class circle(shape):
    def __init__(self, rad):
        self.rad = rad

    def area(self):
        return pi * (self.rad * self.rad)

    def display(self):
        print(f"Radius : {self.rad}")
        print(f"Area = {self.area()}")

# main program
side = int(input("Enter the length of a side of the square: "))
rad = int(input("Enter the radius of the circle: "))

sq = square(side)
sq.display()

cir = circle(rad)
cir.display()
