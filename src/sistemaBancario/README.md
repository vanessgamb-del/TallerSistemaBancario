¿Por qué usar CuentaBancaria como tipo de variable?
Trataria a los objetos o productos de forma generica.


¿Qué ventaja concreta dio eso? 
La ventaja es el desacoplamiento. El Main no necesita saber los detalles técnicos de cada 
cuenta para interactuar con ellas; solo confía en el "contrato" de la clase padre.

¿Habría que modificar el Main para una "Cuenta Nomina"? 
se crearía la nueva clase CuentaNomina que herede de CuentaBancaria y el Main la aceptaría automáticamente.