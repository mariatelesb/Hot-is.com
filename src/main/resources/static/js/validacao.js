// Validação do formulário de hóspede
function validarHospede() {
    var nome = document.getElementById("nome");
    var email = document.getElementById("email");
    var telefone = document.getElementById("telefone");
    var cpf = document.getElementById("cpf");

    if (nome.value.trim() === "") {
        alert("Preencha o campo nome!");
        nome.focus();
        return false;
    }

    if (email.value.trim() === "") {
        alert("Preencha o campo e-mail!");
        email.focus();
        return false;
    }

    if (telefone.value.trim() === "") {
        alert("Preencha o campo telefone!");
        telefone.focus();
        return false;
    }

    if (cpf.value.trim() === "") {
        alert("Preencha o campo CPF!");
        cpf.focus();
        return false;
    }

    return true;
}

// Validação do formulário de quarto
function validarQuarto() {
    var numero = document.getElementById("numero");
    var tipo = document.getElementById("tipo");
    var preco = document.getElementById("precoPorNoite");

    if (numero.value.trim() === "") {
        alert("Preencha o número do quarto!");
        numero.focus();
        return false;
    }

    if (tipo.value === "") {
        alert("Selecione o tipo do quarto!");
        tipo.focus();
        return false;
    }

    if (preco.value.trim() === "" || preco.value <= 0) {
        alert("Preencha o preço por noite!");
        preco.focus();
        return false;
    }

    return true;
}

// Validação do formulário de reserva
function validarReserva() {
    var hospede = document.getElementById("hospede.id");
    var quarto = document.getElementById("quarto.id");
    var checkIn = document.getElementById("checkIn");
    var checkOut = document.getElementById("checkOut");

    if (hospede.value === "") {
        alert("Selecione um hóspede!");
        hospede.focus();
        return false;
    }

    if (quarto.value === "") {
        alert("Selecione um quarto!");
        quarto.focus();
        return false;
    }

    if (checkIn.value === "") {
        alert("Selecione a data de check-in!");
        checkIn.focus();
        return false;
    }

    if (checkOut.value === "") {
        alert("Selecione a data de check-out!");
        checkOut.focus();
        return false;
    }

    // Verifica se check-out é depois do check-in
    if (checkOut.value <= checkIn.value) {
        alert("A data de check-out deve ser após o check-in!");
        checkOut.focus();
        return false;
    }

    return true;
}

// Confirmação antes de excluir
function confirmarExclusao(mensagem) {
    return confirm(mensagem || "Deseja realmente excluir este registro?");
}

// Confirmação para check-in
function confirmarCheckIn() {
    return confirm("Confirmar check-in do hóspede?");
}

// Confirmação para check-out
function confirmarCheckOut() {
    return confirm("Confirmar check-out do hóspede?");
}

// Confirmação para cancelar reserva
function confirmarCancelamento() {
    return confirm("Deseja cancelar esta reserva?");
}