import {obtenerProductos} from "./api.js";

async function iniciar(){
  const productos = await obtenerProductos(); // obtine los productos de la BD
  mostrarCatalogo(productos);
}

// creamos y mostramos el catalogo de productos
function mostrarCatalogo(productos){
  //Agragamos las targetas de productos
  const catalogo = document.getElementById("catalogo");
  for(const producto of productos){
    crearTarjeta(producto, catalogo);
  }
}

//Creamos la tarjeta de cada producto
function crearTarjeta(producto, catalogo){

	const tarjeta = document.createElement("div");
  tarjeta.classList.add("tarjeta");
  const imagen = document.createElement("img");
  imagen.classList.add("imagen-producto");
	const nombre = document.createElement("h2");
  nombre.classList.add("nombre-producto");
  const precio = document.createElement("p");
  precio.classList.add("precio-producto");
  const boton = document.createElement("button")
  boton.classList.add("boton-producto");

  imagen.src = producto.imagenURL;
  imagen.onerror= () => {
    imagen.src = "img/sin-imagen.png";
  }
  nombre.textContent = producto.nombre;
	precio.textContent = producto.precio;
  boton.textContent = "VER PRODUCTO";
  botonAcciones(boton, producto);

  tarjeta.appendChild(imagen);
	tarjeta.appendChild(nombre);
	tarjeta.appendChild(precio);
  tarjeta.appendChild(boton);
	catalogo.appendChild(tarjeta);
}

function botonAcciones(boton, producto){
  boton.addEventListener("click", () => {
    window.location.href = `producto.html?id=${producto.id}`; 
  });
}

iniciar(); 
