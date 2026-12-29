<?php
header('Content-Type: application/json');
require 'auth_helper.php';

$servidor = "localhost";
$utilizador = "root";
$password = "";
$basedados = "nomeutempo";

$conexao = new mysqli($servidor, $utilizador, $password, $basedados);

if ($conexao->connect_error) {
    die(json_encode(["erro" => "Falha na ligação à base de dados"]));
}

$resultado = $conexao->query("SELECT * FROM locais");

$locais = array();
while ($linha = $resultado->fetch_assoc()) {
    $locais[] = $linha;
}

echo json_encode($locais);

$conexao->close();
?>