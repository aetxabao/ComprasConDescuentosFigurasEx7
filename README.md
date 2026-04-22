# Cuestionario (Correcta +0,75 | Incorrecta -0,25)

---

## 1. Respecto de la Imagen 1, ¿qué signatura de clase es correcta?
- [ ] a) `public class DescuentoPorcentaje extends ADescuento`
- [ ] b) `public abstract class ADescuento extends Producto`
- [ ] c) `public class DescuentoCaducidad implements ADescuento`
- [ ] d) `public abstract class ADescuento implements DescuentoPorcentaje, DescuentoSegundo, DescuentoCaducidad, DescuentoNxM`

**Respuesta correcta:** ______

---

## 2. Respecto de la Imagen 1, ¿qué declaración es correcta?
- [ ] a) `DescuentoPorcentaje dp = new Adescuento(false, producto1, 25);`
- [ ] b) `ADescuento ad = new DescuentoSegundo(false, producto1, 4, 75);`
- [ ] c) `Producto p = new DescuentoSegundoNxM(false, producto1, 3, 2, 3);`
- [ ] d) `DescuentoPorcentaje dp = new Producto(1, "Orchata Light", 2.5);`

**Respuesta correcta:** ______

---

## 3. Respecto de la Imagen 2, ¿qué signatura de clase es correcta?
- [ ] a) `public class LineaCompra extends Producto`
- [ ] b) `public class LineaCompra implements IDescuento`
- [ ] c) `public class SinDescuento implements IDescuento`
- [ ] d) `public interface IDescuento implements SinDescuento, DescuentoSegundaUnidad, DescuentoPorcentaje, DescuentoNxM`

**Respuesta correcta:** ______

---

## 4. Respecto de la Imagen 2, ¿qué sentencia es correcta?
- [ ] a) LineaCompra utiliza IDescuento
- [ ] b) IDescuento es una interfaz funcional
- [ ] c) SinDescuento implementa IDescuento
- [ ] d) Todas las respuestas son correctas

**Respuesta correcta:** ______

---

## 5. Respecto de la Imagen 2, ¿qué sentencia es correcta?
- [ ] a) DescuentoNxM hereda de IDescuento
- [ ] b) DescuentoSegundaUnidad es de tipo IDescuento
- [ ] c) LineaCompra hereda de Producto
- [ ] d) LineaCompra implementa Producto

**Respuesta correcta:** ______

---

## 6. Respecto de la Imagen 2, ¿qué declaración es correcta?
- [ ] a) `Producto p = new LineaCompra(producto1, 2, descuento3x2);`
- [ ] b) `LineaCompra lc = new Producto(1, "Orchata Light", 2.5);`
- [ ] c) `IDescuento id = new DescuentoPorcentaje(33.0);`
- [ ] d) Ninguna de las anteriores

**Respuesta correcta:** ______

---

## 7. Respecto de la Imagen 2, ¿qué declaración es correcta?
- [ ] a) `Producto p = new Producto(1, "Orchata Light", 2.5);`
- [ ] b) `LineaCompra lc = new LineaCompra(p, 2, new SinDescuento());`
- [ ] c) `lc.setDescuento(new DescuentoNxM(3, 2));`
- [ ] d) Todas las respuestas son correctas

**Respuesta correcta:** ______

---

## 8. Respecto del Código 1, ¿qué producto no se agregaría bien a lineasCompra?
- [ ] a) Refresco de naranja
- [ ] b) Caja de cereales
- [ ] c) Gel de ducha
- [ ] d) Todas las líneas de compra se agregan correctamente

**Respuesta correcta:** ______

---

## 9. Respecto del Código 2, ¿qué código falta dentro del bucle for?
- [ ] a) `dtoTotal += linea.calcularDescuento();`
- [ ] b) `dtoTotal += linea.getDescuento().calcularDescuento(this);`
- [ ] c)
```java
dtoTotal += new IDescuento() {
    @Override
    public double calcularDescuento(LineaCompra linea) {
        return linea.calcularTotal() - linea.calcularSubtotal();
    }
}.calcularDescuento(linea);
```
- [ ] d) Todas las respuestas son correctas

**Respuesta correcta:** ______

---

## 10. Respecto de la Clase Producto, ¿cuál es la salida si ejecutamos esta clase?
- [ ] a) 1 2 3 4
- [ ] b) 2 3 4 1
- [ ] c) 1 3 4 2
- [ ] d) Da error

**Respuesta correcta:** ______

---

## 11. ¿Qué salida se imprime?
```java
Cuadrado cuadrado = new Cuadrado(10, 20);
System.out.println(cuadrado);
```
- [ ] a) (10, 20, 0)
- [ ] b) (-5, 10)
- [ ] c) (10, 20)
- [ ] d) (0, 0)

**Respuesta correcta:** ______

## 12. ¿Qué salida se imprime?
```java
Triangulo triangulo = new Triangulo(10, 20);
System.out.println(triangulo);
```
- [ ] a) (10, 20, 0)
- [ ] b) (-5, 10)
- [ ] c) (0, -10)
- [ ] d) Otro resultado

**Respuesta correcta:** ______

## 13. ¿Qué salida se imprime?
```java
Cubo cubo = new Cubo(10, 20, 30);
System.out.println(cubo);
```
- [ ] a) (10, 20, 0)
- [ ] b) (0, 0, 0)
- [ ] c) (-5, 10, 0)
- [ ] d) Otro resultado

**Respuesta correcta:** ______

## 14. Respecto del siguiente código:
```java
List<Figura> figuras = new ArrayList<>();
figuras.add(new Cuadrado(10, 20));
figuras.add(new Triangulo(10, 20));
figuras.add(new Cubo(10, 20, 30));
int area = 0;
for (Figura figura : figuras) {
if (figura instanceof IArea) {
area += ((IArea) figura).getArea();
}
}
System.out.println(area);
```
- [ ] a) 300
- [ ] b) 400
- [ ] c) 500
- [ ] d) Otro resultado

**Respuesta correcta:** ______
