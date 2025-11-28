// helo word my name is mike

// nueva ramas en git
package Main;

import java.time.LocalDate;
import java.util.Scanner;

import Implementacion.LogicaMetodos;
import Model.Computadoras;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lectura = null;

		String marca;
		LocalDate fechaRegistro;
		float precio;
		boolean estatus;
		int menuPrin;

		Computadoras computadora;

		LogicaMetodos imp = new LogicaMetodos();

		do {

			System.out.println("Menu Primcipal");
			System.out.println("1--Alta");
			System.out.println("2--Mostrar");
			System.out.println("3--Buscar");
			System.out.println("4--Editar");
			System.out.println("5--Eliminar");
			System.out.println("6--Salir");

			lectura = new Scanner(System.in);
			menuPrin = lectura.nextInt();

			switch (menuPrin) {
			case 1:
				try {
					System.out.println("ingrese la marca");
					lectura = new Scanner(System.in);
					marca = lectura.nextLine();
					
					System.out.println("ingrese la fecha de registro: año-mes-dia ");
					lectura = new Scanner(System.in);
					String fechaIngreso = lectura.nextLine();
					//polimorfismo puro
					fechaRegistro = LocalDate.parse(fechaIngreso);
					
					System.out.println("ingrese el precio ");
					lectura = new Scanner(System.in);
					precio = lectura.nextFloat();
					
					System.out.println("ingrese el estatus true-false ");
					lectura = new Scanner(System.in);
					estatus = lectura.nextBoolean();
					
					//se crea el objeto
					computadora = new Computadoras(marca, fechaRegistro, precio, estatus);
					
					// agregar al hashMap
					imp.guardar(computadora);
					System.out.println("se guardo");

				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Error al guardar");
				}
				
				break;

			case 2:

				imp.mostrar();
				
				break;
			case 3:
				 System.out.println("ingrese la marca");
				 lectura = new Scanner(System.in);
				 marca = lectura.nextLine();
				 
				 //buscar
				 computadora = imp.buscar(marca);
				 
				 if(computadora != null) {
					 System.out.println(computadora);
				 }else {
					 System.out.println("No existe esa marca");
				 } 
				 
				break;
			case 4:
				 System.out.println("ingrese la marca");
				 lectura = new Scanner(System.in);
				 marca = lectura.nextLine();
				 
				 //buscar
				 computadora = imp.buscar(marca);
				 
				 if(computadora != null) {
					 System.out.println(computadora);
					 
					 //proceso para editar
					 System.out.println("Ingrese el nuevo precio");
					 lectura = new Scanner(System.in);
					 precio = lectura.nextFloat();
					 
					 //actualizamos el objeto
					 computadora.setPrecio(precio);
					 
					 //actualizamos el hashMap
					 imp.editar(computadora);
					 System.out.println("Se edito");
					 
					 
				 }else {
					 System.out.println("No existe esa marca");
				 } 
				break;
			case 5:
				System.out.println("ingrese la marca a eliminar");
				lectura = new Scanner(System.in);
				marca = lectura.nextLine();
				// eliminar
				imp.eliminar(marca);
				System.out.println("se ha eliminado");
				
				
				break;
			}

		} while (menuPrin < 6);

	}

}
