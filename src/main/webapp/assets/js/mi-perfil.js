// Muestra / oculta el cuadro de "Cambiar contraseña" dentro de Mi perfil (sin cambiar de vista).
const cuadro = document.getElementById("cuadroContrasena");
const btnMostrar = document.getElementById("btnMostrarContrasena");
const btnCancelar = document.getElementById("btnCancelarContrasena");
const form = document.getElementById("formContrasena");

function abrir() {
    cuadro.classList.remove("d-none");
    btnMostrar.setAttribute("aria-expanded", "true");
    cuadro.scrollIntoView({ behavior: "smooth", block: "start" });
    document.getElementById("actual").focus();
}

function cerrar() {
    form.reset();
    cuadro.classList.add("d-none");
    btnMostrar.setAttribute("aria-expanded", "false");
}

btnMostrar.addEventListener("click", () => {
    cuadro.classList.contains("d-none") ? abrir() : cerrar();
});
btnCancelar.addEventListener("click", cerrar);

// Si el servidor regresó un error, el cuadro ya viene abierto: lo enfocamos.
if (!cuadro.classList.contains("d-none")) {
    cuadro.scrollIntoView({ block: "start" });
}