package ru.netology.servlets.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Конфигурация Spring через сканирование компонентов (Annotation Config).
 * Бины помечаются аннотациями @Repository, @Service в пакете ru.netology.servlets.
 * Используется в ветке feature/di-annotation (contextConfigLocation в web.xml указывает на этот класс).
 */
@Configuration
@ComponentScan(basePackages = {"ru.netology.servlets.repository", "ru.netology.servlets.service"})
public class AnnotationConfig {
}
