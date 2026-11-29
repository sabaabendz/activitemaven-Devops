pipeline {
    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }

    environment {
        // Variables d'environnement pour éviter les répétitions
        DOCKER_HUB_USER = 'sabaabendziri'
        BACKEND_IMAGE = 'sabaabendziri/backend-app:latest'
        FRONTEND_IMAGE = 'sabaabendziri/frontend-app:latest'
        DOCKER_CREDS = credentials('dockerhub-credentials')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }

        stage('Build Image') {
            steps {
                echo 'Construction de l\'image Docker du Backend...'
                sh 'docker build -t ${BACKEND_IMAGE} .'
            }
        }

        stage('Push DockerHub') {
            steps {
                echo 'Connexion et envoi de l\'image sur Docker Hub...'
                // Utilisation de guillemets simples pour éviter l'interpolation Groovy et sécuriser les secrets
                sh 'echo \'$DOCKER_CREDS_PSW\' | docker login -u \'$DOCKER_CREDS_USR\' --password-stdin'
                sh 'docker push ${BACKEND_IMAGE}'
            }
        }

        stage('Docker Compose') {
            steps {
                echo 'Déploiement des services avec Docker Compose...'
                // Construction des images si besoin et lancement en mode détaché (-d)
                sh 'docker compose down'
                sh 'docker compose up -d --build'
            }
        }
    }

    post {
        always {
            // Nettoyage de la session Docker Hub pour la sécurité
            sh 'docker logout'
        }
        success {
            echo 'Pipeline terminé avec succès ! Tous les services sont opérationnels.'
        }
        failure {
            echo 'Échec du pipeline.'
        }
    }
}
