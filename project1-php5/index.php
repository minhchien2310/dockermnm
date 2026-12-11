<?php
header('Content-Type: application/json; charset=utf-8');

$host = getenv('DB_HOST') ?: 'mysql-php5';
$db   = getenv('DB_NAME') ?: 'php5_db_mnm';
$user = getenv('DB_USER') ?: 'php_test';
$pass = getenv('DB_PASS') ?: 'minhchien2310';

$conn = new mysqli($host, $user, $pass, $db);
if ($conn->connect_error) {
    http_response_code(500);
    echo json_encode(array('error' => 'Ket noi MySQL that bai: ' . $conn->connect_error));
    exit;
}

$result = $conn->query("SELECT id, name, email FROM users");
$users = array();
while ($row = $result->fetch_assoc()) {
    $users[] = $row;
}

echo json_encode(array(
    'service' => 'Project 1 - PHP ' . phpversion() . ' + Apache + MySQL',
    'data' => $users
));
$conn->close();