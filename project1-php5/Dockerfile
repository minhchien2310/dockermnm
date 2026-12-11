FROM php:5.6-apache

RUN docker-php-ext-install mysqli mysql pdo pdo_mysql \
    && a2enmod rewrite

WORKDIR /var/www/html
EXPOSE 80

CMD ["apache2-foreground"]