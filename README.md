## Guitar
1. when we create guitar (rick) adds a guitar in his inventory 
2. he will add the guitar details like builder, price, serial number, model, type, type of wood
3. so now user want to search for a guitar
4. so they search guitar by giving the details
5. like model, type, builder, type of wood etc... they dont know about price and serial number
6. so inventory() method has to take this specs and return the list of guitars that match the user details.
7. so user cant send whole guitar details right as they dont know about price and serial number
8. so what we can do is by creating a class called GuitarSpec

## GuitarSpec 
1. It is used to take all the details of the user 
2. like builder, type of wood, type, model.
3. so now its easy to pass this as parameter to the inventory method and get the matched guitar.

## Composition 
1. here we are not extending the guitar spec here because it is not the parent class
2. this class is truly dependent on the Guitar class.
3. GuitarSpec cant exist all alone
4. Guitar cant exits without GuitarSpec
5. This is the classic example of composition => strong (HAS-A) relationship.

## problem 2
# If i add any new property in the GuitarSpec 
a. i have to change code in inventory class.
b. that is not good right 
c. the job of class is to do its own job dont manipulate the other job because you have your job to do.

### Solution
1. what we can do is we put all the search and all in the GuitarSpec
2. and let guitarSpec do its job 
3. inventory let it be chill 
4. just call the GuitarSpec method that's it
5. This particular code can be reUsed.