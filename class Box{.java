class Box{

    //state of the Box : tight enapsulation 
    private double width , depth , heigth; // instance variable 
    // parameterized constructor 
    Box(double w , double d , double h)
    {
        width = w;
        depth = d;
        heigth = h;
    }
    Box(double side){
        //width=depth=height=side;
        //this(); // default constructor  cp error 
        this(side,side,side);
    }
}