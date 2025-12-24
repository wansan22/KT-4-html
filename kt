<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Карточка продукта</title>
    <style>
        .product-card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 16px;
            margin: 16px;
            background: white;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        .product-image {
            width: 100%;
            height: auto;
            border-radius: 4px;
            margin-bottom: 16px;
        }
        .product-info h2 {
            margin: 0 0 8px 0;
            font-size: 1.25rem;
            color: #333;
        }
        .product-info p {
            margin: 0 0 12px 0;
            color: #666;
            line-height: 1.4;
        }
        .price {
            font-size: 1.5rem;
            font-weight: bold;
            color: #2c5aa0;
        }
        .additional-image {
            display: none;
            width: 100%;
            height: auto;
            border-radius: 4px;
            margin-top: 16px;
        }
        
        @media (max-width: 767px) {
    .product-card {
        display: flex;
        flex-direction: column;
    }
}

@media (min-width: 768px) and (max-width: 1024px) {
    .product-card { 
        display: flex;
        flex-direction: row;
        gap:20px;
        align-items: flex-start;
    }
    .product-image {
        flex: 0 0 40%;
    }
    .product-info {
        flex: 1;
    }
    .additional-image {
        display:none;
    }
    }

@media (min-width: 1025px) {
    .product-card {
        display: flex;
        flex-direction: row;
        gap: 24px;
        align-items: flex-start;
    }

    .product-image {
        flex: 0 0 30%;
    }

    .product-info {
        flex: 1;
    }

    .additional-image {
        display: block;
        flex: 0 0 30%;
    }
}


    </style>
</head>
<body>
    <div class="product-card">
        <img class="product-image"
            src="111.jpg"
            srcset="
            111.jpg 400w,
            222.jpg 800w,
            333.jpg 1200w"
            sizes="(max-width: 767px) 100vw, (min-width: 768px) and (max-width: 1024px) 40vw, 30vw"    
            alt="Смартфон Premium X"/>
        
        <div class="product-info">
            <h2>Смартфон Premium X</h2>
            <p>Мощный смартфон с потрясающей камерой, быстрым процессором и долгим временем работы от аккумулятора.</p>
            <span class="price">34 999 руб.</span>
        </div>

        <img class="additional-image"
        src="444.jpg"
        srcset="444.jpg 400w, 666.jpg 1200w" 
        sizes="(min-width: 1025px) 30vw"
        alt="Смартфон Premium X - вид 2"/>
       <!-- тут он будет выбирать фотки нужной размерности для декстопа несколько картинок для выбора чтобы оптимизировать. Потому 
        что при увеличении размерности декстопа в пиксилях картинка потребуется больше, поэтому нельзя просто 1025*0.3 и посчитать примерную width
        картинки. -->
    </div>
</body>
</html>
