package com.transporte.colectivos;

public class GestorCiudades {

	private static GestorCiudades gestorCiudades;

	public static GestorCiudades getGestor() {
		
		if(gestorCiudades == null) {
			synchronized (GestorCiudades.class) {
				if(gestorCiudades == null) {
					gestorCiudades = new GestorCiudades();
				}
			}
		}
		return gestorCiudades;	
	}
	
	public void crearCiudad() {
		
	}
}
