<#import "layout.ftl" as layout>
<@layout.layout title="Productos" username="${username}">

    <h1>Productos</h1>

    <#list productos as p>
        <div class="card">
            <h3>${p.nombre}</h3>
            <p>Precio: ${p.precio} €</p>
            <a class="btn" href="/add/${p.id}">Agregar al carrito</a>
        </div>
    </#list>

</@layout.layout>