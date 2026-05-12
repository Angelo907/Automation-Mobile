#language: es
@carrito
Característica: Agregar productos al carrito

  Antecedentes: precondiciones
    Dado que me encuentro en la aplicacion SauceLabsDemo
    Y ingreso al Menu "Log In"
    Y me muestra la pantalla de "Login"
    E ingreso mi usuario "bob@example.com"
    E ingreso mi password "10203040"
    Y presiono Login

  @agregar_carrito_exitoso
  Esquema del escenario: Caso 01 - Agregar productos al carrito con cantidades diferentes
    E valido que carguen correctamente los productos "Products"
    Cuando agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
    Entonces valido el carrito de compra actualice correctamente
    Ejemplos:
      | PRODUCTO                | UNIDADES |
      | Sauce Labs Backpack     | 1        |
      | Sauce Labs Bolt T-Shirt | 1        |
      | Sauce Labs Bike Light   | 2        |
