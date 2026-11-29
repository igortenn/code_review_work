public class Calculator {
    public int add(int a, int b){
      tennikovia
        return a+b;
    }
    public int dif(int a, int b){
        return a-b;
    }
    public int div(int a, int b){
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль");
        }
        return a / b;
    }
    public int times(int a, int b){
        return a * b;
    }
    public int solver(){
        int a = 15;
        int b = 3;
        int sum= add(a,b);
        int dived= div(sum, b);
        int diff = dif(a, b);
        int c = times(dived, diff);
        return c;
      
        //TODO inser your realisation in method add
        return a + b;
    }
    public int dif(int a, int b){
        //TODO inser your realisation in method dif
        return a - b;
    }
    public int div(int a, int b){
        //TODO inser your realisation in method div
        return a / b;
    }
    public int times(int a, int b){
        //TODO inser your realisation in method times
        return a * b;
    }
    public int solver(int a, int b){
        //TODO inser your realisation in method solver
        return dif(times(add(a, b), div(a, b)), add(a, b));
    }
}
