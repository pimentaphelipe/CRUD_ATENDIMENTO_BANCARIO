const api = "http://localhost:8082/contas";


// 🔹 CREATE
function cadastrar() {
    const titular = document.getElementById("titular").value;
    const saldo = document.getElementById("saldo").value;

    if (!titular || !saldo) {
        alert("Preencha todos os campos!");
        return;
    }

    fetch(api, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ titular, saldo })
    })
    .then(res => res.json())
    .then(() => {
        alert("Conta cadastrada com sucesso!");
        limparCampos();
    })
    .catch(() => alert("Erro ao cadastrar"));
}


// 🔹 READ (por ID)
function acessar() {
    const id = document.getElementById("id").value;

    if (!id) {
        alert("Informe o ID!");
        return;
    }

    fetch(`${api}/${id}`)
        .then(res => {
            if (!res.ok) throw new Error("Conta não encontrada");
            return res.json();
        })
        .then(data => {
            contaAtual = data;

            document.getElementById("resultado").innerHTML = `
                <div>
                    <p>ID: ${data.id}</p>
                    <p>Titular: ${data.titular}</p>
                    <p>Saldo: R$ ${parseFloat(data.saldo).toFixed(2)}</p>
                </div>
            `;

            // 🔥 MOSTRAR AS SEÇÕES
            document.getElementById('operacoes').style.display = 'block';
            document.getElementById('editar').style.display = 'block';

            // 🔥 PREENCHER INPUT
            document.getElementById('novoTitular').value = data.titular || '';
        })
        .catch(err => {
            alert(err.message);
            document.getElementById('operacoes').style.display = 'none';
            document.getElementById('editar').style.display = 'none';
        });
}


// 🔹 UPDATE
function editar() {
    const id = document.getElementById("id").value;
    const titular = document.getElementById("titular").value;
    const saldo = document.getElementById("saldo").value;
    
    if (!id || !titular || !saldo) {
        alert("Preencha todos os campos!");
        return;
    }

    fetch(`${api}/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ titular, saldo })
    })
    .then(() => {
        alert("Conta atualizada!");
        limparCampos();
    })
    .catch(() => alert("Erro ao atualizar"));
}


// 🔹 DELETE
function deletar() {
    const id = document.getElementById("id").value;

    if (!id) {
        alert("Informe o ID!");
        return;
    }

    fetch(`${api}/deletar/${id}`, {
        method: "DELETE"
    })
    .then(() => alert("Conta deletada!"))
    .catch(() => alert("Erro ao deletar"));
}


// 🔹 LIMPAR CAMPOS
function limparCampos() {
    const campos = ["id", "titular", "saldo"];
    campos.forEach(campo => {
        const el = document.getElementById(campo);
        if (el) el.value = "";
    });
}


// 🔹 VOLTAR
function voltar() {
    window.location.href = "index.html";
}