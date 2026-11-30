#build multi-étapes pour optimiser les performances
# Étape 1 : Build de l'application Angular
FROM node:18-alpine AS builder

WORKDIR /app

# Copie des fichiers de dépendances
COPY package.json ./

# Installation des dépendances
RUN npm install

# Copie du code source
COPY . .

# Compilation en mode production (génère les fichiers statiques dans dist/frontend)
RUN npm run build -- --configuration production

# Étape 2 : Image d'exécution légère avec serveur Nginx
FROM nginx:alpine

# Copie de la configuration Nginx personnalisée
COPY nginx.conf /etc/nginx/conf.d/default.conf

# Copie des fichiers compilés depuis l'étape de build
COPY --from=builder /app/dist/frontend /usr/share/nginx/html

# Port d'écoute du serveur web
EXPOSE 80

# Démarrage de Nginx en premier plan
CMD ["nginx", "-g", "daemon off;"]
