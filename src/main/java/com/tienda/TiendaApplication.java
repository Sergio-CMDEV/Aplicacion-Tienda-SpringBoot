package com.tienda;

import com.tienda.entity.Categoria;
import com.tienda.entity.Producto;
import com.tienda.repository.CategoriaRepositorio;
import com.tienda.repository.ProductoRepositorio;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.math.BigDecimal;

@SpringBootApplication
public class TiendaApplication {

	public static void main(String[] args) {
		SpringApplication.run(TiendaApplication.class, args);
	}

	@Bean
	CommandLineRunner datos(CategoriaRepositorio cats, ProductoRepositorio prods) {
		return args -> {

			if (cats.count() > 0) return;

			//Categorias
			Categoria electronica = new Categoria("Electrónica", "Dispositivos y gadgets electrónicos", true);
			Categoria ropa = new Categoria("Ropa", "Prendas de vestir para todas las edades", true);
			Categoria hogar = new Categoria("Hogar", "Productos para el hogar y decoración", true);
			Categoria deportes = new Categoria("Deportes", "Material deportivo y fitness", false);

			cats.save(electronica);
			cats.save(ropa);
			cats.save(hogar);
			cats.save(deportes);

			//Productos
			prods.save(new Producto("ELEC-001", "Auriculares Bluetooth", new BigDecimal("49.99"), 30, "https://i.imgur.com/auriculares.jpg", electronica));
			prods.save(new Producto("ELEC-002", "Cargador USB-C", new BigDecimal("12.99"), 100, "https://i.imgur.com/cargador.jpg", electronica));
			prods.save(new Producto("ROPA-001", "Camiseta básica blanca", new BigDecimal("9.99"), 50, "https://i.imgur.com/camiseta.jpg", ropa));
			prods.save(new Producto("ROPA-002", "Vaqueros slim fit", new BigDecimal("39.99"), 25, "https://i.imgur.com/vaqueros.jpg", ropa));
			prods.save(new Producto("HOGAR-001", "Lámpara de escritorio", new BigDecimal("24.99"), 15, "https://i.imgur.com/lampara.jpg", hogar));
			prods.save(new Producto("DEP-001", "Botella de agua 1L", new BigDecimal("7.99"), 60, "https://i.imgur.com/botella.jpg", deportes));

		};
	}
}