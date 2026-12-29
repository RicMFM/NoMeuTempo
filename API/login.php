<?php
header('Content-Type: application/json');

$servidor = "localhost";
$utilizador = "root";
$password = "";
$basedados = "nomeutempo";

$conexao = new mysqli($servidor, $utilizador, $password, $basedados);

if ($conexao->connect_error) {
    http_response_code(500);
    die(json_encode(["erro" => "Falha na ligação à base de dados"]));
}

$username = $_POST['username'] ?? '';
$pass = $_POST['password'] ?? '';

if ($username === '' || $pass === '') {
    http_response_code(400);
    die(json_encode(["erro" => "Username e password são obrigatórios"]));
}

$stmt = $conexao->prepare("SELECT id, password FROM users WHERE username = ?");
$stmt->bind_param("s", $username);
$stmt->execute();
$resultado = $stmt->get_result();

if ($resultado->num_rows === 0) {
    http_response_code(401);
    die(json_encode(["erro" => "Utilizador não encontrado"]));
}

$linha = $resultado->fetch_assoc();

if (!password_verify($pass, $linha['password'])) {
    http_response_code(401);
    die(json_encode(["erro" => "Password incorreta"]));
}

$token = bin2hex(random_bytes(32));

$stmt2 = $conexao->prepare("INSERT INTO sessoes (token, user_id) VALUES (?, ?)");
$stmt2->bind_param("si", $token, $linha['id']);
$stmt2->execute();

echo json_encode(["token" => $token]);

$stmt->close();
$stmt2->close();
$conexao->close();
?>