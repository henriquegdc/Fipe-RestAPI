<div align="center">
  <h1>🚗 FIPE Rest API</h1>
  <p>Projeto desenvolvido com <strong>Spring Boot</strong> que consome a <strong>API pública da Tabela FIPE</strong> para consultar informações de veículos.</p>
  <p>A aplicação disponibiliza endpoints REST que permitem consultar <strong>marcas, modelos, anos e valores de veículos</strong> utilizando dados da Tabela FIPE.</p>
</div>

<hr>

<h2>🛠 Tecnologias</h2>
<ul>
  <li>Java 21</li>
  <li>Spring Boot</li>
  <li>Maven</li>
  <li>REST API</li>
  <li>RestTemplate</li>
</ul>

<hr>

<h2>🌐 API Utilizada</h2>
<p>Este projeto consome a API pública:</p>
<ul>
  <li><a href="https://parallelum.com.br/fipe/api/v1/carros">https://parallelum.com.br/fipe/api/v1/carros</a></li>
</ul>
<p>Documentação oficial:</p>
<ul>
  <li><a href="https://deividfortuna.github.io/fipe/">https://deividfortuna.github.io/fipe/</a></li>
</ul>

<hr>

<h2>⚡ Funcionalidades</h2>
<p>A API permite realizar as seguintes consultas:</p>
<ul>
  <li>🚗 Listar <strong>marcas de veículos</strong></li>
  <li>🚙 Listar <strong>modelos de uma marca</strong></li>
  <li>📅 Listar <strong>anos disponíveis de um modelo</strong></li>
  <li>💰 Consultar <strong>valor FIPE de um veículo</strong></li>
</ul>
<p>Fluxo de consulta da aplicação:<br>
Marcas ➔ Modelos ➔ Anos ➔ Valor</p>

<hr>

<h2>🚀 Endpoints</h2>

<h3>📌 Listar marcas</h3>
<p><code>GET /marcas</code></p>
<p>Exemplo:</p>
<ul>
  <li><a href="http://localhost:8080/marcas">http://localhost:8080/marcas</a></li>
</ul>

<h3>📌 Listar modelos de uma marca</h3>
<p><code>GET /modelos/{marca}</code></p>
<p>Exemplo:</p>
<ul>
  <li><a href="http://localhost:8080/modelos/59">http://localhost:8080/modelos/59</a></li>
</ul>

<h3>📌 Listar anos de um modelo</h3>
<p><code>GET /anos/{marca}/{modelo}</code></p>
<p>Exemplo:</p>
<ul>
  <li><a href="http://localhost:8080/anos/59/5940">http://localhost:8080/anos/59/5940</a></li>
</ul>

<h3>📌 Consultar valor FIPE</h3>
<p><code>GET /valor/{marca}/{modelo}/{ano}</code></p>
<p>Exemplo:</p>
<ul>
  <li><a href="http://localhost:8080/valor/59/5940/2014-3">http://localhost:8080/valor/59/5940/2014-3</a></li>
</ul>

<hr>

<h2>📁 Estrutura do Projeto</h2>
<pre><code>Fipe-RestAPI
│
├── src/main/java/RestAPI/Fipe
│   │
│   ├── Controller
│   │   └── Controller.java
│   │
│   ├── Service
│   │   └── Service.java
│   │
│   └── FipeApplication.java
│
└── pom.xml</code></pre>

<hr>

<h2>▶️ Como Executar</h2>

<h3>1️⃣ Clonar o repositório</h3>
<pre><code>git clone https://github.com/henriquegdc/Fipe-RestAPI.git</code></pre>

<h3>2️⃣ Entrar na pasta do projeto</h3>
<pre><code>cd Fipe-RestAPI</code></pre>

<h3>3️⃣ Executar a aplicação</h3>
<pre><code>./mvnw spring-boot:run</code></pre>

<h3>4️⃣ Acessar a API</h3>
<p>Exemplo no navegador ou Postman:</p>
<ul>
  <li><a href="http://localhost:8080/marcas">http://localhost:8080/marcas</a></li>
</ul>

<hr>

<h2>📚 Links úteis</h2>
<ul>
  <li><a href="https://spring.io/projects/spring-boot">Spring Boot</a></li>
  <li><a href="https://maven.apache.org/">Maven</a></li>
  <li><a href="https://deividfortuna.github.io/fipe/">API FIPE</a></li>
  <li><a href="https://github.com/deividfortuna/fipe">GitHub FIPE</a></li>
</ul>
