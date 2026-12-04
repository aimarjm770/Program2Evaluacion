package principal;

import java.util.ArrayList;
import java.util.Scanner;

import modelo.Ataque;
import modelo.Campesino;
import modelo.Mago;
import modelo.Personaje;
import modelo.Soldado;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*Personaje personaje=new Personaje("maider", 5, 55);
		personaje.presentarse();	
		
		Mago mago=new Mago("maider", 5, 55, 10, Ataque.FUEGO);
		mago.play();
		mago.presentarse();
		
		Soldado soldado1=new Soldado("maider", 5, 55, "lanza", 35);
		soldado1.play();
		soldado1.recibirDanio(0);
		
		Campesino campesino=new Campesino ("maider", 5, 55, "hoz", 20);
		campesino.play();
		campesino.venderCosecha();
		
		Personaje soldado=new Soldado("Universal", 5, 55, "lanza", 35);
		soldado.play();
		soldado.metodoSoloPersonaje();
		soldado.mejorarArmadura(10);
		((Soldado)soldado).mejorarArmadura(10);*/
		
		System.out.println("Numero de personajes creados:"+ Personaje.getNumeroPersonajes());
		
		ArrayList<Personaje>personajeAL= new ArrayList <Personaje>();
			
			for(int contador=0; contador<4;contador++) {

				personajeAL.add(new Campesino ("campesino"+ contador, 5, 55, "hoz", 20));
			}
			
			personajeAL.remove(1);
			personajeAL.re
			
			for(int contador=0; contador<personajeAL.size();contador++) {
				
				if(personajeAL.get(contador)!=null) {
					
				}
			}
		
		Personaje[] personajes= new Personaje [3];
		Main.rellenarArray(personajes);
		Main.recorrerArrayMostrandoCampesino(personajes);
	} 	
	
	public static void rellenarArray(Personaje[] personajes) {
		
		personajes[0]= new Mago("Pepe", 15, 30, 5, Ataque.FUEGO);
		personajes[1]= new Soldado("Paco", 15, 30, "ESPADA_LARGA", 5);
		personajes[2]= new Campesino("Pedro", 15, 30,"Azada",10);
	}
	
	public static void recorrerArrayMostrandoCampesino(Personaje[] personajes) {
		
		for(int i=0; i<personajes.length; i++) {
			if(personajes[i]!=null && personajes [i] instanceof Campesino) {
				personajes[i].presentarse();
		}
	 }
	}	
}
