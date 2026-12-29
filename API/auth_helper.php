<?php
function validarToken($conexao, $token) {
    if ($token === '') return false;

    $stmt = $conexao->prepare("SELECT user_id FROM sessoes WHERE token = ?");
    $stmt->bind_param("s", $token);
    $stmt->execute();
    $resultado = $stmt->get_result();

    if ($resultado->num_rows === 0) return false;

    $linha = $resultado->fetch_assoc();
    return $linha['user_id'];
}
?>