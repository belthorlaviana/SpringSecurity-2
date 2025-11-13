# 📌 ¿Como funciona la clase de AuthenticationConfig  

### 📌 AuthenticationManager
- Es la interfaz principal que se encarga de la autenticación en Spring Security.  
- Cuando un usuario intenta loguearse, Spring Security construye 
un objeto Authentication con el username y password que ingresó.  
- Ese objeto se envía al AuthenticationManager.  
- El AuthenticationManager no valida directamente las credenciales.
En cambio, delegará esa tarea a uno o varios **AuthenticationProvider** que tenga configurados.  

### 📌 AuthenticationProvider
- Dentro de este bean tenemos el objeto **DaoAuthenticationProvider** que 
llama a UserDetailsService para cargar el usuario.
- Spring compara la contraseña usando PasswordEncoder.  
Si todo es correcto:  
-> Se crea un Authentication exitoso.  
-> El usuario queda autenticado en el contexto de seguridad (SecurityContext).<br>

### 📌 UserDetailsService 
- Este bean le dice a Spring Security cómo obtener la información del usuario.
- El método **loadUserByUsername** devuelve un **UserDetails**, que es el objeto que Spring Security usa internamente para verificar credenciales y roles.
- Si no encuentra al usuario, lanza UsernameNotFoundException.


### 📌 PasswordEncoder
- Spring Security necesita un encoder para verificar contraseñas.
- Aquí se usa BCrypt, que es un algoritmo de hashing seguro.
- Durante el login, Spring compara la contraseña ingresada por el usuario con la contraseña almacenada en la base de datos usando este encoder.    