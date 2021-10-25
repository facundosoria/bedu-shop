# 							Bedu Shop

## 		Grupo 2

#### 	Herramientas utilizadas

<img src="https://i.imgur.com/1Dm7RQJ.png" alt="Firebase" style="zoom:25%;" /><img src="https://i.imgur.com/DnbXl8g.png" alt="Kotlin" style="zoom:25%;" /><img src="https://i.imgur.com/cBOcB0V.png" alt="Realm" style="zoom:25%;" />

---

### Integrantes

> · Giron, Joaquin
>
> · Grela, Rodrigo
>
> · Peralta, Laura
>
> · Soria, Facundo

---

#### Proyecto Final

En los últimos años, el auge de Internet y sus innumerables usos ha traído consigo un acelerado crecimiento del comercio electrónico. 

Impulsado por un incremento en la población con acceso a dispositivos móviles e internet y por las restricciones para la venta en comercios físicos durante el contexto sanitario actual, en el sector se considera que existe mucho margen para seguir incrementando los niveles de venta y de consumidores.



**Destacamos tres ventajas del comercio móvil:**

**-** **Mayor audiencia**: los smartphones son necesarios actualmente para cualquier persona, es un medio en contínuo crecimiento para llegar cada vez a más usuarios.

**-** **Mayor Visibilidad**: Gracias al comercio móvil, las empresas pueden aumentar de manera exponencial la visibilidad de su negocio.

**-** **Mayor oportunidad de venta**: Internet carece de horarios, la disponibilidad del servicio es fundamental, las compras se realizar en cualquier momento y desde cualquier lugar con acceso a internet

Para lograr esto, es necesario que la plataforma para comprar en línea sea: <u>rápida, sencilla y simple</u>.



---

### Objetivos

Nuestros objetivos fueron integrar los conocimientos adquiridos en estas 8 semanas, desarrollar una primera versión que cumpla con los requerimientos propuestos, aprender a trabajar como equipo y por supuesto divertirnos.



---

### Desarrollo del proyecto

Decidimos que el usuario juega un rol fundamental en el éxito de un producto, por ello pusimos nuestro foco en la experiencia del usuario de forma que logremos hacer sencillo lo complejo y que el cliente se sienta a gusto, utilizamos animaciones, transiciones fluidas y la posibilidad de intercambiar idiomas.



​	<img src="https://lh3.googleusercontent.com/APdOf36XeR23Vm6_6qAHSnnCziHdKRodsNLh7LpN57GCCZVs_vHyUuzk8vUPPOtIjq6kcxyVfN7V31cr9o7fyNIBlMBApUOPsnfxc7hFClKW4xblBs-Z442Mt9MUK_O_zmTkcHk=s1600" alt="img" style="zoom: 50%;" />  <img src="https://lh6.googleusercontent.com/J53R-TIjn4F9Pzjv-bhQJvojBVdevG5_4jjtlIpQF-lNyL-S7qBHoHUYO9wYFRv1aM_ovWPW4PA1EsW29gx9KhfKlaDkDaTlIp-AOe1qZIIeK0SOTPoMUv3BBtJnz7Pm=s1600" alt="img" style="zoom:50%;" />  <img src="https://lh6.googleusercontent.com/4O0NUGsQ0TIcu9De-dpbarXWR4HUBUnSE0GvuQkLLx0G3TDESKaOrVZn25wHGP5G20bsXlHcIgwVBEAXBJT5W89yDFYa0NcmF60pR6LN-lqn7e-EjcOZ95H0dO9_DFez=s1600" alt="img" style="zoom:50%;" />



***

#### 	Login

Nuestro login controla que ningún campo esté vacío, que la contraseña tenga los caracteres necesarios y en caso de alguna falla se lanza un mensaje con el error específico que haya ocurrido. Consulta además una API de usuarios para garantizar la existencia del mismo, al ingresar uno correcto, este envía un Token y se devuelve una respuesta exitosa.

​                  ❌														              ✅

