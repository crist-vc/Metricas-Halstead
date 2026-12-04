# PRACTICA 2 - PROGRAMA 14
# APLICACION DE LA SALUD: INDICE DE MASA CORPORAL 


print("programa 2x14 - APLICACION DE LA SALUD: INDICE DE MASA CORPORAL")
print()

pesoLibras = float(input("DAME TU PESO EN libras: "))
estaturaPulgadas = float(input("DAME TU ESTATURA EN pulgadas: "))

pesoKilogramos = 0.45359237 * pesoLibras
estaturaMetros = 0.0254 * estaturaPulgadas

IMC = pesoKilogramos / estaturaMetros ** 2

print("Tu Indice de Masa Corporal (IMC) es: %f" % (IMC))

print()

