def check_integer(func):
    def wrapper(arg):
        if isinstance(arg, int):
            return func(arg)
        else:
            print("Error: Argument is not an integer.")
    return wrapper

@check_integer
def square(x):
    print(x * x)

square(5)
square("hello")
