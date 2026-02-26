<#import "layout.ftl" as layout>
<@layout.layout title="Carrito" username="${username}">

    <h1>Tu carrito</h1>

    <#if vacio>
        <div class="card">
            El carrito está vacío
        </div>
    <#else>

        <table class="table">
            <tr>
                <th>Producto</th>
                <th>Cant.</th>
<#--                <th>Precio unitario</th>-->
                <th>Subtotal</th>
                <th>Acciones</th>
            </tr>

            <#list items as item>
                <tr>
                    <td>${item.producto.nombre}</td>

                    <td>
                        ${item.cantidad}
                    </td>

<#--                    <td>${item.producto.precio} €</td>-->

                    <td>${item.subtotal} €</td>

                    <td>
                        <a class="btn btn-mini" href="/cart/increment/${item.producto.id}">+</a>
                        <a class="btn btn-mini" href="/cart/decrement/${item.producto.id}">-</a>
                        <a class="btn btn-danger"
                           href="/cart/remove/${item.producto.id}">Quitar</a>
                    </td>
                </tr>
            </#list>
        </table>

        <div class="total">
            <strong>Total del carrito: ${total} €</strong>
        </div>

    </#if>

</@layout.layout>