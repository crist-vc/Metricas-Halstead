# PRACTICA 3 - PROGRAMA 8
# ORDENAR TRES NUMEROS ENTEROS


print("programa 3x08 - ORDENAR TRES NUMEROS ENTEROS")
print()

x = int(input("DAME EL PRIMER NUMERO: "))
y = int(input("DAME EL SEGUNDO NUMERO: "))
z = int(input("DAME EL TERCER NUMERO: "))

if (x < y):
    if (x < z):
        uno = x
        if (y < z):
            dos = y
            tres = z
        else:
            dos = z
            tres = y
    else:
        uno = z
        dos = x
        tres = y
else:
    if (y < z):
        uno = y
        if (x < z):
            dos = x
            tres = z
        else:
            dos = z
            tres = y
    else:
        uno = z
        dos = y
        tres = x

print()
print("LOS NUMEROS ORDENADOS SON: %d, %d y %d" % (uno, dos, tres))
print()

