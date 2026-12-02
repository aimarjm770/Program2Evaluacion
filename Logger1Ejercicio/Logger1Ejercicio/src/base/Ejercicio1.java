package base;

import java.util.logging.*;

public class Ejercicio1 {
	
    public static void main(String[] args) {

    	 //1.- Crear instancia logger
    	 Logger logger = Logger.getLogger(Ejercicio1.class.getName()); 
    	 //2.-Evitar duplicado con el logger
    	 logger.setUseParentHandlers(false);
    	 //3.-Crear ConsoleHandler
    	 Handler handler= new ConsoleHandler();
    	 logger.addHandler(handler);
    	 //4.-Definir nivel
    	 handler.setLevel(Level.INFO);
    	 
    	 		logger.info("Iniciando en programa.");
    	 		// o este tambien vale: logger.log(Level.INFO,"Iniciando en programa.");
    	 		
              	Calculator calc = new Calculator();
              	logger.info("Suma de 3 + 4");
               	double r1 = calc.add(3, 4);
               	logger.info("Resultado suma " + r1);
               	
               	logger.info("Resultado resta 7 + 4");
              	double r4 = calc.sub(7, 4);
              	logger.info("Resultado resta " + r4);
              	
            	logger.info("Multiplicacion de 5 + 2");
        	    double r2 = calc.mul(5, 2);
        	    logger.info("Resultado multiplicacion " + r2);
        	    
        	try {
        		calc.div(10, 0);
        	}
               catch(Exception e) {
            	   logger.severe("Error de division" + e.getMessage());
               }
        		logger.info("Programa finalizado");
           }
}