class vehicle:
    def __init__(self,brand,colour):
        self.brand=brand
        self.colour=colour

class car(vehicle):
    def __init__(self, brand, colour ,model ,price):
        super().__init__(brand, colour)
        self.model=model
        self.price=price

    def display(self):
        print(f"Brand:{self.brand}")
        print(f"Colour:{self.colour}")
        print(f"Model:{self.model}")
        print(f"Price:{self.price}")


car1=car("toyota","black","fortuner",5000000)
car1.display()