<img src="https://lh4.googleusercontent.com/Pd8Tc19nSNSDnrFYt81nAxu80rE9m9_iQuK5dDFnH7RGzXmfErZprp37VaFYSLd1WrSuperEG-Dj2tar6ZY_9adwzKLTrWa4o_0KhDub_bB6PTe20mEIo6r32AHI6bzr=s1600" alt="img" style="zoom: 67%;" />    <img src="https://lh5.googleusercontent.com/t88uz9Hq4GUJdS32c-i7fqnMWqKS1TIQIyV56fSQdAYPCPXYRFERCn9Y47ZZI_nl0LJlHwe7Vu6uA-PK--fC3A4Jd-Icbq0RhbTjCErA9pAmLetGSktS2_9E5UMjwXW1=s1600" alt="img" style="zoom: 67%;" />





---

### Perfil

​	Desde el menú principal podemos navegar a una sección de perfil para ver nuestros datos donde se puede cambiar nuestra ubicación (mediante al acceso a hardware previamente concedido por el usuario). Todos los datos del perfil se almacenan en memoria caché hasta que el usuario cierre su sesión.

<img src="https://lh5.googleusercontent.com/mhQIV5YG50Gt_eYZHw9Rmz43k90I1A3vFdhliCbVo1IXH8lCJgb-KoB9Pe6vCBSKF7HHvwmaq-80Q2ZgZTCosfA-GVRyaKeiiQ3tP7iIoLT8zeupHMmk90wVvv9A81bh=s1600" alt="img" style="zoom: 80%;" />



Implementamos una funcionalidad en la cual la app se adapta al idioma primario que tenemos configurado en el dispositivo móvil, también se implementó un cambio de tema a modo nocturno.



<img src="https://lh6.googleusercontent.com/TByoynTBR47sP6qmpTH8sMxM5f7amOG2qtQVDCcpFfDbcAP_7YgyldNrJEMkTC0nCwPQa3pmneaNyE1MZzg8VbRBJ9CwP-wJcOv5uZ_tCnKa4-5Sgk7ZC348lDHEkcPj=s1600" alt="img" style="zoom:80%;" />  <img src="https://lh5.googleusercontent.com/Jexf2XAZp_fiCnHNRC_uHFr8Y6bY2OYxeN5F8xeq1ATcSamNFjxiktIuWRCAkYmA8W_YJGEzjG6f9LWsxfzO6xiSEdw4ijd9Rq270OKQs5IsfhmmIPGPenNON7aAjXHs=s1600" alt="img" style="zoom:80%;" />





---

### 	Pago

​	Al momento de elegir pagar nuestros productos contenidos en el carrito, la aplicación nos enviará a una pantalla donde podremos seleccionar un método de pago, en esta sección podremos seleccionar entre tarjetas previamente almacenadas ya sean de crédito o débito, u otro método de pago alternativo como rapi pago o pagofacil. 

​	Una vez seleccionado el método nos permitirá seleccionar opciones de financiación entre 1 y 6 cuotas.

Al confirmar nuestra compra se nos enviará una notificación asegurando el éxito de la transacción y vaciará nuestro carrito en caso que querramos realizar otra compra agregando nuevos productos.

<img src="https://lh5.googleusercontent.com/7cQ0aJKf-babVjmxrs2rUqVWhrbx0iwaamgFX5T3-K7Qyu2V7aqEK2ZOU1NMdbCDdmzWmQwmi3xjb3juM1rlCtUUQiPsJQbqVDMsLJIavkMsWj5Hg0TjvE1-l9KK8I3p=s1600" alt="img" style="zoom:80%;" />    <img src="https://lh3.googleusercontent.com/jW6dMbpmsErz6zolZl3hT3WazUnDdXCbDA6HSNSvNSEPBpc8elC5z3J8_yzQcpUGBynPhWErTOtlIwCeeSt6T267pgPS1HtP36irpp_xtorrtHAcO79wBLt0XNwTiYiA=s1600" alt="img" style="zoom:80%;" />
