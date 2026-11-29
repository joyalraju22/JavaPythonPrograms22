class Engine:    
	def start(self):        
		print("Engine starting...")
class Car:    
	def __init__(self):        
		self.engine = Engine()  # composition        
	def drive(self):        
		self.engine.start()        
		print("Car is moving")
Ford = Car()
Ford.drive()
