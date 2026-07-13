const API_URL = "http://localhost:8080/api";

export async function obtenerProductos() {
	const respuesta = await fetch(`${API_URL}/productos`);
	if(!respuesta.ok){
		throw new Error("No fue posible obtener los productos.");
	}
	return await respuesta.json();
}

export async function obtenerProducto(id) {
	const respuesta = await fetch(`${API_URL}/productos/${id}`);
	if(!respuesta.ok){
		throw new Error("No fue posible obtener los productos.");
	}
	return await respuesta.json();
}
