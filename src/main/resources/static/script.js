
async function  fetchdatos(){
    await fetch("http://localhost:8080/cliente_suscrito").then((data) => data.json()).then((data) => console.log(data))
}

// Función para aumentar el tamaño de la letra
function aumentarLetra() {
    var currentSize = parseFloat(window.getComputedStyle(document.body).fontSize);
    document.body.style.fontSize = (currentSize * 1.2) + 'px'; // Aumenta el tamaño de la letra en un 20%
}

// Función para disminuir el tamaño de la letra
function disminuirLetra() {
    var currentSize = parseFloat(window.getComputedStyle(document.body).fontSize);
    document.body.style.fontSize = (currentSize / 1.2) + 'px'; // Disminuye el tamaño de la letra en un 20%
}
import { Ripple, initMDB } from "mdb-ui-kit";

initMDB({ Ripple });