def limit_calls(n):
        def decorator(func):
              count=0
              def wrapper(*args,**kwargs):
                    nonlocal count
                    if count<n:
                          count=count+1
                          return func(*args,**kwargs)
                    else:
                          print("function call limited")
              return wrapper
        return decorator

@limit_calls(2)
def greet():
    print("Hii")

greet()
greet()
greet()
greet()
