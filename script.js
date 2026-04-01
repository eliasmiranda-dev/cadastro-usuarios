let usuarios = [];

function adicionarUsuario() {
    const input = document.getElementById("nome");
    const nome = input.value;

    if (nome === "") {
        alert("Digite um nome!");
        return;
    }

    usuarios.push(nome);
    atualizarLista();

    input.value = "";
}

function atualizarLista() {
    const lista = document.getElementById("listaUsuarios");
    lista.innerHTML = "";

    for (let i = 0; i < usuarios.length; i++) {
        const li = document.createElement("li");
        li.textContent = usuarios[i];
        lista.appendChild(li);
    }
}