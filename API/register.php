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
    die(json_encode(["erro" => "O Username e a password são obrigatórios"]));
}

if (strlen($username) < 3) {
    http_response_code(400);
    die(json_encode(["erro" => "O Username deve ter pelo menos 3 caracteres"]));
}

if (strlen($pass) < 4) {
    http_response_code(400);
    die(json_encode(["erro" => "A Password deve ter pelo menos 4 caracteres"]));
}

$stmt = $conexao->prepare("SELECT id FROM users WHERE username = ?");
$stmt->bind_param("s", $username);
$stmt->execute();
$resultado = $stmt->get_result();

if ($resultado->num_rows > 0) {
    http_response_code(409);
    die(json_encode(["erro" => "O Username já existe"]));
}

$passwordHash = password_hash($pass, PASSWORD_DEFAULT);

$stmt2 = $conexao->prepare("INSERT INTO users (username, password) VALUES (?, ?)");
$stmt2->bind_param("ss", $username, $passwordHash);
$stmt2->execute();

$userId = $conexao->insert_id;

// Gera logo um token de sessão, para o utilizador entrar automaticamente após o registo
$token = bin2hex(random_bytes(32));

$stmt3 = $conexao->prepare("INSERT INTO sessoes (token, user_id) VALUES (?, ?)");
$stmt3->bind_param("si", $token, $userId);
$stmt3->execute();

echo json_encode(["token" => $token]);

$stmt->close();
$stmt2->close();
$stmt3->close();
$conexao->close();
?>
