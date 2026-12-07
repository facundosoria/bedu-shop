# Bedu Shop

App de tienda online para Android, hecha en Kotlin. Fue el **proyecto final del bootcamp de desarrollo móvil de
Bedu**, desarrollado entre septiembre y octubre de 2021, con el que quedé seleccionado para entrar a **Naranja X**.

La dejo como estaba en ese momento: es mi primer proyecto en equipo y muestra desde dónde arranqué.

<p align="center">
  <img src="docs/media/gif-3-carga-y-catalogo.gif" width="240" alt="Carga del catálogo">
  <img src="docs/media/gif-4-detalle-transicion.gif" width="240" alt="Transición al detalle del producto">
  <img src="docs/media/gif-5-agregar-al-carrito.gif" width="240" alt="Agregar al carrito">
</p>

## Qué hace

- Login y registro.
- Catálogo de productos con su detalle, cuotas y envío.
- Carrito, métodos de pago y confirmación de compra.
- Perfil con direcciones (usa la ubicación actual) y notificaciones.

Los productos salen de [Fake Store API](https://fakestoreapi.com/) y el login de [reqres.in](https://reqres.in/),
dos APIs públicas de prueba.

## Stack

Kotlin · Navigation con Safe Args · Data Binding · Retrofit, OkHttp y Gson · Picasso · Realm · Firebase
Analytics · notificaciones locales · servicios de ubicación · JUnit, Truth y Espresso.

Animaciones: transiciones entre pantallas, *shared element* de la lista al detalle y entrada de las listas con
`layoutAnimation`.

## Equipo

Proyecto hecho en equipo de 4 personas durante el bootcamp. Mi parte fue el login, el registro y las animaciones de la app.

Equipo:

- Facundo Soria
- Rodrigo Grela
- Lau Peralta
- joespi

## Cómo correrla

Requiere Android Studio con JDK 11 (el proyecto usa Gradle 7.0 y Android Gradle Plugin 7.0.3).
Abrí el proyecto, elegí un emulador con Android 11 o superior y ejecutá `app`.

<details>
<summary>Más capturas</summary>

<p>
  <img src="docs/media/gif-1-login-a-registro.gif" width="200" alt="Login a registro">
  <img src="docs/media/gif-6-metodos-de-pago.gif" width="200" alt="Métodos de pago">
  <img src="docs/media/gif-7-compra-y-menu.gif" width="200" alt="Compra y vuelta al menú">
  <img src="docs/media/06-perfil.png" width="200" alt="Perfil">
</p>

</details>
