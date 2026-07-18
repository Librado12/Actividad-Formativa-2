<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sistema de control escolar</title>
</head>

<body>
    <?php

        // Crear un objeto de la clase estudiante
        $estudiante1 = new estudiante("Juan", "Pérez", "2001-01-01", "H", "2021001", "Ingeniería en Sistemas");
        // Establecer la CURP del estudiante
        $estudiante1->setCurp("JUAP200101HDFRRL01");
        // Mostrar información del estudiante
        echo $estudiante1->getName() . "<br>";
        // Mostrar matrícula del estudiante
        echo $estudiante1->getMatricula() . "<br>";
        // Mostrar carrera del estudiante
        echo $estudiante1->getCarrera() . "<br>";
        // Mostrar CURP del estudiante
        echo $estudiante1->getCurp() . "<br><br>";
        // Mostrar edad del estudiante
        echo "Edad del estudiante: " . $estudiante1->getAge() . " años<br><br>";

        // Cambiar la carrera del estudiante
        $estudiante1->setCarrera("Ingeniería en Computación");
        // Mostrar la nueva carrera del estudiante
        echo "Nueva carrera del estudiante: " . $estudiante1->getCarrera() . "<br><br>";

        // Crear un objeto de la clase profesor
        $profesor1 = new profesor("María", "González", "1988-06-28", "M", "EMP123", "Matemáticas");
        // Establecer la CURP del profesor
        $profesor1->setCurp("MAGM350101MDFRRL02");
        // Mostrar información del profesor
        echo $profesor1->getName() . "<br>";
        echo $profesor1->getEmpleado() . "<br>";
        echo $profesor1->getDepartamento() . "<br>";
        echo $profesor1->getCurp() . "<br>";
        // Mostrar edad del profesor
        echo "Edad del profesor: " . $profesor1->getAge() . " años<br><br>";
    ?>
</body>

</html>

<?php
class persona {
    public $p_nombre = "";
    public $p_apellido = "";
    public $p_sexo ="";
    public $p_curp = "";
    public $p_birthdate = "";

    // Constructor de la clase persona
    public function __construct($nombre, $apellido, $birthdate, $sexo) {
        $this->p_nombre = $nombre;
        $this->p_apellido = $apellido;
        $this->p_birthdate = $birthdate;
        $this->p_sexo = $sexo;
    }

    // Método para obtener el nombre completo de la persona
    public function getName() {
        return $this->p_nombre . " " . $this->p_apellido;
    }

    // Método para calcular la edad de la persona
    function getAge() {
        $today = new DateTime();
        $birthdate = new DateTime($this->p_birthdate);
        $age = $today->diff($birthdate)->y;
        return $age;
    }

    // Métodos para obtener y establecer la CURP de la persona
    public function getCurp() {
        return $this->p_curp;
    }

    // Método para establecer la CURP de la persona
    public function setCurp($curp) {
        $this->p_curp = $curp;
    }
}

// Clase estudiante que hereda de persona
class estudiante extends persona {

    public $e_matricula = "";
    public $e_carrera = "";

    // Constructor de la clase estudiante
    public function __construct($nombre, $apellido, $edad, $sexo, $matricula, $carrera) {
        // Llamada al constructor de la clase padre (persona)
        parent::__construct($nombre, $apellido, $edad, $sexo);
        // Establecer la matrícula y carrera del estudiante
        $this->e_matricula = $matricula;
        $this->e_carrera = $carrera;
    }

    // Métodos para obtener y establecer la matrícula y carrera del estudiante
    public function getMatricula() {
        return $this->e_matricula;
    }

    // Método para obtener la carrera del estudiante
    public function getCarrera() {
        return $this->e_carrera;
    }

    // Método para establecer la carrera del estudiante
    public function setCarrera($carrera) {
        $this->e_carrera = $carrera;
    }
}

// Clase profesor que hereda de persona
class profesor extends persona {
    public $p_empleado = "";
    public $p_departamento = "";

    // Constructor de la clase profesor
    public function __construct($nombre, $apellido, $edad, $sexo, $empleado, $departamento) {
        // Llamada al constructor de la clase padre (persona)
        parent::__construct($nombre, $apellido, $edad, $sexo);
        // Establecer el número de empleado y el departamento del profesor
        $this->p_empleado = $empleado;
        $this->p_departamento = $departamento;
    }

    // Métodos para obtener el número de empleado y el departamento del profesor
    public function getEmpleado() {
        return $this->p_empleado;
    }

    // Método para obtener el departamento del profesor
    public function getDepartamento() {
        return $this->p_departamento;
    }
}