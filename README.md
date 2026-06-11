# Integración de Flujos de Eventos en un Sistema de Pagos

En un sistema de procesamiento de pagos, se reciben eventos de múltiples orígenes: la plataforma de e-commerce, el gateway de pagos y el sistema de liquidación. Cada evento contiene información sobre una transacción, incluyendo el monto, el método de pago y el estado. El sistema debe ser capaz de manejar estos flujos de manera reactiva, asegurando la resiliencia, escalabilidad y confiabilidad del código. Los eventos deben ser procesados en tiempo real, con la capacidad de recuperarse de fallos temporales y mantener la consistencia de los datos.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Programación Reactiva |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Modelado de Eventos

**Objetivo:** Definir los eventos que el sistema debe procesar y sus propiedades.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Identifica los eventos provenientes de la plataforma de e-commerce, el gateway de pagos y el sistema de liquidación.
- Define las propiedades de cada evento, incluyendo el monto, el método de pago y el estado.
- Establece criterios de aceptación para la validación de los eventos.

**Entregable:** Documento que describe los eventos y sus propiedades, junto con los criterios de aceptación.

<details>
<summary>Pistas de conocimiento</summary>

- Considera la consistencia de los datos entre los diferentes orígenes de eventos.
- Piensa en cómo manejar eventos duplicados o fuera de orden.

</details>

### Fase 2: Procesamiento de Eventos

**Objetivo:** Implementar el procesamiento reactivo de los eventos utilizando operadores de Project Reactor.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Utiliza operadores de Project Reactor para procesar los eventos en tiempo real.
- Implementa la lógica para manejar eventos duplicados o fuera de orden.
- Asegura que el sistema sea resiliente a fallos temporales.

**Entregable:** Código que implementa el procesamiento reactivo de los eventos utilizando Project Reactor.

<details>
<summary>Pistas de conocimiento</summary>

- Explora operadores como `filter`, `map`, `concatMap` y `retry` para procesar los eventos.
- Considera el uso de `Flux` y `Mono` para representar los flujos de eventos.

</details>

### Fase 3: Resiliencia y Escalabilidad

**Objetivo:** Mejorar la resiliencia y escalabilidad del sistema de procesamiento de eventos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa estrategias para manejar fallos temporales y recuperarse de ellos.
- Asegura que el sistema pueda escalar para manejar un aumento en el volumen de eventos.
- Evalúa el impacto de las decisiones tomadas en la resiliencia y escalabilidad del sistema.

**Entregable:** Código que mejora la resiliencia y escalabilidad del sistema de procesamiento de eventos.

<details>
<summary>Pistas de conocimiento</summary>

- Explora estrategias como `retry`, `retryWhen` y `onErrorResume` para manejar fallos temporales.
- Considera el uso de `parallel` y `runOn` para mejorar la escalabilidad del sistema.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son los operadores de Project Reactor y cómo se utilizan para procesar eventos?
- **paraQueSirve**: ¿Para qué sirve el procesamiento reactivo de eventos en un sistema de pagos?
- **comoSeUsa**: ¿Cómo se utilizan los operadores de Project Reactor para manejar eventos duplicados o fuera de orden?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar un sistema de procesamiento de eventos reactivo?
- **queDecisionesImplica**: ¿Qué decisiones implica mejorar la resiliencia y escalabilidad de un sistema de procesamiento de eventos?

## Criterios de Evaluacion

- Definir correctamente los eventos y sus propiedades.
- Implementar el procesamiento reactivo de eventos utilizando Project Reactor.
- Mejorar la resiliencia y escalabilidad del sistema de procesamiento de eventos.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
