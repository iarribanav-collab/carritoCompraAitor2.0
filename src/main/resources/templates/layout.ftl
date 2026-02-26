<#macro layout title, username >
<!DOCTYPE html>
<html>
<head>
    <title>${title!"Tienda"}</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta http-equiv="Cache-Control" content="no-store, must-revalidate">
    <meta http-equiv="Expires" content="0">
    <meta http-equiv="Pragma" content="no-cache">
    <link rel="icon" type="image/x-icon" href="/imgs/icons/favicon.ico">
    <link rel="stylesheet" type="text/css" href="/css/style.css">
</head>
<body>

<div class="navbar">
    <div>
        <a href="/">Productos</a>
        <a href="/cart">Carrito</a>
    </div>
    <div>
        <#if username?has_content>
            <span>${username}</span>
            <a href="/logout">Logout</a>
        <#else>
            <a href="/login">Login</a>
        </#if>
    </div>
</div>

<div class="container">
    <#nested>
</div>

</body>
</html>
</#macro>
