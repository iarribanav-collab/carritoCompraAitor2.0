<#import "layout.ftl" as layout>
<@layout.layout title="Carrito" username="${username!''}">

    <div class="card card-login" >
        <h1>Login</h1>

        <#if error??>
            <p class="lbl-danger">${error}</p>
        </#if>

        <form method="post" action="/login">
            <div>
                <input type="text" name="username" placeholder="Usuario" class="txt">
            </div>
            <div>
                <input type="password" name="password" placeholder="Password" class="txt">
            </div>
            <button class="btn btn-center" type="submit">Entrar</button>
        </form>
    </div>

</@layout.layout>