# SpringSecurity-2
## Prueba de springSecurity con json web token.

### 1-configuración de seguridad
La clase de configuración de seguridad está en "SecurityConfig".

### 2-filtros
Dentro de la clase del punto anterior se añade un filtro, este se ejecutará antes de cada llamada, y evalua si la petición contiene token o no,
en caso de contener token evalua si es valido o ha expirado, en caso de no contener token, no hace nada.

### 3-Login:
Cuando llega una petición de login con su usuario y contraseña al controlador, este llama al servicio "AuthServiceImpl" entra por el metodo "login" que este llama en su interior al metodo "authenticationManager.authenticate", esta llamada 
se hace a través del Bean "authenticationManager" que está definido en la clase de configuración  "AuthenticationConfig", este "authenticationManager" a su vez delega la autenticación del usuario en el Bean "AuthenticationProvider" tambien 
definido en la misma clase de configuración. si todo esta bien y el usuario y la contraseña estan en la base de datos devolverá un token para utilizar en futuras llamadas que requieran autenticación.

mas info y explicacion detallada en la documentacion del proyecto, chatgpt o en video explicativo.

### además se incluye manejo avanzado de excepciones con @ControllerAdvice y @ExceptionHandler y test unitarios avanzados con mockito y junit
