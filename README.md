# Projeto-Microservicos-Cadastro-Usuario
Este microserviço faz parte de um projeto com o intuito de simular o cadastro de um usuário em uma plataforma e o envio de um email de confirmação para o usuário.

# Ferramentas utilizadas
* Java
* Maven
* Spring(Boot, Web, Data JPA, Validation, AMQP, Mail)
* RabbitMQ (através do CloudAMQP)
* PostgreSQL
* SMTP GMAIL

# Responsabilidades deste serviço
* Salvar o usuário criado no banco de dados
* publicar uma mensagem contendo o nome e email do usuário cadastrado para o Broker.

# Como executar o projeto:
* Preencha o arquivo "application.properties" com as seguintes informações:
    * Usuário e senha do banco de dados utilizado
    * URL da instância criada para executar o RabbitMQ no CloudAMQP
    * Nome da fila para a qual será encaminhado a mensagem de usuário cadastrado 
* Execute o UserApplication.java