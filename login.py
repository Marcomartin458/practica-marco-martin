nombre = "panchitofutbolista12";
contraseña = "camaronLibrede_impuestos67";



i = 0;
intentos = 3;

while (i < intentos):
    nombreUsusario = input("Ingrese su nombre de usuario o correo electrónico: ");
    contraseñaUsuario = input ("Ingrese la contraseña (DNI/NiE): ");    

    if nombreUsusario == nombre and contraseñaUsuario == contraseña:
        print("Acceso concevido, disfruta del futbol.")
        break
    elif nombreUsusario != nombre and contraseñaUsuario == contraseña:
        print("Usuario incorrecto, vuelve a intentarlo")
    elif nombreUsusario == nombre and contraseñaUsuario != contraseña:
        print("Contraseña incorrecta, vuelve a intentarlo")
    else:
        print("Acceso denegado")
    i += 1;

    if i < intentos:
        print(f"Te quedan : {intentos - i} intentos")

if i == intentos: 
    print("Ya no quedan intentos, pueba más tarde")