const parametros = new URLSearchParams(window.location.search);
const id = parametros.get("id");
import {obtenerProducto} from "./api.js";
console.log("1");

async function iniciar(){
  console.log("2");
  const producto = await obtenerProducto(id);
  mostrarDetalle(producto);
}

function mostrarDetalle(producto){
  console.log("3");
  const detalle = document.getElementById("producto");
  
  const imagen = document.createElement("img");
  imagen.classList.add("img");
  const tarjetaDatos = document.createElement("div");
  tarjetaDatos.classList.add("tarjetaDatos");
  const nombre = document.createElement("h2");
  nombre.classList.add("nombre-producto");
  const precio = document.createElement("p")
  precio.classList.add("precio-producto");
  const descripcion = document.createElement("p");
  descripcion.classList.add("descripcion-producto");
  const stock = document.createElement("p");
  descripcion.classList.add("stock-producto");
  const botonComprar = document.createElement("button");
  botonComprar.classList.add("boton-comprar");
  const botonAgregar = document.createElement("button");
  botonAgregar.classList.add("boton-agregar");

  imagen.src = producto.imagenURL;
  imagen.onerror= () => {
    imagen.src = "img/sin-imagen.png";
  }
  nombre.textContent = producto.nombre;
  precio.textContent = producto.precio;
  descripcion.textContent = producto.descripcion;
  stock.textContent = `Stock: ${producto.stock}`;
  botonComprar.textContent = "Comprar";
  botonAgregar.textContent = "Agregar al Carrito";

  tarjetaDatos.appendChild(nombre);
  tarjetaDatos.appendChild(precio);
  tarjetaDatos.appendChild(descripcion);
  tarjetaDatos.appendChild(stock);
  tarjetaDatos.appendChild(botonComprar);
  tarjetaDatos.appendChild(botonAgregar);
  detalle.appendChild(imagen);
  detalle.appendChild(tarjetaDatos);
}

iniciar();
